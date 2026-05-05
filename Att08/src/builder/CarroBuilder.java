package builder;

import produto.Veiculo;

/**

 *

 * 
 */
public class CarroBuilder implements VeiculoBuilder {

  
    private final Veiculo veiculo;

  
    public CarroBuilder() {
        this.veiculo = new Veiculo();
        this.veiculo.setTipo("Carro");
    }

   
    @Override
    public void montarMotor() {
        System.out.println("  [Carro] Instalando motor Flex 1.0 Turbo...");
        veiculo.setMotor("Flex 1.0 Turbo — 130 cv");
    }

  
    @Override
    public void montarTransmissao() {
        System.out.println("  [Carro] Instalando transmissão Automática CVT (6v)...");
        veiculo.setTransmissao("Automática CVT — 6 velocidades");
    }


    @Override
    public void aplicarPintura() {
        System.out.println("  [Carro] Aplicando pintura Prata Metálica...");
        veiculo.setCor("Prata Metálica");
    }

   
    @Override
    public void montarRodas() {
        System.out.println("  [Carro] Montando rodas de Liga Leve Aro 15...");
        veiculo.setRodas("Liga Leve — Aro 15 (4 rodas)");
    }


    @Override
    public Veiculo getVeiculo() {
        return veiculo;
    }
}