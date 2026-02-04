import java.util.Scanner;

class GRADES {
    public static void main(String[] args) throws Exception {
       Scanner keya = new Scanner(System.in);
       double marks;
       System.out.print("ENTER MARKS: ");
       marks = keya.nextDouble();

       if (marks >= 85 && marks <= 100) {

        System.out.println("A GRADE");
        System.out.print("EXCELLENT GRADE.");
       }

       if (marks >= 71 && marks <= 84) {

        System.out.println("B GRADE");
        System.out.print("GOOD GRADE.");
       }

       if (marks >= 61 && marks <= 70) { 
        
        System.out.println("C GRADE");
        System.out.print("FAIR PERFORMANCE,YOU CAN DO BETTER.");
       }

       if (marks >= 50 && marks <= 60) {

        System.out.println("D GRADE");
        System.out.print("DON'T BE DISCOURAGED,KEEP TRYING.");
       }

       if (marks <= 49) {

        System.out.println("FAIL");
        System.out.print("PRACTICE MORE,BELIEVE IN YOURSELF."); 
       }

    }
}
