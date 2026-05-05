import builder.CarroBuilder;
import builder.CaminhaoBuilder;
import builder.MotoBuilder;
import builder.VeiculoBuilder;
import diretor.Diretor;
import produto.Veiculo;


public class Main {

    public static void main(String[] args) {

        
        Diretor diretor = new Diretor();

        
        System.out.println("=============================================");
        System.out.println("         MONTANDO CARRO DE PASSEIO           ");
        System.out.println("=============================================");

        VeiculoBuilder carroBuilder = new CarroBuilder();
        diretor.setBuilder(carroBuilder);
        diretor.construirVeiculo();

        Veiculo carro = diretor.getVeiculo();
        carro.exibirFicha();

        System.out.println();

   
        System.out.println("=============================================");
        System.out.println("         MONTANDO CAMINHAO DE CARGA          ");
        System.out.println("=============================================");

        VeiculoBuilder caminhaoBuilder = new CaminhaoBuilder();
        diretor.setBuilder(caminhaoBuilder);
        diretor.construirVeiculo();

        Veiculo caminhao = diretor.getVeiculo();
        caminhao.exibirFicha();

        System.out.println();

        System.out.println("=============================================");
        System.out.println("         MONTANDO MOTO ESPORTIVA             ");
        System.out.println("=============================================");

        VeiculoBuilder motoBuilder = new MotoBuilder();
        diretor.setBuilder(motoBuilder);
        diretor.construirVeiculo();

        Veiculo moto = diretor.getVeiculo();
        moto.exibirFicha();
    }
}
