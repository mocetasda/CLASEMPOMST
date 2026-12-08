package POO1;

public class Cuenta {
    //Atributo: modificado de acceso (public/private/protected) + tipo + nombre + (valor)
    private String nombreCliente ="Pepe"; // esta forma de escribir camelcase
    private String numeroCuenta;
    private double tipoInteres;
    private double saldo;

    public Cuenta (){}

    public Cuenta (String nombreCliente, String numeroCuenta, double tipoInteres, double saldo){
        this.nombreCliente=nombreCliente;
        this.numeroCuenta=numeroCuenta;
        this.tipoInteres=tipoInteres;
        this.saldo=saldo;
    };

    public Cuenta (Cuenta c){
        this.nombreCliente = c.nombreCliente;
        this.numeroCuenta = c.numeroCuenta;
        this.tipoInteres = c.tipoInteres;
        this.saldo = c.saldo;
    }

    public boolean ingreso (double cantidad){
     boolean resultado = false;
     if(cantidad >=0){
         this.saldo += cantidad;
         return true;
     }
     return resultado;
    }

    public boolean reintegro (double cantidad){
        boolean resultado = true;
        if(cantidad < 0 || cantidad >this.saldo){
            return false;
        }else{
            this.saldo -= cantidad;
        }
        return resultado;
    }

    public boolean transferencia (Cuenta c, double dinero){
        boolean resultado = true;
        if (dinero<0 || dinero > this.saldo){
            resultado = false;
        }else {
            reintegro (dinero);
            c.ingreso(dinero);
        }
        return resultado;
    }

    public String getNombreCliente(){
        return nombreCliente;
    }

    public String getNumeroCuenta (){
        return numeroCuenta;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    public double getSaldo() {
        return saldo;
    }
    public void setNombreCliente(String nombreCliente){
        this.nombreCliente=nombreCliente;
    }

    public void setNumeroCuenta(String numeroCuenta){
        this.numeroCuenta=numeroCuenta;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
}
