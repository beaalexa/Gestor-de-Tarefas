import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import org.w3c.dom.NodeList;

import java.util.Comparator;
import java.util.List;
import javax.xml.transform.OutputKeys;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

/**
 * Classe responsável pela gestão de tarefas, incluindo operações como adicionar,
 * remover, listar, alterar estado, salvar em XML e gerar relatórios HTML.
 *
 * @author Beatriz Cansado
 * @version 1.0
 */
public class GestorDeTarefas {
    private final List<Tarefa> tarefas;

    /**
     * Construtor padrão que inicializa a lista de tarefas.
     */
    public GestorDeTarefas() {
        tarefas = new ArrayList<>();
    }

    /**
     * Adiciona uma nova tarefa à lista.
     *
     * @param tarefa A tarefa a ser adicionada.
     */
    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    /**
     * Lista todas as tarefas no console.
     */
    public void listarTarefas() {
        for (Tarefa tarefa : tarefas) {
            System.out.println(tarefa);
        }
    }

    /**
     * Remove uma tarefa da lista com base no título.
     *
     * @param titulo O título da tarefa a ser removida.
     * @throws TarefaNaoEncontradaException Se a tarefa com o título especificado não for encontrada.
     */
    // Remover tarefa pelo título, lançando a exceção personalizada se a tarefa não for encontrada
    public void removerTarefaPorTitulo(String titulo) throws TarefaNaoEncontradaException {
        boolean encontrada = tarefas.removeIf(tarefa -> tarefa.getTitulo().equalsIgnoreCase(titulo));
        if (!encontrada) {
            throw new TarefaNaoEncontradaException("Tarefa com o título '" + titulo + "' não foi encontrada.");
        }
    }

