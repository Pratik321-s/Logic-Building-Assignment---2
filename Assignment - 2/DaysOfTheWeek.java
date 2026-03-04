class WeekDays{

	public static void main(String args[]){

		int num = 3;
		String day;

		switch(num){

			case 1:
			     day = "Monday";
			     break;
			case 2:
			     day = "Tuesday";
			     break;
			case 3:
			     day = "Wednesday";
			     break;
			case 4:
			     day = "Thursday";
			     break;
			case 5:
			     day = "Friday";
			     break;
			case 6:
			     day = "Saturday";
			     break;
			case 7:
			     day = "Sunday";
			     break;
			default:
			     day = "Invalid";
			     break;
		}
			
		if(num > 7){
			System.out.println("Invalid Day Number");
		}else{
			System.out.println("The day is" + " " + day);
		}

	}


}