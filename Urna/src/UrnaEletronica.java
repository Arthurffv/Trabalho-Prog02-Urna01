import java.util.List;
import java.util.Scanner;

public class UrnaEletronica {
    private final Eleicao eleicao = new Eleicao();
    private final Scanner sc = new Scanner(System.in);

    private void cadastrarEleicao() {
        System.out.println("--- Cadastro da Eleição ---");

        String[] nomesCargos = {"CDICEA", "CONGRAD", "CUNI"};

        for (String nomeCargo : nomesCargos) {
            System.out.println("Cadastrando candidatos para o cargo: " + nomeCargo);
            Cargo cargo = new Cargo(nomeCargo);

            int candidatosCadastrados = 0;
            while (candidatosCadastrados < 5) {
                System.out.printf("Informe o nome do candidato %d: ", candidatosCadastrados + 1);
                String nome = sc.nextLine().trim();
                if (nome.isEmpty()) {
                    System.out.println("Nome inválido. Tente novamente.");
                    continue;
                }

                System.out.printf("Informe o número do candidato %d: ", candidatosCadastrados + 1);
                String entradaNumero = sc.nextLine().trim();
                int numero;
                try {
                    numero = Integer.parseInt(entradaNumero);
                    if (numero <= 0) {
                        System.out.println("Número deve ser maior que zero. Tente novamente.");
                        continue;
                    }
                    if (cargo.encontrarCandidato(numero) != null) {
                        System.out.println("Número já utilizado para outro candidato nesse cargo. Tente outro.");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Número inválido. Tente novamente.");
                    continue;
                }

                System.out.printf("Informe o partido do candidato %d: ", candidatosCadastrados + 1);
                String partido = sc.nextLine().trim();
                if (partido.isEmpty()) {
                    System.out.println("Partido inválido. Tente novamente.");
                    continue;
                }

                cargo.adicionarCandidato(new Candidato(nome, numero, partido));
                candidatosCadastrados++;
            }

            eleicao.adicionarCargo(cargo);
        }

        System.out.println("Cadastro concluído! Pressione ENTER para iniciar a votação...");
        sc.nextLine();
    }

    private void exibirTelaVotacao(Cargo cargo) {
        System.out.println("\n--- Votação para cargo: " + cargo.getNome() + " ---");
        System.out.println("Candidatos:");
        for (Candidato c : cargo.getCandidatos()) {
            System.out.println("Número: " + c.getNumero() + " - Nome: " + c.getNome() + " - Partido: " + c.getPartido());
        }
        System.out.println("Digite o número do candidato desejado.");
        System.out.println("Digite 0 para VOTAR EM BRANCO.");
        System.out.println("Digite CORRIGE para reinserir seu voto.");
        System.out.println("Digite 999 para ENCERRAR a votação (se confirmado para os 3 cargos consecutivamente).");
    }

    private boolean votarParaCargo(Cargo cargo) {
        while (true) {
            exibirTelaVotacao(cargo);
            System.out.print("Sua escolha: ");
            String entrada = sc.nextLine().trim();

            if (entrada.equalsIgnoreCase("CORRIGE")) {
                System.out.println("Refaça sua escolha.");
                continue;
            }

            if (entrada.equals("999")) {
                System.out.print("Deseja ENCERRAR a votação para este cargo? (S/N): ");
                String confirma = sc.nextLine().trim();
                if (confirma.equalsIgnoreCase("S")) {
                    return true;
                } else {
                    continue;
                }
            }

            int numero;
            try {
                numero = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número válido, CORRIGE ou 999.");
                continue;
            }

            if (numero == 0) {
                System.out.print("Confirma voto BRANCO? (S/N): ");
                String confirma = sc.nextLine().trim();
                if (confirma.equalsIgnoreCase("S")) {
                    cargo.adicionarVotoBranco();
                    System.out.println("Voto em BRANCO registrado.");
                    return false;
                } else {
                    continue;
                }
            }

            Candidato candidato = cargo.encontrarCandidato(numero);
            if (candidato != null) {
                System.out.println("Você escolheu: " + candidato);
                System.out.print("Confirma voto? (S/N): ");
                String confirma = sc.nextLine().trim();
                if (confirma.equalsIgnoreCase("S")) {
                    candidato.adicionarVoto();
                    System.out.println("Voto registrado.");
                    return false;
                } else {
                    continue;
                }
            } else {
                System.out.print("Número inválido! Voto será NULO. Confirma? (S/N): ");
                String confirma = sc.nextLine().trim();
                if (confirma.equalsIgnoreCase("S")) {
                    cargo.adicionarVotoNulo();
                    System.out.println("Voto NULO registrado.");
                    return false;
                } else {
                    continue;
                }
            }
        }
    }

    private void iniciarVotacao() {
        System.out.println("--- Início da votação ---");
        List<Cargo> cargos = eleicao.getCargos();

        boolean encerrada = false;
        while (!encerrada) {
            System.out.println("\nNovo eleitor, inicie seu voto.");
            int contador999Consecutivos = 0;

            for (Cargo cargo : cargos) {
                boolean encerraCargo = votarParaCargo(cargo);
                if (encerraCargo) {
                    contador999Consecutivos++;
                } else {
                    contador999Consecutivos = 0;
                }
            }

            if (contador999Consecutivos == cargos.size()) {
                System.out.println("Sequência de encerramento confirmada para os 3 cargos. Votação encerrada.");
                encerrada = true;
            } else {
                System.out.println("Voto contabilizado. Próximo eleitor.");
            }
        }
    }

    public void executar() {
        cadastrarEleicao();
        iniciarVotacao();
        eleicao.imprimirRelatorio();
    }

    public static void main(String[] args) {
        UrnaEletronica urna = new UrnaEletronica();
        urna.executar();
    }
}