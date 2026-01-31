

public interface VavailabilityDAO {
    //public void updateCount(Vavailability v);
    public boolean getVcountByHid(int hid,String vname);
    public void addVaccinetohospital(Vavailability va);
    public void getinfobycount(int c);
    public void updateCount(Vavailability v);
}
