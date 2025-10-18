package onlinejavaclass.test;

public class Total_and_average {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		System.out.println("<-------TOTAL AND AVERAGE OF 5 SUBJECT------>");
		System.out.println("MARKS OF ALL MAIN SUBJECT:");
		double beng = 67.8;
		double eng= 85;
		double math= 90;
		double phy= 76;
		double chem= 95.5;
		System.out.println("BENGALI=" +  beng + "   ENGLISH=" +  eng + "   MATH=" + math + "   PHYSICS=" +   phy + "  CHEMISTRY=" +  chem);
		double total_marks= (beng+eng+math+chem+phy);
		System.out.println("TOTAL MARKS=" +  total_marks);
		System.out.println("AVERAGE MARKS=" + (total_marks/5));
		
		
		
	}

} 