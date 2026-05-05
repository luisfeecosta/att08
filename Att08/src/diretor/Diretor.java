package diretor;

import builder.VeiculoBuilder;
import produto.Veiculo;


public class Diretor {

  
    private VeiculoBuilder builder;

    
    public void setBuilder(VeiculoBuilder builder) {
        this.builder = builder;
    }

  
    public void construirVeiculo() {
        if (builder == null) {
            throw new IllegalStateException(
                "Nenhum Builder configurado! Use setBuilder() antes de construir."
            );
        }

        System.out.println("  >> Iniciando linha de montagem...");
        builder.montarMotor();        // Passo 1
        builder.montarTransmissao();  // Passo 2
        builder.aplicarPintura();     // Passo 3
        builder.montarRodas();        // Passo 4
        System.out.println("  >> Montagem concluída!\n");
    }

    
    public Veiculo getVeiculo() {
        return builder.getVeiculo();
    }
}