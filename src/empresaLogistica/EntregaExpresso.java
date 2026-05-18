package empresaLogistica;

public class EntregaExpresso extends Entrega{

    public EntregaExpresso(String destino, int distancia) {
        super(destino, distancia);
    }

    @Override
    public double calcularTempoEntrega() {
        return super.calcularTempoEntrega()*0.5;
    }
}
