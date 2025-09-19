public class Item {
    private String nome;
    private String peso;
    private String descricao;
    

    public Item(String nome,String peso,String descricao){
        this.nome = nome;
        this.peso = peso;
        this.descricao = descricao; 
    }

    public String  getNome(){
        return nome;
    }

    public String getDescricao(){
        return descricao;
    }

}
