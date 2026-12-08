package POO2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Contador c1 = new Contador();
        Scanner scn = new Scanner(System.in);
        int n;
        System.out.println("Introduzca para inicia contador");
        n = scn.nextInt();
        c1.setCont(n);
        c1.incrementar();
        c1.incrementar();
        c1.incrementar();
        c1.decrementar();

        Contador c2= new Contador(10);
        c2.incrementar();
        c2.decrementar();

        Contador c3=new Contador(c2);
        System.out.println(c3.getCont());


    }
}
