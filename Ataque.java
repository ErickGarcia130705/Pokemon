class Ataque {
    private String nombre;
    private String efecto;
    private int probabilidad;

    public Ataque(String nombre, String efecto, int probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.probabilidad = probabilidad;
    }

    public boolean tieneHabilidad() {
        return Math.random() * 100 < probabilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEfecto() {
        return efecto;
    }
}
