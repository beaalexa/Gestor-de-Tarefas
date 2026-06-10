import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe principal do sistema de gestão de tarefas. Fornece uma interface de linha de comando
 * para que o usuário possa gerenciar tarefas como adicionar, listar, remover, alterar estado,
 * salvar em XML, carregar de XML, e gerar um relatório HTML.
 *
 * @author Beatriz Cansado
 * @version 1.0
 */


public class Main {

    /**
     * Método principal que contém o loop da interface de usuário para gerenciar as tarefas.
     * Exibe um menu para o usuário, permitindo a escolha de opções como adicionar, listar, remover,
     * alterar o estado de tarefas, salvar em XML, carregar de XML e gerar um relatório HTML.
     *
     * @param args Argumentos da linha de comando (não utilizado).
     */

    public static void main(String[] args) {
        GestorDeTarefas gestor = new GestorDeTarefas();
        Scanner scanner = new Scanner(System.in);
        boolean sair = false;

        while (!sair) {
            System.out.println("\n1. Adicionar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Remover tarefa por título");
            System.out.println("4. Alterar estado de tarefa");
            System.out.println("5. Salvar tarefas em XML");
            System.out.println("6. Carregar tarefas de XML");
            System.out.println("7. Gerar relatório de tarefas pendentes");
            System.out.println("8. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir nova linha

                switch (opcao) {
                    case 1:
                        System.out.print("Título: ");
                        String titulo = scanner.nextLine();
                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine();
                        System.out.println("Prioridade (1: ALTA, 2: MÉDIA, 3: BAIXA): ");
                        int prioridadeOpcao = scanner.nextInt();
                        scanner.nextLine(); // Consumir nova linha

                        // Validação da prioridade
                        if (prioridadeOpcao < 1 || prioridadeOpcao > 3) {
                            System.out.println("Opção de prioridade inválida.");
                            break;
                        }

                        Tarefa.Prioridade prioridade = prioridadeOpcao == 1 ? Tarefa.Prioridade.ALTA
                                : prioridadeOpcao == 2 ? Tarefa.Prioridade.MEDIA : Tarefa.Prioridade.BAIXA;

                        Tarefa novaTarefa = new Tarefa(titulo, descricao, prioridade);
                        gestor.adicionarTarefa(novaTarefa);
                        System.out.println("Tarefa adicionada com sucesso!");
                        break;

                    case 2:
                        gestor.listarTarefas();
                        break;

                    case 3:
                        System.out.print("Título da tarefa a remover: ");
                        String tituloRemover = scanner.nextLine();
                        try {
                            gestor.removerTarefaPorTitulo(tituloRemover);
                            System.out.println("Tarefa removida com sucesso!");
                        } catch (TarefaNaoEncontradaException e) {
                            System.err.println(e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.print("Título da tarefa para alterar o estado: ");
                        String tituloAlterar = scanner.nextLine();
                        System.out.println("Novo estado (1: PENDENTE, 2: EM PROGRESSO, 3: CONCLUÍDA): ");
                        int estadoOpcao = scanner.nextInt();
                        scanner.nextLine();

                        // Validação do estado
                        if (estadoOpcao < 1 || estadoOpcao > 3) {
                            System.out.println("Opção de estado inválida.");
                            break;
                        }

                        Tarefa.Estado novoEstado = estadoOpcao == 1 ? Tarefa.Estado.PENDENTE
                                : estadoOpcao == 2 ? Tarefa.Estado.EM_PROGRESSO : Tarefa.Estado.CONCLUIDA;

                        try {
                            gestor.alterarEstadoTarefa(tituloAlterar, novoEstado);
                            System.out.println("Estado da tarefa alterado com sucesso!");
                        } catch (TarefaNaoEncontradaException e) {
                            System.err.println(e.getMessage());
                        }
                        break;

                    case 5:
                        gestor.salvarTarefasEmXML();
                        break;

                    case 6:
                        System.out.print("Caminho do arquivo XML para carregar: ");
                        String caminhoCarregar = scanner.nextLine();
                        gestor.carregarTarefasDeXML(caminhoCarregar);
                        break;

                    case 7:
                        System.out.print("Caminho do arquivo HTML: ");
                        String caminhoHTML = scanner.nextLine();
                        gestor.gerarRelatorioHTML(caminhoHTML);
                        break;

                    case 8:
                        sair = true;
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, insira um número.");
                scanner.nextLine(); // Limpar o buffer do scanner
            }
        }

        scanner.close();
    }
}
