
import java.sql.*;

public class VavailabilityDAO_JDBC implements VavailabilityDAO{
    Connection dbConnection;
    public VavailabilityDAO_JDBC(Connection dbconn){
		
		dbConnection = dbconn;
	}

	public void getinfobycount(int c)
    {
        PreparedStatement preparedStatement = null;
        String sql;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql = "select HospitalName from hospital where HospitalId in(select HospitalId from vavailability where vcount > "+c+ ")";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                System.out.println(rs.getString("HospitalName"));
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
     
    }

	public boolean getVcountByHid(int hid,String vname)
	{
		String sql;boolean res = false;
		Statement stmt = null;
		try {
			//System.out.println("HI");
			stmt = dbConnection.createStatement();
			sql = "select * from vavailability where HospitalId= "  + hid + " and VaccineName= " + "'" + vname +"'" +";";

			ResultSet rs = stmt.executeQuery(sql);
			while(rs.next())
			{
				//System.out.println("ello");
				int cnt = rs.getInt("vcount");
				if (cnt > 0)
				{
					res = true;
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}
	public void addVaccinetohospital(Vavailability va)
    {
        PreparedStatement preparedStatement = null;
        String sql;
        sql = "insert into vavailability(HospitalId,VaccineName,vcount) values(?,?,?)";
		try {
            preparedStatement = dbConnection.prepareStatement(sql);
			preparedStatement.setInt(1,va.gethosid());
			preparedStatement.setString(2,va.getVname());
			preparedStatement.setInt(3, va.getVcnt());
			preparedStatement.executeUpdate();
		}
		catch (Exception e) {
            // TODO: handle exception
            System.out.println("This insert cannot be possible");
	}
	try{
		if (preparedStatement != null) {
			preparedStatement.close();
		}
	} catch (SQLException e) {
		 System.out.println(e.getMessage());
	 }
	}
	public void updateCount(Vavailability v)
	{
		PreparedStatement preparedStatement = null;
		String sql;
		sql = "update vavailability set vcount=vcount-1 where HospitalId=" + v.getVaHid() + " and VaccineName=" + "'" + v.getVname() + "'";
		try {
			preparedStatement = dbConnection.prepareStatement(sql);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try{
			if (preparedStatement != null) {
				preparedStatement.close();
			}
		} catch (SQLException e) {
 			System.out.println(e.getMessage());
 		}
	}
}
