package genericUtility;

public class Main {
	
	
	public static void main(String[] args) {
		
		 JavaUtility ju = new JavaUtility();
		 
		 String dateTimeStamp = ju.getCalendarDetails("dd-MM-YYY hh-mm-ss");
		 
		 String date = ju.getCalendarDetails("dd-MM-YYYY");
		 
		 int randomNumber = ju.getRandomNumber(1000);
		 
		 int randomNumber2 = ju.getRandomNumber(100);
		 
		 System.out.println(dateTimeStamp);
		 System.out.println(date);
		 System.out.println(randomNumber);
		 System.out.println(randomNumber2);
		
	}

}
