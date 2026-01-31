import java.sql.*;
public class HospitalDAO_JDBC implements HospitalDAO{
    Connection dbConnection;
    public HospitalDAO_JDBC(Connection dbconn){
		// JDBC driver name and database URL
 		//  Database credentials
		dbConnection = dbconn;
    }
    public boolean getHospitalById(int pid)
    {
        String sql;boolean res = false;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql = "select * from hospital where HospitalId = " + pid;
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                res = true;
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return res;
    }
}
