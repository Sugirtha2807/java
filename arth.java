import java.io.InputStream;
import java.util.Scanner;

public class arth{
    public static void main(String args[]){
        final InputStream scanner;
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the first number");
        double num1=scanner.nextDouble();
        System.out.println("enter the seacond number");
        double num2=(scanner).nextDouble();
        double sum=num1+num2;
        double different=num1-num2;
        double product=num1*num2;        double divide=num1/num2;
        System.out.println("sum of two numbers"+sum);
        System.out.println("difference of two numbers"+different);
        System.out.println("product of two numbers"+product);
        System.out.println("divide of two numbers"+divide);
        scanner.close();
    }
}   