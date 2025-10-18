package onlinejavaclass.test;

public class DaysConversion {
	
	    public static void main(String[] args) {
	        int days = 800;
	        int years = days / 365;
	        int weeks = (days % 365) / 7;
	        int remaining = (days % 365) % 7;
	        System.out.println(years + " years, " + weeks + " weeks, " + remaining + " days");
	    }
	}



