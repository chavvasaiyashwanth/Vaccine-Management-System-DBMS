import java.sql.*;


public class VinfoDAO_JDBC implements VinfoDAO{
    Connection dbConnection;
    public VinfoDAO_JDBC(Connection dbconn){
		
		dbConnection = dbconn;
	}

    public void getInfoByHname(String hname)
    {
        PreparedStatement preparedStatement = null;
        String sql;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql = "select h.HospitalName,h.HospitalId,p.PatientName,p.PatientId,v.Dose,v.Vdate from vinfo v inner join hospital h  on v.HospitalId=h.HospitalId inner join patient p on p.PatientId = v.PatientId where h.HospitalName = " + "'" + hname + "'";
            ResultSet rs = stmt.executeQuery(sql);
            while(rs.next())
            {
                System.out.println(rs.getString("PatientName"));
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
     
    }
    public void getinfobymonth(String month){
        PreparedStatement preparedStatement = null;
        String sql;
        Statement stmt = null;
        try {
            stmt = dbConnection.createStatement();
            sql = "select p.PatientName,h.HospitalName,v.Dose from vinfo v inner join hospital h on h.HospitalId=v.HospitalId inner join patient p on p.PatientId=v.PatientId where monthname(v.Vdate)=" + "'" + month + "'";

             ResultSet rs = stmt.executeQuery(sql);int r=0;
             float a;
            while(rs.next())
            {
                System.out.print(rs.getString("PatientName") + " ");
                System.out.print(rs.getString("HospitalName")+ " ");
                System.out.println(rs.getString("Dose"));
                r++;
            }
            //System.out.println(r);
            float b = 30;
            a=r/b;
            System.out.println("avg vaccination of that month"+" "+a);
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
    
    public boolean addVaccineInfo(Vinfo v)
    {
        PreparedStatement preparedStatement = null;boolean res = true;
        String sql;
        sql = "insert into vinfo(HospitalId,VaccineName,PatientId,Dose,Vdate) values(?,?,?,?,?)";
        try {
            preparedStatement = dbConnection.prepareStatement(sql);
            preparedStatement.setInt(1, v.getInfoHid());
            preparedStatement.setString(2, v.getInfoVname());
            preparedStatement.setInt(3,v.getInfoPid());
            preparedStatement.setString(4,v.getInfoDose());
            preparedStatement.setDate(5, new java.sql.Date(v.getInfoDate().getTime()));
            preparedStatement.executeUpdate();
            //System.out.println("HI");
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("This insert cannot be possible");
            res = false;
        }
        try{
			if (preparedStatement != null) {
				preparedStatement.close();
			}
		} catch (SQLException e) {
 			System.out.println(e.getMessage());
 		}
        return res;
    }
}
