package tarea6calejandro;

public final class Triangulo {

    // Atributos 
    private Point esquinaDer;
    private Point esquinaIzq;
    private Point punta;

    // Constructor
    public Triangulo(Point esquinaDer, Point esquinaIzq, Point punta) {
        this.esquinaDer = esquinaDer;
        this.esquinaIzq = esquinaIzq;
        this.punta = punta;
    }

    // Getters y setters
    public Point getEsquinaDer() {
        return esquinaDer;
    }
    public void setEsquinaDer(Point esquinaDer) {
        this.esquinaDer = esquinaDer;
    }
    public Point getEsquinaIzq() {
        return esquinaIzq;
    }
    public void setEsquinaIzq(Point esquinaIzq) {
        this.esquinaIzq = esquinaIzq;
    }
    public Point getPunta() {
        return punta;
    }
    public void setPunta(Point punta) {
        this.punta = punta;
    }

    

}
