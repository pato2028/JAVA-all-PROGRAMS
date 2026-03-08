import java.util.Scanner;
public class SimpleCalculator{
public static void main (String [] args){
Scanner input= new Scanner(System.in);
System.out.println("Enter the first Number: ");
double num1 = input.nextDouble();
System.out.println("Enter THe Second Number: ");
double num2= input.nextDouble();
System.out.println("Enter the operation: +,-,*,/");
char operator= input.next().charAt(0);
double result=0;
switch(operator){
	case '+':
result=num1+num2;
break;
	case'-':
result=num1-num2;
break;
	case'*':
result=num1*num2;
break;
	case'/':
result= num1/num2;
break;
	default:
System.out.println("There is a INVALID operator!");
input.close();
return;
}
System.out.println("The result is:" + result);
input.close();
}

}
