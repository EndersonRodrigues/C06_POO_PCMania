package Cliente;

import Computador.Computador;

public class Cliente
{
    private String nomeCliente;
    private String cpfCliente;
    public Computador[] computadoresComprados = new Computador[10];
    public int quantidadeComputadores = 0;

    public String getNomeCliente()
    {
        return nomeCliente;
    }

    public String  getCpfCliente()
    {
        return cpfCliente;
    }

    public Cliente(String nome, String cpf)
    {
        this.nomeCliente = nome;
        this.cpfCliente = cpf;
    }

    public double calculaTotalCompra()
    {
        double total = 0;
        for (int i = 0; i < quantidadeComputadores; i++)
        {
            total += computadoresComprados[i].getPreco();
        }
        return total;
    }
}