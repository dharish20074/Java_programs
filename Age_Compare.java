package programs;
import java.util.Scanner;
public class CompareAge {
    public static boolean compAge(int age){
        return age>=18;
    }
    public static String getCategory(int age){  
        if (age<0) {
            return "Invalid Age";
        }
        else if(age<13){
            return "Child";
        }
        else if(age<20){
            return "Teenager";
        }
        else if(age<60){
            return "Adult";
        }
        else{
            return "Senior Citizen";
        }
    }
    public static void main(String[] args){
    	int flag=1;
    	while(flag==1) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if(age<0||age>120){
            System.out.println("Please enter a valid age.");
        }
        else{
            boolean eligible = compAge(age);
            System.out.println("\n----- AGE DETAILS -----");
            if (eligible) {
                System.out.println("You are eligible (18 or above).");
            }
            else {
                System.out.println("You are not eligible (below 18).");
            }
            System.out.println("Age Category: " + getCategory(age));
            String result = eligible ? "Adult Eligibility" : "Minor";
            System.out.println("Status: " + result);
        }
        System.out.println("Enter 1 if want to check again else enter 2 :");
        flag =sc.nextInt();
    	}
    	System.out.println("thankyou................");

    }
}