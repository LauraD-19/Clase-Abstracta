public class Gato extends Animal implements Alimento{
    private String rasguñar;

    public Gato() {
    }

    public Gato(String sonido, String caminar, String rasguñar) {
        super(sonido, caminar);
        this.rasguñar = rasguñar;
    }

    @Override
    public String Anos() {
        return "Tiene 5 años";
    }

    public Gato(String rasguñar) {
        this.rasguñar = rasguñar;
    }

    public String getRasguñar() {
        return rasguñar;
    }

    public void setRasguñar(String rasguñar) {
        this.rasguñar = rasguñar;
    }

    @Override
    public String Comida() {
        return "El gato come pescado";
    }

}
