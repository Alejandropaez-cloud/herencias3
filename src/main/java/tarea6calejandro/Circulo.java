package tarea6calejandro;

import java.awt.Point;

public class Circulo extends Figura implements Movible {
    
    private int longitudRadio;
    private final double PI;
    private Point centro;

    
    public Circulo(String id, String color, int longitudRadio, double pI, Point centro) {
        super(id, color);
        this.longitudRadio = longitudRadio;
        PI = pI;
        this.centro = centro;
    }
    
    public int getLongitudRadio() {
        return longitudRadio;
    }
    public void setLongitudRadio(int longitudRadio) {
        this.longitudRadio = longitudRadio;
    }
    public double getPI() {
        return PI;
    }
    public Point getCentro() {
        return centro;
    }
    public void setCentro(Point centro) {
        this.centro = centro;
    }
    @Override
    public String toString() {
        
        return "Circulo [longitudRadio=" + longitudRadio + ", PI=" + PI + ", centro=" + centro + "]";
    }

    @Override
    public void mover(int dx, int dy) {
        
        throw new UnsupportedOperationException("Unimplemented method 'mover'");
    }

    
}
