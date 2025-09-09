import java.util.Scanner;

public class PanAadharMatcherapp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aadharservice aadharservices= new Aadharservice();
        Panservices panservices = new Panservices();
        System.out.println("Enter the aadhar number");// user enter krega
        String aadharnumber = sc.nextLine();// yha pe jo user adhar number enter krega usko string me lelga hmara app yha se

         Adhar adhar = aadharservices.getaadharbynumber(aadharnumber);
         Pan pan = panservices.getpanbyadharnumber(aadharnumber);
         if (adhar!= null && pan!= null) // to check here if adhar and pan entered is not null

         {
             System.out.println(" Aadhar Details ="+ adhar);
             System.out.println("pan details =" + pan);
         }
         else {
             System.out.println("No matcj found ");// in case when we dont have martch the addhar and pan
         }

    }


}
