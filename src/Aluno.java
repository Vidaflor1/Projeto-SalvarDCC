import java.util.ArrayList;

public class Aluno {
    private String nome;
    private ArrayList<Item> mochila;

    public Aluno(String nome){
        this.nome= nome;
        mochila = new ArrayList<>();
    }

    public String getNome(){
        return nome;
    }

    public void adicionarItens(Item i){
        mochila.add(i);
    }

    public void removerItens(String nome){
        for (Item i : mochila) {
            if (this.nome.equals(nome)) {
                mochila.remove(i);
            } 
        }  
    }

    public void imprimirItens(){
        System.out.println("sua mochila contem os seguintes itens : ");
        for (Item item : mochila) {
            System.out.println(item.getNome());
        }
    }


}
