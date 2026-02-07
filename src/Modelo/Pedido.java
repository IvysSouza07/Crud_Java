package Modelo;

import java.time.LocalDateTime;

public class Pedido {
    private int id;
    private LocalDateTime dataPedido;
    private double valor;
    private int clienteId;
    private String nomeCliente;

    public Pedido() {
    }

    public Pedido(int id, LocalDateTime dataPedido, double valor, int clienteId, String nomeCliente) {
        this.id = id;
        this.dataPedido = dataPedido;
        this.valor = valor;
        this.clienteId = clienteId;
        this.nomeCliente = nomeCliente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDateTime dataPedido) {
        this.dataPedido = dataPedido;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
}
