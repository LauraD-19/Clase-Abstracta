public abstract class Animal {
    protected String Sonido;
    protected String Caminar;

    public Animal() {
    }

    public Animal(String sonido, String caminar) {
        this.Sonido = sonido;
        this.Caminar = caminar;
    }

    public String getSonido() {
        return Sonido;
    }

    public void setSonido(String sonido) {
        Sonido = sonido;
    }

    public String getCaminar() {
        return Caminar;
    }

    public void setCaminar(String caminar) {
        Caminar = caminar;
    }

    public abstract String Anos();
}
