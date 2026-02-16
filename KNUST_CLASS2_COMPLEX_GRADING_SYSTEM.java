import java.util.Scanner;

public class KNUST_CLASS2_COMPLEX_GRADING_SYSTEM {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double examScore;
        double assessmentScore;
        boolean paidInFull;

        System.out.print("Please enter your Exam score (0-70): ");
        examScore = scanner.nextDouble();

        System.out.print("Please enter your Assessment score (0-30): ");
        assessmentScore = scanner.nextDouble();

        System.out.println("Have you paid your fees in full? (true or false): ");
        paidInFull = scanner.nextBoolean();

       if(examScore >= 0 && examScore <= 70 && assessmentScore >=0 && assessmentScore <=30){
           if(examScore >= 25 && assessmentScore >= 15 ){
               if(paidInFull){
                   System.out.println("You are eligible for a certificate");
               }else{
                   System.out.println("You have passed but cannot be issued a certificate due to unpaid fees");
               }
           }else if((assessmentScore + examScore == 39) && ((assessmentScore == 14 && examScore == 25) || (assessmentScore == 15 && examScore == 24))){
               System.out.println("You have been condoned");
               if(paidInFull){
                   System.out.println("You are eligible for a certificate");
               }else{
                   System.out.println("You have passed but cannot be issued a certificate due to unpaid fees");
               }
           }else{
               if(examScore >= 25 && assessmentScore < 15){
                   System.out.println("You passed your Exams but failed in your Assessment");
               }else if(examScore < 25 && assessmentScore >= 15){
                   System.out.println("You failed your Exams but passed in your Assessment");
               }else{
                   System.out.println("You failed in both your Exams and Assessment");
                   System.out.println("Hence you have been repeated");
               }
           }
       }else{
           System.out.println("Invalid input");
       }


        scanner.close();
    }

}