    /**
     * Altera o estado de uma tarefa com base no título.
     *
     * @param titulo O título da tarefa cujo estado deve ser alterado.
     * @param novoEstado O novo estado a ser definido para a tarefa.
     * @throws TarefaNaoEncontradaException Se a tarefa com o título especificado não for encontrada.
     */
    // Alterar o estado de uma tarefa, lançando exceção se não encontrar
    public void alterarEstadoTarefa(String titulo, Tarefa.Estado novoEstado) throws TarefaNaoEncontradaException {
        boolean encontrada = false;
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getTitulo().equalsIgnoreCase(titulo)) {
                tarefa.setEstado(novoEstado);
                encontrada = true;
                break;
            }
        }

        if (!encontrada) {
            throw new TarefaNaoEncontradaException("Tarefa com o título '" + titulo + "' não foi encontrada.");
        }
    }

    /**
     * Salva as tarefas em um arquivo XML, incluindo título, descrição, data de criação,
     * prioridade e estado de cada tarefa.
     */
    // Salvar tarefas em um arquivo XML com tratamento de exceções de I/O
    public void salvarTarefasEmXML() {
        try {
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            Document doc = docBuilder.newDocument();

            Element rootElement = doc.createElement("tarefas");
            doc.appendChild(rootElement);

            for (Tarefa tarefa : tarefas) {
                Element tarefaElement = doc.createElement("tarefa");
                rootElement.appendChild(tarefaElement);

                Element titulo = doc.createElement("titulo");
                titulo.appendChild(doc.createTextNode(tarefa.getTitulo()));  // Apenas o título
                tarefaElement.appendChild(titulo);

                Element descricao = doc.createElement("descricao");
                descricao.appendChild(doc.createTextNode(tarefa.getDescricao()));  // Apenas a descrição, sem toString()
                tarefaElement.appendChild(descricao);

                Element dataCriacao = doc.createElement("dataCriacao");
                dataCriacao.appendChild(doc.createTextNode(tarefa.getDatacriacao().toString()));  // Certifique-se que getDataCriacao() retorna a data corretamente
                tarefaElement.appendChild(dataCriacao);

                Element prioridade = doc.createElement("prioridade");
                prioridade.appendChild(doc.createTextNode(String.valueOf(tarefa.getPrioridade().toString())));  // Salvar o índice da prioridade
                tarefaElement.appendChild(prioridade);

                Element estado = doc.createElement("estado");
                estado.appendChild(doc.createTextNode(String.valueOf(tarefa.getEstado().toString())));  // Salvar o índice do estado
                tarefaElement.appendChild(estado);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            // Configurações para identação
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

            // Adiciona manualmente o DTD ao transformer
            transformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, "tarefas.dtd");

            DOMSource source = new DOMSource(doc);

            StreamResult result = new StreamResult(new File("tarefas.xml"));
            transformer.transform(source, result);

            System.out.println("Tarefas salvas com sucesso!");

        } catch (ParserConfigurationException | TransformerException e) {
            System.err.println("Erro ao salvar tarefas em XML: " + e.getMessage());
        }
    }

    /**
     * Carrega tarefas de um arquivo XML e adiciona à lista de tarefas.
     *
     * @param caminhoArquivo O caminho do arquivo XML de onde as tarefas serão carregadas.
     */
    // Carregar tarefas de um arquivo XML, lidando com possíveis erros de formato ou I/O
    public void carregarTarefasDeXML(String caminhoArquivo) {
        try {
            File arquivo = new File(caminhoArquivo);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(arquivo);
            doc.getDocumentElement().normalize();

            NodeList nList = doc.getElementsByTagName("tarefa");

            for (int i = 0; i < nList.getLength(); i++) {
                Element tarefaElement = (Element) nList.item(i);

                // Lê os valores dos sub-elementos
                String titulo = tarefaElement.getElementsByTagName("titulo").item(0).getTextContent();
                String descricao = tarefaElement.getElementsByTagName("descricao").item(0).getTextContent();

                // Lê a prioridade e estado como índices dos enums
                // Lê a prioridade como uma string e converte para o enum Prioridade
                String prioridadeValor = tarefaElement.getElementsByTagName("prioridade").item(0).getTextContent();
                Tarefa.Prioridade prioridade = Tarefa.Prioridade.valueOf(prioridadeValor.toUpperCase());  // Atribui o valor correto

// Lê o estado como uma string e converte para o enum Estado
                String estadoOpcao = tarefaElement.getElementsByTagName("estado").item(0).getTextContent();
                Tarefa.Estado estado = Tarefa.Estado.valueOf(estadoOpcao.toUpperCase());  // Atribui o valor correto
                // Cria uma nova tarefa e adiciona à lista
                Tarefa novaTarefa = new Tarefa(titulo, descricao, prioridade);
                novaTarefa.setEstado(estado);  // Define o estado
                tarefas.add(novaTarefa);
            }

            System.out.println("Tarefas carregadas de: " + caminhoArquivo);

        } catch (ParserConfigurationException | SAXException e) {
            System.err.println("Erro de formatação no arquivo XML: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Erro de entrada/saída ao carregar XML: " + e.getMessage());
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.err.println("Erro ao processar valores de prioridade ou estado: " + e.getMessage());
        }
    }

    /**
     * Gera um relatório HTML das tarefas pendentes.
     *
     * @param caminhoArquivo O caminho onde o arquivo HTML será salvo.
     */
    // Gerar relatório HTML com tratamento de exceções de I/O
    public void gerarRelatorioHTML(String caminhoArquivo) {
        String htmlContent = "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "<meta charset=\"UTF-8\">\n" +
                "<title>Relatório de Tarefas Pendentes</title>\n" +
                "<style>\n" +
                "body { font-family: Arial, sans-serif; background-color: #f8f0f7; margin: 0; padding: 20px;}\n" +
                "h1 { text-align: center; color: #d880c4; }\n" +
                "table { width: 100%; border-collapse: collapse; margin-top: 20px;}\n" +
                "table, th, td { border: 1px solid black; padding: 10px; text-align: left; }\n" +
                "th { background-color: #f2f2f2; color: #333; }\n" +
                "td { background-color: #fdfdfd; }\n" +
                "</style>\n" +
                "</head>\n" +
                "<body>\n" +
                "<h1>Relatório de Tarefas Pendentes</h1>\n" +
                "<table>\n" +
                "<tr>\n" +
                "<th>Título</th>\n" +
                "<th>Descrição</th>\n" +
                "<th>Data de Criação</th>\n" +
                "<th>Prioridade</th>\n" +
                "</tr>\n";

        // Filtrar as tarefas pendentes e ordenar por prioridade
        List<Tarefa> tarefasPendentes = new ArrayList<>();
        for (Tarefa tarefa : tarefas) {
            if (tarefa.getEstado() == Tarefa.Estado.PENDENTE) {
                tarefasPendentes.add(tarefa);
            }
        }

        // Ordenar as tarefas pendentes por prioridade (ALTA, MÉDIA, BAIXA)
        tarefasPendentes.sort(Comparator.comparing(Tarefa::getPrioridade));

        // Adicionar as tarefas ordenadas ao conteúdo HTML
        for (Tarefa tarefa : tarefasPendentes) {
            htmlContent += "<tr>\n" +
                    "<td>" + tarefa.getTitulo() + "</td>\n" +
                    "<td>" + tarefa.getDescricao() + "</td>\n" +
                    "<td>" + tarefa.getDatacriacao().toString() + "</td>\n" +
                    "<td>" + tarefa.getPrioridade().name() + "</td>\n" +
                    "</tr>\n";
        }

        htmlContent += "</table>\n</body>\n</html>";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            writer.write(htmlContent);
            System.out.println("Relatório HTML gerado com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao gerar o relatório HTML: " + e.getMessage());
        }
    }


}
