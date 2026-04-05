package Computador;

public class MemoriaUSB
{
    private String nome;
    private int capacidade;

    public MemoriaUSB(String nome, int capacidade)
    {
        this.nome = nome;
        this.capacidade = capacidade;
    }

    String getNome()
    {
        return nome;
    }

    int  getCapacidade()
    {
        return capacidade;
    }
}