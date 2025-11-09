package mx.edu.itses.galtolit;
import java.util.Scanner;
public class GalToLit {

    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
// declare variables 

// add your calculation here 
System.out.println("Ingresa los galones que deseas convertir a litros: ");
double gallons = in.nextDouble();

double liters = gallons * 3.785;


//output the result to user 
System.out.println(gallons+" gallons equals "+liters+" liters"); 


    }
}
