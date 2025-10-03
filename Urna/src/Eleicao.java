import java.util.ArrayList;
import java.util.List;

class Eleicao {
    private final List<Cargo> cargos = new ArrayList<>();

    public void adicionarCargo(Cargo cargo) {
        cargos.add(cargo);
    }

    public List<Cargo> getCargos() {
        return cargos;
    }

    public void imprimirRelatorio() {
        System.out.println("\n--- RELATÓRIO FINAL DA ELEIÇÃO ---");
        for (Cargo cargo : cargos) {
            System.out.println("\nCargo: " + cargo.getNome());
            System.out.println("Votos BRANCOS: " + cargo.getVotosBrancos());
            System.out.println("Votos NULOS: " + cargo.getVotosNulos());
            System.out.println("Votos por candidato:");
            for (Candidato c : cargo.getCandidatos()) {
                System.out.println("  " + c.toString() + " -> " + c.getVotos() + " voto(s)");
            }
        }
    }
}