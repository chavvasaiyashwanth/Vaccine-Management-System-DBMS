import java.sql.*;
public class VaccineDAO_JDBC implements VaccineDAO {

    Connection dbConnection;
    public VaccineDAO_JDBC(Connection dbconn){
		// JDBC driver name and database URL
 		//  Database credentials
		dbConnection = dbconn;
	}

    public boolean getVaccineByVName(String vname)
    {
        boolean res = false;
        String sql;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql = "select * from vaccine where VaccineName = "+"'" + vname + "'";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                res = true;
                break;
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        };
        return res;
    }
}
