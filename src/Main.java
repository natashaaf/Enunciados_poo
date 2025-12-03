import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Cuenta c1 = new Cuenta("Rafa");
        Titular t1 = new Titular("Rafa", LocalDate.of(2020,12,12), 'H',"ff", "huhuhu");

        c1.ingresar(1);
        c1.retirar(56);
        c1.retirar(0);
        c1.ingresar(5000);
        System.out.println(c1.toString());

        System.out.println(t1.toString());


    }
}