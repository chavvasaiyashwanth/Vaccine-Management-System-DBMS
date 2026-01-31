import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DAO_Factory {

    public enum TXN_STATUS { COMMIT, ROLLBACK };

    // ✅ Correct MySQL 8 driver
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";

    // ✅ Correct DB URL with port
    static final String DB_URL = "jdbc:mysql://localhost:3306/vaccine";

    static final String USER = "root";
    static final String PASS = "Kushal123";

    Connection dbconnection = null;

    PatientDAO patientDAO = null;
    VinfoDAO vinfoDAO = null;
    VavailabilityDAO vaDAO = null;
    VaccineDAO vDAO = null;
    HospitalDAO hospitalDAO = null;

    boolean activeConnection = false;

    public DAO_Factory() {
        dbconnection = null;
        activeConnection = false;
    }

    public void activateConnection() throws Exception {

        if (activeConnection)
            throw new Exception("Connection already active");

        System.out.println("Connecting to database...");
        try {
            // ✅ THIS WAS THE MAIN FIX
            Class.forName("com.mysql.cj.jdbc.Driver");

            dbconnection = DriverManager.getConnection(DB_URL, USER, PASS);
            dbconnection.setAutoCommit(false);
            activeConnection = true;

        } catch (ClassNotFoundException ex) {
            System.out.println("Error: unable to load driver class!");
            ex.printStackTrace();
            System.exit(1);

        } catch (SQLException ex) {
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
    }

    public PatientDAO getPatientDAO() throws Exception {
        if (!activeConnection)
            throw new Exception("Connection not activated...");

        if (patientDAO == null)
            patientDAO = new PatientDAO_JDBC(dbconnection);

        return patientDAO;
    }

    public HospitalDAO getHospitalDAO() throws Exception {
        if (!activeConnection)
            throw new Exception("Connection not activated...");

        if (hospitalDAO == null)
            hospitalDAO = new HospitalDAO_JDBC(dbconnection);

        return hospitalDAO;
    }

    public VinfoDAO getVinfoDAO() throws Exception {
        if (!activeConnection)
            throw new Exception("Connection not activated...");

        if (vinfoDAO == null)
            vinfoDAO = new VinfoDAO_JDBC(dbconnection);

        return vinfoDAO;
    }

    public VaccineDAO getVaccDAO() throws Exception {
        if (!activeConnection)
            throw new Exception("Connection not activated...");

        if (vDAO == null)
            vDAO = new VaccineDAO_JDBC(dbconnection);

        return vDAO;
    }

    public VavailabilityDAO getVaDAO() throws Exception {
        if (!activeConnection)
            throw new Exception("Connection not activated...");

        if (vaDAO == null)
            vaDAO = new VavailabilityDAO_JDBC(dbconnection);

        return vaDAO;
    }

    public void deactivateConnection(TXN_STATUS txn_status) {

        activeConnection = false;

        if (dbconnection != null) {
            try {
                if (txn_status == TXN_STATUS.COMMIT)
                    dbconnection.commit();
                else
                    dbconnection.rollback();

                dbconnection.close();
                dbconnection = null;

                patientDAO = null;
                vinfoDAO = null;
                vaDAO = null;
                vDAO = null;
                hospitalDAO = null;

            } catch (SQLException ex) {
                System.out.println("SQLException: " + ex.getMessage());
                System.out.println("SQLState: " + ex.getSQLState());
                System.out.println("VendorError: " + ex.getErrorCode());
            }
        }
    }
}
