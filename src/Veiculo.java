public class Veiculo {
    private String marca;
    private String modelo;
    private Integer ano;

    public void acelerar(){
        System.out.println("Acelerou");
    }
    public void acelerar(Integer velocidade){
        System.out.println("Acelerou até " + velocidade + " km");
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }
}