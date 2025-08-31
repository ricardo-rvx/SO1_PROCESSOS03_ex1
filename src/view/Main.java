package view;

import javax.swing.JOptionPane;
import controller.RedesController;

public class Main {

    public static void main(String[] args) {
        
        RedesController redesController = new RedesController();
        int opcao = 0;
        while (opcao != 9) {
            String input = JOptionPane.showInputDialog(
                "Menu de Opções:\n" +
                "1 - Verificar Adaptadores e IPv4\n" +
                "2 - Fazer teste de Ping\n" +
                "9 - Sair"
            );
            try {
                opcao = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                continue; 
            }
            switch (opcao) {
                case 1:
                    redesController.ip();
                    break;
                case 2:
                    redesController.ping();
                    break;
                case 9:
                    JOptionPane.showMessageDialog(null, "Finalizando a aplicação.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
                    break;
            }
        }
    }
}