package conta.bancária;

import javax.swing.JOptionPane;

public class ContaBancária {

    public static void main(String[] args) {
        
        String nome = "";
        int id = 0;
        double saldo = 0.0, valor = 0.0;
        boolean operacao = true, validacao = true;
        
        JOptionPane.showMessageDialog(null, "Bem vindo ao sistema de criação de conta bancária do Banco Digital C6 Bank!");
        
        while(operacao) {
            nome = JOptionPane.showInputDialog("Insira o seu nome: ");
            if(nome.matches("[\\p{L} ]+")){
                operacao = false;
            } else {
                JOptionPane.showMessageDialog(null, "Por favor, insira apenas letras!");
            }
        } operacao = true;
        
        id = Integer.parseInt(JOptionPane.showInputDialog("Crie um ID para a sua nova conta bancária: "));
        
        Banco conta1 = new Banco(nome, id, saldo);
        
        conta1.exibirInformacoes();
        
        while(operacao) {
            int i = 0;
            try {
                i = Integer.parseInt(JOptionPane.showInputDialog("Qual movimentação você deseja fazer? "
                    + "\n( Depositar = 1 ) "
                    + "\n( Resgatar = 2 ) "
                    + "\n( Cancelar = 3 )"));
            } catch(NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, insira um número válido! \n( 1, 2 ou 3 )");
            }
            
            switch(i) {
                case 1:
                    try {
                        valor = Double.parseDouble(JOptionPane.showInputDialog("Insira o valor que deseja depositar: "));
                    } catch(NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Por favor, insira um número válido!");
                    }
                    conta1.setSaldo(i, valor);
                    JOptionPane.showMessageDialog(null, "Valor depositado com sucesso!");
                    conta1.exibirInformacoes();
                    break;
                case 2:
                    try {
                        while(validacao) {
                            valor = Double.parseDouble(JOptionPane.showInputDialog("Insira o valor que deseja resgatar: "));
                            if(valor > conta1.getSaldo()) {
                                JOptionPane.showMessageDialog(null, "Você não possui tal quantia para ser resgatada.");
                            } else if(valor <= 0) {
                                JOptionPane.showMessageDialog(null, "Valor impossivel de ser resgatado.");
                            } else {
                                validacao = false;
                            }
                        }
                    } catch(NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Por favor, insira um número válido!");
                    }
                        conta1.setSaldo(i, valor);
                        JOptionPane.showMessageDialog(null, "Valor resgatado com sucesso!");
                        conta1.exibirInformacoes();                    
                        break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Obrigado por escolher o Banco Digital C6 Bank!");
                    operacao = false;
                    break;
            }
            
        }
        
    }
    
}