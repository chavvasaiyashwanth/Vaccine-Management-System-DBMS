import java.sql.*;
public class PatientDAO_JDBC implements PatientDAO{
    Connection dbConnection;
    public PatientDAO_JDBC(Connection dbconn){
		
		dbConnection = dbconn;
	}
    
    public boolean getPatientById(int pid)
    {
        String sql;boolean res = false;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql = "select * from patient where PatientId = " + pid;
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                res = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return res;
    }
    public void getfamilystatus(int id){
        PreparedStatement preparedStatement = null;
        String sql;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql ="select p.PatientId,v.Dose from patient p inner join vinfo v on p.PatientId = v.PatientId where p.FamilyId in (select FamilyId from patient where PatientId = "+id + ")";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                System.out.println(rs.getString("PatientId"));
                System.out.println(rs.getString("Dose"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

    }
    public void getpatientslist(int age){
        PreparedStatement preparedStatement = null;
        String sql;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql ="select p.PatientId from patient p where p.PatientId not in ( select PatientId from vinfo) and p.Age > "+age+ "";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                System.out.println(rs.getString("PatientId"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

    }
    
}