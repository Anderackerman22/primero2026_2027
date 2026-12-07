import java.util.Scanner;

public class Division {

    public static void main (String[] args){
        Scanner sn = new Scanner(System.in);
        int dividendo, divisor, cont = 0;
        System.out.println("Ingrese el dividendo");
        dividendo = sn.nextInt();
        System.out.println("Ingrese el divisor");
        divisor = sn.nextInt();
        while (dividendo >= divisor) {
            dividendo = dividendo - divisor;
            cont++;
            
        }
        System.out.println("El resultado es --> "+cont+" y el residuo es --> "+divisor+"");
    }

}
