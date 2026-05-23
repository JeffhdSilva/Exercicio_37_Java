package poo.ex_37;

import java.awt.Color;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

/**
 *
 * @author Jefferson
 */
public class Ex_37 {

    public static void main(String[] args) {
        // Criamos o objeto 'op' a partir da classe OpMatematicas
        Calculadora op = new Calculadora();

        int resposta;

        do {

            // Imagem para os blocos de digitar os numeros.
            URL urlImagem = Ex_37.class.getResource("/imagens/blocos-numericoss.png");
            ImageIcon iconeCustomizado = new ImageIcon(urlImagem);

            // Imagem para os blocos de escolha de operadores.
            URL urlImagem2 = Ex_37.class.getResource("/imagens/operacaoo.png");
            ImageIcon iconeCustomizado2 = new ImageIcon(urlImagem2);

            // Imagem para o bloco da pergunta se deseja fazer outra operação.
            URL urlImagem4 = Ex_37.class.getResource("/imagens/perguntaa.png");
            ImageIcon iconeCustomizado4 = new ImageIcon(urlImagem4);

            // Imagem para o bloco de cancelar a operação.
            URL urlImagem5 = Ex_37.class.getResource("/imagens/cancelarr.png");
            ImageIcon iconeCustomizado5 = new ImageIcon(urlImagem5);

            try {

                // UI para as cores dos blocos.
                UIManager.put("OptionPane.background", Color.LIGHT_GRAY);
                UIManager.put("Panel.background", Color.WHITE);

                String numero1Html = "<html>"
                        + "<body style = 'width: 200px;'>"
                        + "<p><i><u><font color ='blue'>Digite o 1º numero: </font</u</i</p>"
                        + "</body>"
                        + "</html>";

                String numero2Html = "<html>"
                        + "<body style = 'width: 200px;'>"
                        + "<p><i><u><font color ='blue'>Digite o 2º numero: </font</u</i</p>"
                        + "</body>"
                        + "</html>";

                // Coleta de daos do 1º e do 2º numero.
                double n1 = Double.parseDouble((String) JOptionPane.showInputDialog(
                        null,
                        numero1Html,
                        "Mini Calculadora V.002",
                        JOptionPane.PLAIN_MESSAGE,
                        iconeCustomizado,
                        null,
                        null
                ));
                double n2 = Double.parseDouble((String) JOptionPane.showInputDialog(
                        null,
                        numero2Html,
                        "Mini Calculadora V.002",
                        JOptionPane.PLAIN_MESSAGE,
                        iconeCustomizado,
                        null,
                        null
                ));

                // Class Object para apresentar as operações matermaticas.
                Object[] operacoes = {"Soma", "Subtração", "Multiplicação", "Divisão"};
                String operacoesHtml = "<html>"
                        + "<body style = 'width: 200px;'>"
                        + "<p><i><font color ='blue'>Escolha uma Operação</font</i</p>"
                        + "</body>"
                        + "</html>";
                String opcao = (String) JOptionPane.showInputDialog(
                        null,
                        operacoesHtml,
                        "Operações",
                        JOptionPane.QUESTION_MESSAGE,
                        iconeCustomizado2,
                        operacoes,
                        operacoes[0]
                );

                // Pega os numeros que foram digitados e levar para a "class Calculadora" e ela retornar a operação.
                switch (opcao) {
                    case "Soma" ->
                        op.exibirSoma(n1, n2);
                    case "Subtração" ->
                        op.exibirSubtracao(n1, n2);
                    case "Multiplicação" ->
                        op.exibirMultiplicacao(n1, n2);
                    case "Divisão" ->
                        op.exibirDivisao(n1, n2);
                }

                // Verifica se foi digitado um texto ou se deixou o campo em branco.
            } catch (NumberFormatException e) {
                String invalidoHtml = "<html>"
                        + "<body style = 'width: 200px;'>"
                        + "<p><i><font color ='blue'>Erro: Voce digitou um algo inválido</font</i</p>"
                        + "</body>"
                        + "</html>";
                JOptionPane.showMessageDialog(
                        null,
                        invalidoHtml,
                        "Atenção",
                        JOptionPane.ERROR_MESSAGE,
                        iconeCustomizado5
                );
            } catch (java.lang.NullPointerException e) {
                String invalidoHtml = "<html>"
                        + "<body style = 'width: 200px;'>"
                        + "<p><i><font color ='blue'>Erro: Valor inexistente</font</i</p>"
                        + "</body>"
                        + "</html>";
                JOptionPane.showMessageDialog(
                        null,
                        invalidoHtml,
                        "Atenção",
                        JOptionPane.ERROR_MESSAGE,
                        iconeCustomizado5
                );
            }

            // Laço de repetição caso queria fazer uma outra operação ou não.
            String respostaHtml = "<html>"
                    + "<body style = 'width: 200px;'>"
                    + "<p><i><font color ='blue'>Deseja fazer outra operação?</font</i</p>"
                    + "</body>"
                    + "</html>";
            resposta = JOptionPane.showConfirmDialog(
                    null,
                    respostaHtml,
                    "Confirmar",
                    JOptionPane.YES_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    iconeCustomizado4
            );

        } while (resposta == JOptionPane.YES_OPTION);

        op.obterInfo();
    }

}

