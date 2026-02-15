import java.util.Scanner;
public class EvenOdd
{
    public static void main(String[] args) 
    {
      try( Scanner s = new Scanner(System.in)){
        System.out.print("Enter a Number");   
          int x=s.nextInt();
          if(x%2 ==0)
          {
            System.out.println(x+" is even");
          }
          else
          {
            System.out.println(x+" is Odd");
          }
        }
    }
}
