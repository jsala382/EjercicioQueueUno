package cajero;

import cliente.Client;

public class Cajero {
    private int tiempoLibre;

    public Cajero(){
        this.tiempoLibre = 0;
    }

    public boolean estarLibre( int minutoActual){
        return minutoActual >= tiempoLibre;
    }

    public void atenderCliente(Client client, int minutoActual){
        tiempoLibre = minutoActual + client.getTiempoAtencion();
    }
}
