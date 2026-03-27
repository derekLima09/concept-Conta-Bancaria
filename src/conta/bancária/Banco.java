package conta.bancária;

import javax.swing.JOptionPane;
import java.text.DecimalFormat;

public class Banco {
    
    DecimalFormat duasCasas = new DecimalFormat("0.00");
    
    private String nome;
    private int id;
    private double saldo = 0.0;
    
    public Banco(String nome, int id, double saldo) {
        this.nome = nome;
        this.id = id;
        this.saldo = saldo;
    }
    public void exibirInformacoes() {
        JOptionPane.showMessageDialog(null, "Banco Digital C6 Bank"
        + "\nNome: " + nome
        + "\nID: " + id 
        + "\nSaldo: R$" + duasCasas.format(saldo));
    }
    public void setSaldo(int i, double valor) {
        switch(i) {
            case 1:
                saldo += valor;
                break;
            case 2:
                saldo -= valor;
                break;
        }
    }
    public double getSaldo() {
        return saldo;
    }
}
