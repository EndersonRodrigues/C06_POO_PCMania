package Computador;

public class Computador
{
    private String marca;
    private float preco;
    private HardwareBasico[] hardwareBasico = new HardwareBasico[3];
    private SistemaOperacional sistemaOperacional = new SistemaOperacional();
    private MemoriaUSB memoriaUSB;

    public float getPreco()
    {
        return preco;
    }

    public Computador(String marca, float preco, String nomeHardware, float capacidadeHardware1, float capacidadeHardware2, float capacidadeHardware3, String nomeSistema, int tipoSistema)
    {
        this.marca = marca;
        this.preco = preco;
        hardwareBasico[0] = new HardwareBasico(nomeHardware, capacidadeHardware1);
        hardwareBasico[1] = new HardwareBasico(nomeHardware, capacidadeHardware2);
        hardwareBasico[2] = new HardwareBasico(nomeHardware, capacidadeHardware3);
        sistemaOperacional.setNome(nomeSistema);//aqui estou usando o set para definir o nome do Sistema (ja que é um private)
        sistemaOperacional.setTipo(tipoSistema);//fazendo a mesma coisa com o set
    }

    public void mostraPCConfigs()
    {
        System.out.println("Marca:" + marca);
        System.out.println("Preço:R$" + preco);
        System.out.println(sistemaOperacional.getNome());
        System.out.println(hardwareBasico[0].getNome());
        System.out.println(hardwareBasico[0].getCapacidade() + " Mhz");
        System.out.println(hardwareBasico[1].getCapacidade() + "Gb de Memória RAM");
        System.out.println(hardwareBasico[2].getCapacidade() + "Gb de HD");
        System.out.println(sistemaOperacional.getTipo() + " bits");

        if (memoriaUSB != null)
        {
            System.out.println(memoriaUSB.getNome() + " de " + memoriaUSB.getCapacidade() + "Gb");
        }
    }

    public void addMemoriaUSB(MemoriaUSB musb)
    {
        this.memoriaUSB = musb;
    }
}
