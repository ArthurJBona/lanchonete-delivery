// ComboItem.java
import java.util.ArrayList;
import java.util.List;

public class ComboItem extends Item {
    private List<Item> items = new ArrayList<>();
    private double desconto; // ex: 10 = 10%
    private double descontoEspecial;

    public ComboItem(String id, String nome, double desconto) {
        super(id, nome);
        setDesconto(desconto);
    }

    public void addItem(Item item) {
        if (item == null) throw new IllegalArgumentException("item nulo");
        items.add(item);
    }

    public List<Item> getItems() {
        return new ArrayList<>(items); // cópia para proteger lista interna
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {

    if (desconto < 0 || desconto > 100)
    throw new IllegalArgumentException("desconto inválido");

    int quantpedido = items.size();

    if(items.isEmpty()) {
        System.out.println("Quantidade zerada !");
    }else if(quantpedido > 1 && quantpedido < 3){
        descontoEspecial = 5;
    }else if(quantpedido >= 3 && quantpedido < 5){
        descontoEspecial = 7.5;
    }else if(quantpedido >= 5 && quantpedido < 7){
        descontoEspecial = 10;
    }else if(quantpedido >= 8 && quantpedido < 10){
        descontoEspecial = 15;
    }else if(quantpedido >= 10 && quantpedido < 15){
        descontoEspecial = 15;
    }else if(quantpedido >= 15){
        descontoEspecial = 20;
    }else{
        descontoEspecial = 0;
    }

    this.desconto = desconto + descontoEspecial;
    }


    // Polimorfismo em ação: calcula preço com base nos preços dos itens (getPrice de cada Item)
    @Override
    public double getPreco() {
        double sum = 0.0;
        for (Item it : items) {
            sum += it.getPreco(); // chama a implementação correta em runtime
        }
        double calcDesconto = sum * ((desconto) / 100.0);
        return sum - calcDesconto;
    }

    @Override
    public String getDescricao() {
        StringBuilder sb = new StringBuilder(super.getNome() + " (Combo: ");
        for (Item it : items) {
            sb.append(it.getNome()).append(", ");
        }
        if (!items.isEmpty()) sb.setLength(sb.length() - 2);
        sb.append(") - ").append(desconto).append("% off");
        return sb.toString();
    }
}