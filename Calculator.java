import java.util.Scanner;
class Calculator{
public static void main (String [] args){

  int N1,N2,result ;
   char ch;

Scanner Value=new Scanner(System.in);
 System.out.println("Enter a number N1");
N1=Value.nextInt();

 System.out.println("Enter a number N2");
  
  N2=Value.nextInt();

 System.out.println("Select Operation You Wanted to Perform (+, -, *, /, %):");
ch = Value.next().charAt(0);
   if(ch == '+')
{
     result = N1+N2;
   System.out.println("Addition is : " + result);

}

else if(ch== '-'){
result = N1-N2;
   System.out.println("Substraction is : " + result);
}


else if(ch== '*'){
result = N1*N2;
   System.out.println("Multiplication is : " + result);
}

else if (ch== '/'){
result = N1/N2;
   System.out.println("Division is : " + result);
}

else{
result = N1%N2;
   System.out.println("Modulus is : " + result);
}


}
}