import java.time.LocalDate;

/**
 * Representa uma tarefa com título, descrição, data de criação, prioridade e estado.
 * A data de criação é definida automaticamente no momento da criação da tarefa.
 * A prioridade e o estado podem ser modificados conforme o progresso da tarefa.
 *
 * @author Beatriz Cansado
 * @version 1.0
 */

public class Tarefa {

    /**
     * Enumeração que define os níveis de prioridade de uma tarefa: ALTA, MÉDIA, e BAIXA.
     */

    public enum Prioridade {
        ALTA, MEDIA, BAIXA
    }

    /**
     * Enumeração que define os estados de uma tarefa: PENDENTE, EM PROGRESSO, e CONCLUÍDA.
     */

    public enum Estado {
        PENDENTE, EM_PROGRESSO, CONCLUIDA
    }

    private final String titulo;
    private final String descricao;
    private final LocalDate dataCriacao;
    private final Prioridade prioridade;
    private Estado estado;

    /**
     * Construtor da classe Tarefa. Inicializa uma nova tarefa com título, descrição, e prioridade.
     * A data de criação é atribuída automaticamente, e o estado inicial da tarefa é "PENDENTE".
     *
     * @param titulo O título da tarefa.
     * @param descricao A descrição da tarefa.
     * @param prioridade A prioridade da tarefa (ALTA, MÉDIA, BAIXA).
     */

    public Tarefa(String titulo, String descricao, Prioridade prioridade) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataCriacao = LocalDate.now(); // Data automática
        this.prioridade = prioridade;
        this.estado = Estado.PENDENTE; // Padrão inicial
    }

    /**
     * Obtém o título da tarefa.
     *
     * @return O título da tarefa.
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Obtém a descrição da tarefa.
     *
     * @return A descrição da tarefa.
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Obtém a data de criação da tarefa.
     *
     * @return A data de criação da tarefa.
     */
    public LocalDate getDatacriacao() {
        return dataCriacao;
    }

    /**
     * Obtém a prioridade da tarefa.
     *
     * @return A prioridade da tarefa.
     */
    public Prioridade getPrioridade() {
        return prioridade;
    }

    /**
     * Define um novo estado para a tarefa.
     *
     * @param estado O novo estado da tarefa (PENDENTE, EM PROGRESSO, CONCLUÍDA).
     */
    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    /**
     * Obtém o estado atual da tarefa.
     *
     * @return O estado atual da tarefa.
     */
    public Estado getEstado() {
        return estado;
    }

    /**
     * Retorna uma representação em formato de string da tarefa, incluindo o título, descrição,
     * data de criação, prioridade e estado.
     *
     * @return Uma string representando a tarefa.
     */
    @Override
    public String toString() {
        return "Tarefa [Título=" + titulo + ", Descrição=" + descricao + ", Data de criação=" + dataCriacao
                + ", Prioridade=" + prioridade + ", Estado=" + estado + "]";
    }
}
