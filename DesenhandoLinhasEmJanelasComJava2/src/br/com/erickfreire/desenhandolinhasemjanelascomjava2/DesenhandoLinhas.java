package br.com.erickfreire.desenhandolinhasemjanelascomjava2;

import java.awt.Graphics;

import javax.swing.JPanel;

public class DesenhandoLinhas extends JPanel {
	 @Override
	    protected void paintComponent(Graphics g) {

	super.paintComponent(g);

int largura = getWidth();
int altura = getHeight();
int passos = 20; 


for (int i = 0; i <= passos; i++) {
    int x1 = 0;
    int y1 = i * altura / passos;
    int x2 = i * largura / passos;
    int y2 = altura;
    g.drawLine(x1, y1, x2, y2);
}


for (int i = 0; i <= passos; i++) {
    int x1 = largura;
    int y1 = i * altura / passos;
    int x2 = largura - i * largura / passos;
    int y2 = altura;
    g.drawLine(x1, y1, x2, y2);
}


for (int i = 0; i <= passos; i++) {
    int x1 = 0;
    int y1 = altura - i * altura / passos;
    int x2 = i * largura / passos;
    int y2 = 0;
    g.drawLine(x1, y1, x2, y2);
}


for (int i = 0; i <= passos; i++) {
    int x1 = largura;
    int y1 = altura - i * altura / passos;
    int x2 = largura - i * largura / passos;
    int y2 = 0;
    g.drawLine(x1, y1, x2, y2);
}


}
}
