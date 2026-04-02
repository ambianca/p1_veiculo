public class Carro extends Veiculo{
  @Override
    public void acelerar(){
      System.out.println("Carro da marca " + getMarca() + ", modelo " + getModelo() + " e ano " + getAno() + " acelerou");
    }
}
