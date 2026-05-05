package produto;

/**
 * Produto final do padrão Builder.
 *
 * Representa um veículo completamente montado.
 * Seus atributos são preenchidos passo a passo pelos Builders concretos.
 * O cliente nunca monta um Veiculo diretamente — sempre usa o Builder.
 */
public class Veiculo {

    
    private String tipo;
    private String motor;
    private String transmissao;
    private String cor;
    private String rodas;

    
    public Veiculo() { }



    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public void setTransmissao(String transmissao) {
        this.transmissao = transmissao;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setRodas(String rodas) {
        this.rodas = rodas;
    }

   

    public String getTipo()         { return tipo; }
    public String getMotor()        { return motor; }
    public String getTransmissao()  { return transmissao; }
    public String getCor()          { return cor; }
    public String getRodas()        { return rodas; }

 
    public void exibirFicha() {
        String linha = "─".repeat(45);
        System.out.println(linha);
        System.out.printf("  FICHA TÉCNICA — %s%n", tipo.toUpperCase());
        System.out.println(linha);
        System.out.printf("  %-15s : %s%n", "Motor",        motor);
        System.out.printf("  %-15s : %s%n", "Transmissão",  transmissao);
        System.out.printf("  %-15s : %s%n", "Cor",          cor);
        System.out.printf("  %-15s : %s%n", "Rodas",        rodas);
        System.out.println(linha);
    }
}