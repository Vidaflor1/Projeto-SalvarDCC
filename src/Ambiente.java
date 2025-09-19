import java.util.HashMap;

/**
 * Classe Ambiente - um ambiente em um jogo adventure.
 *
 * Esta classe é parte da aplicação "World of Zuul".
 * "World of Zuul" é um jogo de aventura muito simples, baseado em texto.  
 *
 * Um "Ambiente" representa uma localização no cenário do jogo. Ele é conectado aos 
 * outros ambientes através de saídas. As saídas são nomeadas como norte, sul, leste 
 * e oeste. Para cada direção, o ambiente guarda uma referência para o ambiente vizinho, 
 * ou null se não há saída naquela direção.
 * 
 * @author  Michael Kölling and David J. Barnes (traduzido e adaptado por Julio César Alves)
 */
public class Ambiente  {
    // descrição do ambiente
    private String descricao;
    private HashMap <String,Ambiente>saidas;
    // ambientes visinhos de acordo com a direção
    private Item item;

    /**
     * Cria um ambiente com a "descricao" passada. Inicialmente, ele não tem saidas. 
     * "descricao" eh algo como "uma cozinha" ou "um jardim aberto".
     * @param descricao A descrição do ambiente.
     */
    public Ambiente(String descricao)  {
        this.descricao = descricao;
        saidas = new HashMap<String,Ambiente>();
    }
    public Ambiente(String descricao,Item item){
        this(descricao);
        this.item = item;
    }

    /*Para buscar um elemento em um HashMap basta fornecer a chave que ele retorna o valor. */
    public Ambiente getAmbiente(String direcao){
        return saidas.get(direcao); 
    }

    /**
     * Define as saídas do ambiente. Cada direção ou leva a um outro ambiente ou é null 
     * (indicando que não tem nenhuma saída para lá).
     * @param norte A saída norte.
     * @param leste A saída leste.
     * @param sul A saída sul.
     * @param oeste A saída oeste.
     */
    /*Agora o usuário da classe é que define a direção que ele 
    quiser e passa o ambiente que vai naquela direção. */
 public void ajustarSaidas(String direcao , Ambiente ambiente){
        saidas.put(direcao,ambiente);
    } 
 /*   public void ajustarSaidas(Ambiente norte, Ambiente leste, Ambiente sul, Ambiente oeste)  {
        if(norte != null)
            saidaNorte = norte;
        if(leste != null)
            saidaLeste = leste;
        if(sul != null)
            saidaSul = sul;
        if(oeste != null)
            saidaOeste = oeste;
    }*/

    /**
     * @return A descrição do ambiente.
     */
    public String getDescricao() {
        return descricao;
    }

    public Item getItem(){
        return item;
    }
    /**
     * @return A descrição do ambiente completo.
     */ 
    public String getDescricaoLonga(){
        String texto = ""+ getDescricao();
        texto +="\nSaida: " + getSaidas() +"\n" ;
        if (temItem() != false) {
            texto += "que contem o(s) item(ns) : " +item.getNome() +" com a seguintes descrições :\n " + item.getDescricao() ;
        }else{
            texto += "Não há nada aqui!";
        }
        return texto;
    }
    /*Por facilidade, esse método gera uma string com todas as
    direções de saída existentes.
    Esse método pode ser usado na exibição das direções possíveis
    do ambiente atual, por exemplo.

    O método keySet retorna uma coleção com as chaves do HashMap.
    */
    public String getSaidas() {
        String textoSaidas = "";
        for (String direcao : saidas.keySet()) {
        textoSaidas = textoSaidas + direcao + " ";
        }
        return textoSaidas;
    }
    //verifica a existencia do item 
    public boolean temItem(){
        if (item != null) {
            return  true;
        }
        return false;
    }

    //retorna o item existente no ambiente atual
    public Item pegarItem(){
        Item aux = null;
        if (temItem()== true) {
          aux = item;
          item =null;
            return aux;
        }
        return null;
    }

}
