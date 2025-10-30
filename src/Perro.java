public class Perro extends Animal implements Alimento{
    private String Caracter;

    public Perro() {
    }

    @Override
    public String Anos() {
        return "Tiene 2 años";
    }

    public Perro(String sonido, String caminar, String caracter) {
        super(sonido, caminar);
        this.Caracter = caracter;
    }

    public String getCaracter() {
        return Caracter;
    }

    public void setCaracter(String caracter) {
        Caracter = caracter;
    }


    @Override
    public String Comida() {
        return "El perro come Carne";
    }
}
