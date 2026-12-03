import java.util.Scanner;

public class TestAverages {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            double avg=(a+b)/2;
            double avg1=(a+c)/2;
            double avg2=(b+c)/2;
            if(avg>=35 && avg1>=35 && avg2>=35 ){
                System.out.println("PASS");
            }
            else
            {
                System.out.println("FAIL");
            }
        }
        sc.close();
    }
}
