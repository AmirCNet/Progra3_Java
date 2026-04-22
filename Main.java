public class Main {

    public static void main(String[] args) {

        Guitarra guitarra = new Guitarra("Guitarra Acustica", "Yamaha", 2020, 1500.00, "Acustica");
        Trompeta trompeta = new Trompeta("Trompeta", "Bach", 2018, 2200.00, "Laton");
        Bateria bateria = new Bateria("Bateria", "Yamaha", 2022, 3000.00, 5);

        guitarra.mostrarInfo();
        guitarra.tocar();
        System.out.println();

        trompeta.mostrarInfo();
        trompeta.tocar();
        System.out.println();

        bateria.mostrarInfo();
        bateria.tocar();
        System.out.println();

        // Setter
        guitarra.setPrecio(1750.00);
        System.out.println("Precio actualizado de la guitarra: $" + guitarra.getPrecio());
    }
}
