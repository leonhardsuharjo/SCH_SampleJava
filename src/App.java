import java.util.Scanner;

public class App {
    public static void main(String[] args){
        CommissionEmployee e;
        Scanner in=new Scanner(System.in);

        System.out.println("Insert firstName, lastName, SSN, char gender");

        System.out.println("insert sales and commissions");

        e= new CommissionEmployee(new Person(in.next(), in.next(), in.next(), in.next().charAt(0), new CommissionEmployee(), new BirthInfo(), new A()));
    }
}
