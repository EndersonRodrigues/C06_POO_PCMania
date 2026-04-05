package Main;

import Cliente.Cliente;
import Computador.Computador;
import Computador.MemoriaUSB;
import ProcessarPedido.ProcessarPedido;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner entrada = new Scanner(System.in);

        System.out.println("======================================================");
        System.out.println("Bem-vindo a loja PCMania!");
        System.out.println("======================================================");
        System.out.print("Informe seu nome:");
        String nomeCLiente = entrada.nextLine();
        System.out.print("Informe seu CPF:");
        String CPFCliente = entrada.nextLine();
        System.out.println("======================================================");
        Cliente cliente = new Cliente(nomeCLiente, CPFCliente);

        Computador computador1 = new Computador("Apple", 2130, "Processador Core i3, Memória RAM ou HD", 2200, 8, 500, "macOS Sequoia", 64);
        Computador computador2 = new Computador("Samsung", 3364, "Processador Core i5, Memória RAM ou HD", 3370, 16, 1, "Windows 8", 64);
        Computador computador3 = new Computador("Dell", 7808, "Processador Core i7, Memória RAM ou HD", 4500, 32, 2, "Windows 10", 64);
        MemoriaUSB memoriaUSB1 = new MemoriaUSB("Pen-drive", 16);
        MemoriaUSB memoriaUSB2 = new MemoriaUSB("Pen-drive", 32);
        MemoriaUSB memoriaUSB3 = new MemoriaUSB("HD Externo", 1);
        computador1.addMemoriaUSB(memoriaUSB1);
        computador2.addMemoriaUSB(memoriaUSB2);
        computador3.addMemoriaUSB(memoriaUSB3);

        System.out.println("Promoção 1:");
        System.out.println("======================================================");
        computador1.mostraPCConfigs();
        System.out.println("======================================================");
        System.out.println("Promoção 2:");
        System.out.println("======================================================");
        computador2.mostraPCConfigs();
        System.out.println("======================================================");
        System.out.println("Promoção 3:");
        System.out.println("======================================================");
        computador3.mostraPCConfigs();

        int promocaoEscolhida;
        do
        {
            System.out.println("======================================================");
            System.out.println("Adicionar ao carrinho:");
            System.out.println("======================================================");

            System.out.println("1. Promoção 1");
            System.out.println("2. Promoção 2");
            System.out.println("3. Promoção 3");
            System.out.println("0. Sair");
            System.out.println("======================================================");

            promocaoEscolhida = entrada.nextInt();

            if (promocaoEscolhida == 1)
            {
                cliente.computadoresComprados[cliente.quantidadeComputadores] = computador1;
                cliente.quantidadeComputadores++;
                ProcessarPedido.enviarPedido(cliente.computadoresComprados);
            }
            else if (promocaoEscolhida == 2)
            {
                cliente.computadoresComprados[cliente.quantidadeComputadores] = computador2;
                cliente.quantidadeComputadores++;
                ProcessarPedido.enviarPedido(cliente.computadoresComprados);
            }
            else if (promocaoEscolhida == 3)
            {
                cliente.computadoresComprados[cliente.quantidadeComputadores] = computador3;
                cliente.quantidadeComputadores++;
                ProcessarPedido.enviarPedido(cliente.computadoresComprados);
            }
            else if (promocaoEscolhida == 0)
            {
                System.out.println("Saindo");
            }
            else
            {
                System.out.println("Opção inválida!");
            }

        }while(promocaoEscolhida != 0);

        double totalCompra = cliente.calculaTotalCompra();
        System.out.println("======================================================");
        System.out.println("Resumo da compra:");
        System.out.println("Cliente: " + cliente.getNomeCliente());
        System.out.println("CPF: " + cliente.getCpfCliente());
        System.out.println("======================================================");

        for (int i = 0; i < cliente.quantidadeComputadores; i++) {
            System.out.println("Item " + (i + 1) + ":");
            cliente.computadoresComprados[i].mostraPCConfigs();
            System.out.println("------------------------------------------------------");
        }

        System.out.println("Total da compra: R$" + totalCompra);
        System.out.println("======================================================");

        entrada.close();//lembrar de fechar entrada de dados
    }
}
