package simulacionCajero;

import cajero.Cajero;
import cliente.Client;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class SimulacionCajero {
    private Queue<Client> colaClientes;
    private Cajero cajero;
    private Random tiempoAleatorio;
    private int clientesAtendidos;

    public SimulacionCajero(){
        colaClientes = new LinkedList<>();
        cajero = new Cajero();
        tiempoAleatorio = new Random();
        clientesAtendidos = 0;
    }

    public void iniciarAtencionAlCliente(){
        int tiempoTranscurrido = 10 * 60;
        int proximaLlegada = generarTiempoLlegada();
        for( int minuto = 0; minuto < tiempoTranscurrido; minuto++ ){
            if(minuto == proximaLlegada){
                Client clienteNuevo = new Client(minuto, generarTiempoAtencion());
                colaClientes.add(clienteNuevo);
                proximaLlegada = minuto + generarTiempoLlegada();
            }
            if(cajero.estarLibre(minuto) && !colaClientes.isEmpty()){
                Client client = colaClientes.poll();
                cajero.atenderCliente(client,minuto);
                clientesAtendidos++;
            }
        }
        System.out.println("Clientes Atendidos: " +clientesAtendidos);
        System.out.println("Clientes en la cola despues de 10 horas: " +colaClientes.size());
        if(!colaClientes.isEmpty()){
            Client primerCliente = colaClientes.peek();
            System.out.println("Ha llegado el primer cliente no atendido  "+
                    (primerCliente.getHoraLlegada()/60)+ ":"+
                    String.format("%02d", primerCliente.getHoraLlegada() % 60));
        }
    }

    public int generarTiempoLlegada(){
        return 2 + tiempoAleatorio.nextInt(2);
    }

    public int generarTiempoAtencion(){
        return 2 + tiempoAleatorio.nextInt(3);
    }

}
