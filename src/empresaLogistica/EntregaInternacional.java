package empresaLogistica;

public class EntregaInternacional extends Entrega{
    public EntregaInternacional(String destino, int distancia) {
        super(destino, distancia);
    }

    @Override
    public double calcularTempoEntrega() {
      return super.calcularTempoEntrega()+5;
    }
}
