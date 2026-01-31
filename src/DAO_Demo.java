
import java.text.SimpleDateFormat;
import java.util.Scanner;  

public class DAO_Demo {
	public static DAO_Factory daoFactory;
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try{
			daoFactory = new DAO_Factory();
			System.out.println("1.Give your details if you are going to take vaccine in any hospital");
			System.out.println("2.Give name of the hospital about which you want the patients information");
			System.out.println("3.Give vaccination details of family members of a person.");
			System.out.println("4.Give list of people whose age is greater than a specific value and have not taken vaccine yet");
			System.out.println("5.Give the details if you are going to add new vaccine in a particular hospital");
			System.out.println("6.Give the minimum vaccines required we will print out hospitals which have those number of vaccines");
			System.out.println("7.Give the name of particular month we will prin out tha patient details those who vaccinated in that month and we will show the avg vaccination done in that month ");
			System.out.println("Which testcase do you want to implement?");
			while(true)
			{
			int y = sc.nextInt();
			if (y == 1)
			{
				System.out.println("Running usecase1");
				usecase1_insertVaccineInfo();
				break;
			}
			else if(y == 2)
			{
				System.out.println("Running usecase2");
				usecase2();
				break;
			}
			else if(y==3){
				System.out.println("Running usecase3");
				usecase3();
				break;
			}
			else if(y==4){
				System.out.println("Running usecase4");
				usecase4();
				break;
			}
			else if(y==5){
				System.out.println("Running usecase5");
				usecase5();
				break;
			}
			else if(y==6){
				System.out.println("Running usecase6");
				usecase6();
				break;
			}
			else if(y==7){
				System.out.println("Running usecase7");
				usecase7();
				break;
			}
			else
			{
				System.out.println("please give input within the range");
			}
		}
		}catch(Exception e){
				//Handle errors for Class.forName
				e.printStackTrace();
		}
	}
	
	
	
	public static void usecase1_insertVaccineInfo()
	{
		Scanner sc = new Scanner(System.in);
		try {
			daoFactory.activateConnection();
			System.out.println("Give patient Id");
			int pid = sc.nextInt();
			System.out.println("Give hospital Id");
			int hid = sc.nextInt();
			System.out.println("Give vaccine name");
			String vacc = sc.next();
			System.out.println("Give date in dd/MM/yyyy format");
			String dat = sc.next();
			System.out.println("Give dose to be taken");
			String dos = sc.next();
			VinfoDAO vidao = daoFactory.getVinfoDAO();
			PatientDAO pdao = daoFactory.getPatientDAO();
			VavailabilityDAO vadao = daoFactory.getVaDAO();
			VaccineDAO vdao = daoFactory.getVaccDAO();
			Vavailability vab = new Vavailability();
			java.util.Date date = new SimpleDateFormat("dd/MM/yyyy").parse(dat);
			Vinfo vinf = new Vinfo();
			String vname =  "Covaxin";
			vinf.setInfoHid(hid);
			vinf.setInfoVname(vacc);
			vinf.setInfoDose(dos);
			vinf.setInfoPid(pid);
			vinf.setInfoVdate(date);
			vab.setVaHid(vinf.getInfoHid());
			vab.setVaName(vinf.getInfoVname());
			//System.out.println("HI");
			boolean pid_check = pdao.getPatientById(vinf.getInfoPid());
			//System.out.println(rr);
			if (!pid_check)
			{
				System.out.println("The given patient Id does not exist");
				return ;
			}
			boolean v_check = vadao.getVcountByHid(vinf.getInfoHid(), vinf.getInfoVname());
			if (!v_check)
			{
				System.out.println("The given vaccine is not available in that hospital");
				return ;
			}
			boolean success = vidao.addVaccineInfo(vinf);
			if (success)
			vadao.updateCount(vab);
			daoFactory.deactivateConnection( DAO_Factory.TXN_STATUS.COMMIT );
			//System.out.println(date);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
			
	public static void usecase2()
	{
		Scanner sc = new Scanner(System.in);
		try {
			daoFactory.activateConnection();
			System.out.println("Give hospital name");
			String hname = sc.next();
			VinfoDAO vidao = daoFactory.getVinfoDAO();
			vidao.getInfoByHname(hname);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void usecase3(){
		Scanner sc = new Scanner(System.in);
		try{
			daoFactory.activateConnection();
			PatientDAO  vidao = daoFactory.getPatientDAO();
			System.out.println("Give Patient id");
			int id =sc.nextInt();
			vidao.getfamilystatus(id);
			System.out.println("Done");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void usecase4(){
		Scanner sc = new Scanner(System.in);
		try{
			daoFactory.activateConnection();
			PatientDAO  vidao = daoFactory.getPatientDAO();
			System.out.println("Give Patient Age");
			int age =sc.nextInt();
			vidao.getpatientslist(age);
			System.out.println("Done");
		}
		catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public static void usecase5(){
		Scanner sc = new Scanner(System.in);
		try {
			daoFactory.activateConnection();
			VavailabilityDAO vdao=daoFactory.getVaDAO();
			HospitalDAO hosdao=daoFactory.getHospitalDAO();
			VaccineDAO vacdao=daoFactory.getVaccDAO();
			Vavailability vaa=new Vavailability();
			System.out.println("Give Hospital id");
			int hid =sc.nextInt();
			System.out.println("Give Vaccine name");
			String vname = sc.next();
			System.out.println("Give count");
			int cnt =sc.nextInt();
			vaa.setVaHid(hid);
			vaa.setVaName(vname);
			vaa.setVaCnt(cnt);
			boolean pid_check = hosdao.getHospitalById(vaa.gethosid());
			if (!pid_check)
			{
				System.out.println("The given Hospital Id does not exist");
				return ;
			}
			boolean vacc=vacdao.getVaccineByVName(vaa.getVname());
			if (!vacc)
			{
				System.out.println("The given vaccine does not exist");
				return ;
			}
			vdao.addVaccinetohospital(vaa);
			System.out.println("Done");
			daoFactory.deactivateConnection( DAO_Factory.TXN_STATUS.COMMIT );
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void usecase6(){
		Scanner sc = new Scanner(System.in);
		try{
			System.out.println("Give me minimum no of vaccination requied");
			int x = sc.nextInt();
			daoFactory.activateConnection();
			VavailabilityDAO  vidao = daoFactory.getVaDAO();
			vidao.getinfobycount(x);
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void usecase7(){
		Scanner sc = new Scanner(System.in);
		try{
			System.out.println("Give me month name");
			String month = sc.next();
			daoFactory.activateConnection();
			VinfoDAO  vinfo = daoFactory.getVinfoDAO();
			vinfo.getinfobymonth(month);
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

