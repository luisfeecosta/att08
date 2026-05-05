package builder;

import produto.Veiculo;

/**
 */
public class MotoBuilder implements VeiculoBuilder {

    private final Veiculo veiculo;

    /**
     
     */
    public MotoBuilder() {
        this.veiculo = new Veiculo();
        this.veiculo.setTipo("Moto");
    }

    /**
     
     */
    @Override
    public void montarMotor() {
        System.out.println("  [Moto] Instalando motor Bicilíndrico 600cc...");
        veiculo.setMotor("Bicilíndrico 600cc — 120 cv");
    }

    /**
    .
     */
    @Override
    public void montarTransmissao() {
        System.out.println("  [Moto] Instalando câmbio Sequencial 6 marchas...");
        veiculo.setTransmissao("Sequencial — 6 marchas");
    }

    /**
    
     */
    @Override
    public void aplicarPintura() {
        System.out.println("  [Moto] Aplicando pintura Vermelho Racing...");
        veiculo.setCor("Vermelho Racing");
    }

    /**

     */
    @Override
    public void montarRodas() {
        System.out.println("  [Moto] Montando rodas Esportivas Aro 17...");
        veiculo.setRodas("Esportiva — Aro 17 (2 rodas)");
    }

    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }
}