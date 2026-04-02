//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Veiculo veiculo = new Veiculo();

        veiculo.setAno(2020);
        veiculo.setMarca("Yamaha");
        veiculo.setModelo("FZ25");

        veiculo.acelerar();
        veiculo.acelerar(80);

        Carro carro = new Carro();

        carro.setAno(2020);
        carro.setMarca("FORD");
        carro.setModelo("KA");

        carro.acelerar();
        carro.acelerar(80);
    }

}