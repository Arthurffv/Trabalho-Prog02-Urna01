import java.util.ArrayList;
import java.util.List;

class Cargo {
    private final String nome;
    private final List<Candidato> candidatos = new ArrayList<>();
    private int votosBrancos = 0;
    private int votosNulos = 0;

    public Cargo(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do cargo não pode ser vazio.");
        }
        this.nome = nome.trim();
    }

    public String getNome() {
        return nome;
    }

    public List<Candidato> getCandidatos() {
        return candidatos;
    }

    public int getVotosBrancos() {
        return votosBrancos;
    }

    public int getVotosNulos() {
        return votosNulos;
    }

    public void adicionarCandidato(Candidato candidato) {
        candidatos.add(candidato);
    }

    public Candidato encontrarCandidato(int numero) {
        for (Candidato c : candidatos) {
            if (c.getNumero() == numero) return c;
        }
        return null;
    }

    public void adicionarVotoBranco() {
        votosBrancos++;
    }

    public void adicionarVotoNulo() {
        votosNulos++;
    }
}