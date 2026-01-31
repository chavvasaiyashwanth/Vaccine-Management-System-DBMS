
import java.util.Date;



public class Vinfo {
    int HospitalId;String VaccineName;
    int PatientId;String Dose;Date Vdate;
    public Vinfo(){};
    public void setInfoHid(int hid)
    {
        HospitalId = hid;
       
    }
    public void setInfoVname(String vname)
    {
        VaccineName = vname;
    }
    public void setInfoPid(int pid)
    {
        PatientId = pid;
    }
    public void setInfoDose(String dose)
    {
        Dose = dose;
    }
    public void setInfoVdate(Date date)
    {
        Vdate = date;
    }
    public int getInfoHid()
    {
        return HospitalId;
    }
    public String getInfoVname()
    {
        return VaccineName;
    }
    public String getInfoDose()
    {
        return Dose;
    }
    public Date getInfoDate()
    {
        return Vdate;
    }
    public int getInfoPid()
    {
        return PatientId;
    }
}

//java.lang.String string,int pid,java.lang.String string2,java.lang.String string3
