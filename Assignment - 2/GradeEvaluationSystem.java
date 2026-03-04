class GradeEval{

	public static void main(String args[]){
	
		int Maths = 80;
		int Science = 85;
		int History = 90;

		int Average = (Maths + Science + History) / 3;
		System.out.println("Average Marks :"+ " "+ Average);

		if(Average >= 90){
			System.out.println("Grade: A");		
		}else if(Average <= 89 && Average >= 70){
			System.out.println("Grade: B");
		}else if(Average <= 69 && Average >= 50){
			System.out.println("Grade: C");
		}else if(Average <= 49 && Average >= 30){
			System.out.println("Grade: D");
		}else{
			System.out.println("Fail");
		}

	}

}