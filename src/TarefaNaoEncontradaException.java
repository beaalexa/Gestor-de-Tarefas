/**
 * Exceção personalizada que é lançada quando uma tarefa não é encontrada no sistema.
 *
 * Esta exceção é utilizada em operações que buscam tarefas por título, como
 * remoção ou alteração de estado, quando a tarefa com o título especificado
 * não existe.
 *
 * @author Beatriz Cansado
 * @version 1.0
 */

public class TarefaNaoEncontradaException extends Exception {

    /**
     * Construtor que aceita uma mensagem de erro personalizada.
     *
     * @param mensagem A mensagem descritiva que será exibida ao lançar a exceção.
     */
    public TarefaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}
