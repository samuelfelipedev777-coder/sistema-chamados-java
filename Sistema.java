import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Chamado> chamados = new ArrayList<>();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== SISTEMA DE CHAMADOS =====");
            System.out.println("1 - Abrir chamado");
            System.out.println("2 - Atender chamado");
            System.out.println("3 - Listar chamados abertos");
            System.out.println("4 - Indicadores");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {

                System.out.print("Digite o titulo referente ao chamado: ");
                String titulo = scanner.nextLine();

                System.out.print("Qual o nome do funcionário?: ");
                String nome = scanner.nextLine();

                System.out.print("Qual o nível de prioridade (1- Baixo, 2- Medio, 3- Urgente): ");
                int prioridade = scanner.nextInt();
                scanner.nextLine();

                Chamado chamado = new Chamado(titulo, nome, prioridade, false, null);
                chamados.add(chamado);

                System.out.println("Chamado aberto com sucesso!");
            }

            else if (opcao == 2) {

                System.out.println("\n=== ATENDER CHAMADO ===");

                for (int i = 0; i < chamados.size(); i++) {
                    Chamado ch = chamados.get(i);

                    if (!ch.fechado) {
                        System.out.println(i + " - " + ch.titulo + " (" + ch.funcionario + ")");
                    }
                }

                System.out.print("Digite qual chamado deseja atender: ");
                int indice = scanner.nextInt();
                scanner.nextLine();

                if (indice >= 0 && indice < chamados.size()) {

                    Chamado escolhido = chamados.get(indice);

                    if (!escolhido.fechado) {
                        escolhido.fechado = true;
                        System.out.println("Chamado atendido com sucesso!");
                    } else {
                        System.out.println("Esse chamado já está fechado!");
                    }

                } else {
                    System.out.println("Chamado inválido...");
                }
            }

            else if (opcao == 3) {

                System.out.println("\n=== CHAMADOS ABERTOS ===");

                boolean encontrou = false;

                for (Chamado ch : chamados) {

                    if (!ch.fechado) {
                        System.out.println("Titulo: " + ch.titulo);
                        System.out.println("Funcionário: " + ch.funcionario);
                        System.out.println("Prioridade: " + ch.prioridade);
                        System.out.println("-----------------------");
                        encontrou = true;
                    }
                }

                if (!encontrou) {
                    System.out.println("Nenhum chamado aberto...");
                }
            }

            else if (opcao == 4) {

                System.out.println("\n=== INDICADORES ===");

                int abertos = 0;
                int fechados = 0;
                int prioridadeTotal = 0;

                for (Chamado ch : chamados) {

                    if (ch.fechado)
                        fechados++;
                    else
                        abertos++;

                    prioridadeTotal += ch.prioridade;
                }

                int total = chamados.size();
                double media;
                double porcentagem;

                if (total > 0) {
                    media = (double) prioridadeTotal / total;
                    porcentagem = (double) fechados * 100 / total;
                } else {
                    media = 0;
                    porcentagem = 0;
                }

                System.out.println("Total de chamados: " + total);
                System.out.println("Abertos: " + abertos);
                System.out.println("Fechados: " + fechados);
                System.out.println("Média de prioridade: " + media);
                System.out.println("Taxa de conclusão: " + porcentagem + "%");
            }
        }

        scanner.close();
        System.out.println("Programa finalizado com sucesso!");
    }
}