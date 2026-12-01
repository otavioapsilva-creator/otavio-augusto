import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Revendedora {

    private List<Carro>listCarros;

    public  Revendedora(){
        listCarros = new ArrayList<>();
    }
    public void adicionarCarro(Carro c){
        listCarros.add(c);
    }
    public Carro buscarCarroPorPlaca(String placa){
        for (Carro carro : listCarros){
            if (carro.getPlaca().equalsIgnoreCase(placa)){
                return carro;
            }
        }
        return null;
    }
    public List<Carro>buscarPorAno(int ano){
        List<Carro> resultado = new ArrayList<>();
        for (Carro carro : listCarros){
            if (carro.getAno() == ano){
                resultado.add(carro);
            }
        }
        return resultado;
    }
    public List<Carro>buscarCarroePreco(String marca,double valorX,double valorY){
        List<Carro> resultado = new ArrayList<>();
        for (Carro carro : listCarros){
            if (carro.getMarca().equalsIgnoreCase(marca) && carro.getPreco() >= valorX && carro.getPreco() <= valorY) {

                resultado.add(carro);
            }
        }
        return resultado;
    }
}
