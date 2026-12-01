import java.time.LocalDate;

public class Carro {

     private String marca;
     private String modelo;
     private String placa;
     private int ano;
     private double preco;
     private LocalDate data_de_aquisicao;

    public Carro(String marca, String modelo, String placa, int ano, double preco, LocalDate data_de_aquisicao) {
       setMarca(marca);
        setModelo(modelo);
        setPlaca(placa);
        setAno(ano);
        setPreco(preco);
        setData_de_aquisicao(data_de_aquisicao);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()){
            throw new IllegalArgumentException("marca invalida");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()){
            throw new IllegalArgumentException("modelo invalido");
        }
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank()){
            throw new IllegalArgumentException("placa invalida");
        }
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano <0){
            throw new IllegalArgumentException("ano invalido");
        }
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0 ){
            throw new IllegalArgumentException("preço invalido");
        }
        this.preco = preco;
    }

    public LocalDate getData_de_aquisicao() {
        return data_de_aquisicao;
    }

    public void setData_de_aquisicao(LocalDate data_de_aquisicao) {
        this.data_de_aquisicao = data_de_aquisicao;
    }
    public double calcularDepreciacao(int anoFuturo) throws Exception{
        int anoAtual = LocalDate.now().getYear();
        if (anoFuturo <= anoAtual) {

            throw new IllegalArgumentException("Ano invalido ");
        }
        int anos = anoFuturo - anoAtual;
        double taxa;
        if (ano < 2016){
            taxa = 0.07;
        }else{
            taxa = 0.05;
        }
        double valorFinal = preco * Math.pow((1-taxa),anos);
        return valorFinal;
        }

    @Override
    public String toString() {
        return "Carro{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", ano=" + ano +
                ", preco=" + preco +
                ", data_de_aquisicao=" + data_de_aquisicao +
                '}';
    }
}




