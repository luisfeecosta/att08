package builder;

import produto.Veiculo;


public interface VeiculoBuilder {

    void montarMotor();

  
    void montarTransmissao();


    void aplicarPintura();

  
    void montarRodas();

    /**
     * 
     *
     * @return 
     */
    Veiculo getVeiculo();
}