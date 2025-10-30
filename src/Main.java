public class Main {
    public static void main(String[] args) {
    Gato g1 =new Gato("El gato hace Miau","Es muy agil","no rasguña");
    System.out.println(g1.Comida());
    System.out.println(g1.Anos());
    System.out.println(g1.Caminar);
    System.out.println(g1.Sonido);
    System.out.println(g1.getRasguñar());

    System.out.println("------------------------------------------------------------------------------------------------");
    Perro p1 = new Perro("El perro hace Guau", "Corre muy rapido", "No es agresivo");
    System.out.println( p1.Comida());
    System.out.println(p1.Anos());
    System.out.println(p1.Caminar);
    System.out.println(p1.Sonido);
    System.out.println(p1.getCaracter());
    }
}