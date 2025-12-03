public class Cuenta {
    private Titular titular; //substitui seus atributos e passa a gestionar desde objeto Titular
    private double cantidad;

    public Cuenta(String Titular) { //titular obrigatorio y cuantidad opcional. Por defecto 0.0
        this.titular = titular;
        this.cantidad = 0.0;
    }

    public Titular getTitular() {
        return titular;
    }

    public void setTitular(Titular titular) {
        this.titular = titular;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }
    public void ingresar(double cantidad) {
        if(cantidad > 0){
            this.cantidad += cantidad;
        }
    }
    public void retirar(double cantidad) {
        if(cantidad > 0){
            this.cantidad -= cantidad;

        }

    }
    @Override
    public String toString() {
        if(cantidad < 0){
            System.out.println("Está muito duro!");
        }
        return "Cuenta{" + "titular=" + titular + ", cantidad=" + cantidad + '}';
    }

}
