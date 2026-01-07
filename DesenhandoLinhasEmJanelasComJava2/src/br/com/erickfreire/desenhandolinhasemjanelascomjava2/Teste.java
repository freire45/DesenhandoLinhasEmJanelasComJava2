package br.com.erickfreire.desenhandolinhasemjanelascomjava2;

import javax.swing.JFrame;

public class Teste {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Linhas dos Quatro Cantos");
        DesenhandoLinhas painel = new DesenhandoLinhas();
        frame.add(painel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

	}

}
