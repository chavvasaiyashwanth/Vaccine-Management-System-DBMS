

public class Vavailability {
    int HospitalId;String VaccineName;
    int vcount;
    public void setVaCnt(int cnt)
    {
        vcount = cnt;
    }
    public void setVaHid(int hid)
    {
        HospitalId = hid;
    }
    public void setVaName(String vname)
    {
        VaccineName = vname;
    }
    public String getVname()
    {
        return VaccineName;
    }
    public int getVcnt()
    {
        return vcount;
    }
    public int gethosid(){
        return HospitalId;
    }
    public int getVaHid()
    {
        return HospitalId;
    }
}
