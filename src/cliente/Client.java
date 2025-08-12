package cliente;

public class Client {
    private int horaLlegada;
    private int tiempoAtencion;

    public Client (int horaLlegada, int tiempoAtencion){
        this.horaLlegada = horaLlegada;
        this.tiempoAtencion = tiempoAtencion;
    }

    public int getHoraLlegada() {
        return horaLlegada;
    }

    public int getTiempoAtencion() {
        return tiempoAtencion;
    }

    public String toString(){
        return "El cliente llega en minuto" +horaLlegada +
                " y tarda " + tiempoAtencion;
    }
}
