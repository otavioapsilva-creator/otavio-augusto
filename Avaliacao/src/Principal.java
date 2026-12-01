import java.time.LocalDate;
import java.util.List;

public class Principal {

    public static void main(String[] args) throws Exception {

        Carro c1 = new Carro("Volkswagen","Gol","FTX2A45",2010,21.000, LocalDate.of(2025,3,14));
        Carro c2 = new Carro("Chevrolet","Onix","JKM9B12",2015,38.000,LocalDate.of(2025,11,29));
        Carro c3 = new Carro("Honda", "Civic", "LPR4C67", 2010, 34.000, LocalDate.of(2024, 6, 7));
        Carro c4 = new Carro("Chevrolet","Cruze","QWE7D89",2019,79.000,LocalDate.of(2026,1,18));
        Carro c5 = new Carro("Volkswagen","Polo","ZTR1F23",2019,58.000,LocalDate.of(2025,8,25));


        Revendedora r = new Revendedora();
       r.adicionarCarro(c1);
       r.adicionarCarro(c2);
       r.adicionarCarro(c3);
       r.adicionarCarro(c4);
       r.adicionarCarro(c5);

        Carro carroEncontrado = r.buscarCarroPorPlaca("FTX2A45");

        if (carroEncontrado != null){
            System.out.println("carro encontrado pela placa : ");
            System.out.println(carroEncontrado);
            try {
                double valorDepreciado = carroEncontrado.calcularDepreciacao(2030);
                System.out.println("valor do carro no ano 2030 : R$ %.2f \n");

            }catch (Exception e){
                System.out.println("Erro"+e.getMessage());
            }
        }else {
            System.out.println("carro nao encontrado");
        }
        List<Carro>listAno=r.buscarPorAno(2015);
        for (Carro c : listAno){
            System.out.println(c);
        }
        System.out.println("carros da marca Chevrolet entre R$30000 e R$90000 : ");
        List<Carro> listaPreco = r.buscarCarroePreco("Chevrolet ",30000,90000);
        for (Carro c : listaPreco){
            System.out.println(c);
        }
    }
}
