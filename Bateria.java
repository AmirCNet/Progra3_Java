public class Bateria extends Instrumento {

    private int numeroPiezas;

    public Bateria(String nombre, String marca, int añoFabricacion, double precio, int numeroPiezas) {
        super(nombre, marca, añoFabricacion, precio);
        this.numeroPiezas = numeroPiezas;
    }

    @Override
    public void tocar() {
        System.out.println("Golpeando");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero de piezas: " + numeroPiezas);
    }

    public int getNumeroPiezas() {
        return numeroPiezas;
    }

    public void setNumeroPiezas(int numeroPiezas) {
        this.numeroPiezas = numeroPiezas;
    }
}
