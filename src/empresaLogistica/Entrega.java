package empresaLogistica;

public class Entrega {
    private String destino;
    private int distancia;

    public Entrega(String destino, int distancia) {
        this.destino = destino;
        this.distancia = distancia;
    }

    public double calcularTempoEntrega(){
        return distancia/100;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getDistancia() {
        return distancia;
    }

    public void setDistancia(int distancia) {
        this.distancia = distancia;
    }
}
