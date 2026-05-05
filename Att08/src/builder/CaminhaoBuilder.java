package builder;

import produto.Veiculo;

/**

 */
public class CaminhaoBuilder implements VeiculoBuilder {

    private final Veiculo veiculo;

    
    public CaminhaoBuilder() {
        this.veiculo = new Veiculo();
        this.veiculo.setTipo("Caminhão");
    }

    
    @Override
    public void montarMotor() {
        System.out.println("  [Caminhão] Instalando motor Diesel 13.0 I6 Turbo...");
        veiculo.setMotor("Diesel 13.0 I6 Turbo — 500 cv");
    }

  
    @Override
    public void montarTransmissao() {
        System.out.println("  [Caminhão] Instalando câmbio Manual 12v + Redutor...");
        veiculo.setTransmissao("Manual — 12 velocidades + Redutor");
    }

  
    @Override
    public void aplicarPintura() {
        System.out.println("  [Caminhão] Aplicando pintura Branco Padrão Frota...");
        veiculo.setCor("Branco Padrão Frota");
    }

  
    @Override
    public void montarRodas() {
        System.out.println("  [Caminhão] Montando 18 pneus de Borracha Reforçada...");
        veiculo.setRodas("Borracha Reforçada — Aro 22.5 (18 rodas)");
    }

    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }
}