/* Projeto: Calculadora de Bhaskara
Aluna: Luciene Martins Pinto - Bom Jesus PI 2026
 Comentário: Com ajuda da Inteligência Artificial (Meta AI),
   consegui entender o versionamento no GitHub e quase não tive dificuldade para criar a calculadora.*/

import javax.swing.*;
import java.awt.*;

public class BhaskaraJanela extends JFrame {
    private JTextField campoA, campoB, campoC;
    private JLabel resultado;
    
    public BhaskaraJanela() {
        setTitle("Calculadora Bhaskara - Atividade 2");
        setSize(450, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel(" Valor de A:"));
        campoA = new JTextField();
        add(campoA);

        add(new JLabel(" Valor de B:"));
        campoB = new JTextField();
        add(campoB);

        add(new JLabel(" Valor de C:"));
        campoC = new JTextField();
        add(campoC);

        JButton botao = new JButton("Calcular");
        add(botao);

        resultado = new JLabel(" Resultado aqui");
        add(resultado);

        botao.addActionListener(e -> {
            try {
                double a = Double.parseDouble(campoA.getText());
                double b = Double.parseDouble(campoB.getText());
                double c = Double.parseDouble(campoC.getText());

                if (a == 0) {
                    resultado.setText("A nao pode ser 0!");
                    return;
                }

                double delta = b * b - 4 * a * c;

                if (delta < 0) {
                    resultado.setText("Delta: " + delta + " - Sem raiz real");
                } else {
                    double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                    double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                    resultado.setText("Delta: " + delta + " | x1=" + x1 + " x2=" + x2);
                }
            } catch (Exception ex) {
                resultado.setText("Digite apenas numeros!");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new BhaskaraJanela();
    }
}

