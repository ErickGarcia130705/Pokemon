class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private Ataque habilidad;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, Ataque habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }

    public Ataque getHabilidad() {
        return habilidad;
    }

    public String getTipo() {
        return tipo;
    }
}
