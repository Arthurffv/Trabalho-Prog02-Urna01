class Candidato extends Pessoa {
    private final int numero;
    private final String partido;
    private int votos;

    public Candidato(String nome, int numero, String partido) {
        super(nome);
        if (numero <= 0) throw new IllegalArgumentException("Número deve ser > 0.");
        this.numero = numero;
        this.partido = partido;
        this.votos = 0;
    }

    public int getNumero() {
        return numero;
    }

    public String getPartido() {
        return partido;
    }

    public int getVotos() {
        return votos;
    }

    public void adicionarVoto() {
        votos++;
    }

    @Override
    public String toString() {
        return getNome() + " (" + numero + ") - " + partido;
    }
}