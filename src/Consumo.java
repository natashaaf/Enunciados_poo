public class Consumo {
    private int kilometros;
    private int litros;
    private int velocidadMedia;
    private int precioGasolina;


    public int getTiempo(){

        return kilometros/velocidadMedia;
    }

    public double consumoMedio(){

        return (double) (litros/kilometros) * 100;
    }

}
