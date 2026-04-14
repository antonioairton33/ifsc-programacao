package gui;

import javax.swing.JOptionPane;

public class TesteOptionPane {

	public static void main(String[] args) {
		
		
		double a, b, c;
		a = Double.valueOf(JOptionPane.showInputDialog("Digite o primeiro operando:"));
		
		b = Double.valueOf(JOptionPane.showInputDialog("Digite o segundo operando:"));
		String [] opcoes = new String[]{"soma", "sub", "mult", "divisao"};
		int indiceOpcao = JOptionPane.showOptionDialog(
				null, 
				"Selecione uma operação:", 
				null, 0, 0, null, opcoes, opcoes[0]);
		
		switch (indiceOpcao) {
		case 0: // soma
			c = a + b;
			JOptionPane.showConfirmDialog(null, "A + B = " + c);
			
			break;
		case 1: // sub
			c = a - b;
			JOptionPane.showConfirmDialog(null, "A - B = " + c);
			
			break;
		case 2: //mult
			c = a * b;
			JOptionPane.showConfirmDialog(null, "A * B = " + c);
		case 3: //divi
			if (b != 0) {
				c = a/b;
				JOptionPane.showConfirmDialog(null, "A / B = " + c);
			} else {
				JOptionPane.showConfirmDialog(null, "B = 0, divisão inválida!");
			}
			break;
		}
		/*
		double c = 10;
		if (b != 0) {
			c = a/b;
			JOptionPane.showConfirmDialog(null, "A / B = " + c);
		} else {
			JOptionPane.showConfirmDialog(null, "B = 0, divisão inválida!");
		}
		*/

	}

}
