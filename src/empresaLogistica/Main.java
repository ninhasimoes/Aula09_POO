package empresaLogistica;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


      SistemaLogistica sl = new SistemaLogistica();


      Entrega normal = new Entrega("Guarulhos", 300);
      Entrega expresso = new EntregaExpresso("RJ",300);
      Entrega internacional = new Entrega("NY",8000);

        System.out.println("Destino: "+normal.getDestino()+" - Distância: "+normal.getDistancia()+" - Tempo de entrega (Normal): "+sl.processarEntrega(normal));
        System.out.println("Destino: "+expresso.getDestino()+" - Distância: "+expresso.getDistancia()+" - Tempo de entrega (Expresso): "+sl.processarEntrega(expresso));
        System.out.println("Destino: "+internacional.getDestino()+" - Distância: "+internacional.getDistancia()+" - Tempo de entrega (Internacional): "+sl.processarEntrega(internacional));

    }

}
