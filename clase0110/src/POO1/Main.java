package POO1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //¿Como crear un objeto?
        //NOmbre de la clase + nombre del objeto  = new + nombre del constructor;
        // Nombre del constructor es igual al nombre de la clase pero son distintos
        // Nombre del objeto es el que yo quiera ponerle
        Scanner sc = new Scanner(System.in);
        String nombre, numero;
        double tipo, importe;

        Cuenta cuenta1 = new Cuenta ();

        System.out.println("Nombre:  " );
        nombre = sc.nextLine ();
        System.out.println("Numero de cuenta:  " );
        numero = sc.nextLine ();
        System.out.println("Tipo de interes:  " );
        tipo = sc.nextDouble ();
        System.out.println("Importe:  " );
        importe = sc.nextDouble ();

        cuenta1.setNombreCliente(nombre);
        cuenta1.setNumeroCuenta(numero);
        cuenta1.setTipoInteres(tipo);
        cuenta1.setSaldo(importe);

        Cuenta cuenta2 = new Cuenta ("Monica Sanchez", "125-5010", 1.5, 500);

        Cuenta cuenta3 = new Cuenta (cuenta1);

        System.out.println("Datos de la cuenta 1");
        System.out.println("Nombre del titular " + cuenta1.getNombreCliente());
        System.out.println("Numero de cuenta " + cuenta1.getNumeroCuenta());
        System.out.println("Tipo de interes " + cuenta1.getTipoInteres());
        System.out.println("Saldo " + cuenta1.getSaldo());
        System.out.println();

        cuenta1.ingreso(4000);

        System.out.println("Nuevo Saldo cuenta 1 " +cuenta1.getSaldo());
        System.out.println();

        System.out.println("Datos de la cuenta 2");
        System.out.println("Nombre del titular " + cuenta2.getNombreCliente());
        System.out.println("Numero de cuenta " + cuenta2.getNumeroCuenta());
        System.out.println("Tipo de interes " + cuenta2.getTipoInteres());
        System.out.println("Saldo " + cuenta2.getSaldo());
        System.out.println();

        System.out.println("Datos de la cuenta 3");
        System.out.println("Nombre del titular " + cuenta3.getNombreCliente());
        System.out.println("Numero de cuenta " + cuenta3.getNumeroCuenta());
        System.out.println("Tipo de interes " + cuenta3.getTipoInteres());
        System.out.println("Saldo " + cuenta3.getSaldo());
        System.out.println();

        //realizar transferencia de 10 desde cuaenta 3 a cuenta 1
        if(cuenta3.transferencia(cuenta2,10)){
            System.out.println("transferencia realizada");
        }else{
            System.out.println("No se pudo realizar transferencia");
        }

        //mostrar el saldo de la cuenta2
        System.out.println("Saldo de la cuenta2");
        System.out.println("Saldo: " +cuenta2.getSaldo());

        //mostrar el saldo de la3
        System.out.println("Saldo de la cuenta3");
        System.out.println("Saldo: " +cuenta3.getSaldo());



    }
}
