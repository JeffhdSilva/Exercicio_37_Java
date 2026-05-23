package poo.ex_37;

import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

/**
 *
 * @author Jefferson
 */
public class Calculadora {

    URL urlImagem3 = Calculadora.class.getResource("/imagens/iguall.png");

    ImageIcon iconeCustomizado3 = new ImageIcon(urlImagem3);

    public String modelo = "CalcJava - V.002";

    public void exibirSoma(double a, double b) {
        double soma = a + b;
        String resultadoHtml = "<html>"
                + "<body style = 'width: 200px;'>"
                + "<p><i><font color ='blue'>O resultado da soma é: " + soma + "</font</i</p>"
                + "</body>"
                + "</html>";
        JOptionPane.showMessageDialog(
                null,
                resultadoHtml,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE,
                iconeCustomizado3);
    }

    public void exibirSubtracao(double a, double b) {
        double subtracao = a - b;
        String resultadoHtml = "<html>"
                + "<body style = 'width: 200px;'>"
                + "<p><i><font color ='blue'>O resultado da Subtração é: " + subtracao + "</font</i</p>"
                + "</body>"
                + "</html>";
        JOptionPane.showMessageDialog(
                null,
                resultadoHtml,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE,
                iconeCustomizado3);
    }

    public void exibirMultiplicacao(double a, double b) {
        double multiplicacao = a * b;
        String resultadoHtml = "<html>"
                + "<body style = 'width: 200px;'>"
                + "<p><i><font color ='blue'>O resultado da Multiplicação é: " + multiplicacao + "</font</i</p>"
                + "</body>"
                + "</html>";
        JOptionPane.showMessageDialog(
                null,
                resultadoHtml,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE,
                iconeCustomizado3);
    }

    public void exibirDivisao(double a, double b) {
        if (b == 0) {
            String Erro = "<html>"
                    + "<body style = 'width: 200px;'>"
                    + "<p><b><font color ='blue'>Erro: Não é possível dividir por zero.</font</b</p>"
                    + "</body>"
                    + "</html>";
            JOptionPane.showMessageDialog(
                    null,
                    Erro,
                    "Atenção",
                    JOptionPane.ERROR_MESSAGE);
        } else {
            double divisao = a / b;
            String MResultado = "<html>"
                    + "<body style = 'width: 200px;'>"
                    + "<p><b><font color ='blue'>O resultado da soma é: " + divisao + "</font</b</p>"
                    + "</body>"
                    + "</html>";
            JOptionPane.showMessageDialog(
                    null,
                    MResultado,
                    "Resultado",
                    JOptionPane.INFORMATION_MESSAGE,
                    iconeCustomizado3);
        }
    }

    public void obterInfo() {
        JOptionPane.showMessageDialog(
                null, 
                modelo,
                "Modelo da Caculadora", 
                JOptionPane.INFORMATION_MESSAGE
        );
    }

}