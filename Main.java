public class Main {

    public static void main(String[] args) {

        Instrumento generico = new Instrumento("Instrumento cualquiera", "Cualquiera", 2000, 500.00);
        System.out.println("=== Instrumento padre ===");
        generico.mostrarInfo();
        generico.tocar();
        System.out.println();

        Guitarra guitarra = new Guitarra("Guitarra Acustica", "Yamaha", 2020, 1500.00, "Acustica");
        Trompeta trompeta = new Trompeta("Trompeta", "Bach", 2018, 2200.00, "Laton");
        Bateria bateria = new Bateria("Bateria", "Yamaha", 2022, 3000.00, 5);

        System.out.println("=== Guitarra ===");
        guitarra.mostrarInfo();
        guitarra.tocar();
        System.out.println();

        System.out.println("=== Trompeta ===");
        trompeta.mostrarInfo();
        trompeta.tocar();
        System.out.println();

        System.out.println("=== Bateria ===");
        bateria.mostrarInfo();
        bateria.tocar();
        System.out.println();

    }
}
