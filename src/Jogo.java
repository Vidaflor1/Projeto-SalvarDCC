/**
 * Essa é a classe principal da aplicacao "World of Zull".
 * "World of Zuul" é um jogo de aventura muito simples, baseado em texto.
 * 
 * Usuários podem caminhar em um cenário. E é tudo! Ele realmente precisa ser 
 * estendido para fazer algo interessante!
 * 
 * Para jogar esse jogo, crie uma instancia dessa classe e chame o método "jogar".
 * 
 * Essa classe principal cria e inicializa todas as outras: ela cria os ambientes, 
 * cria o analisador e começa o jogo. Ela também avalia e  executa os comandos que 
 * o analisador retorna.
 * 
 * @author  Michael Kölling and David J. Barnes (traduzido e adaptado por Julio César Alves)
 */

public class Jogo {
    // analisador de comandos do jogo
    private Analisador analisador;
    // ambiente onde se encontra o jogador
    private Ambiente ambienteAtual;
    // declaraçao do jogador
    private Aluno aluno;
        
    /**
     * Cria o jogo e incializa seu mapa interno.
     */
    public Jogo()  {
        criarAmbientes();
        analisador = new Analisador();
    }

    /**
     * Cria todos os ambientes e liga as saidas deles
     */
    private void criarAmbientes() {
        Ambiente reitoria, pavilhao, cantina, departamento, laboratorio,porao;
        Item livro, espada;
      
        //cria jogador
        aluno = new Aluno("Fernando");
        // cria os Item
        livro = new Item("Livro", "100 gramas", "contem dicas de com salvar o Dcc.");
        espada = new Item("escalibur", "500 gramas", "espada que foi do rei Arthur");
        // cria os ambientes
        reitoria = new Ambiente("Você esta em um espaço aberto, gramado, em frente à reitoria");
        pavilhao = new Ambiente("Você esta no pavilhao de aulas");
        cantina = new Ambiente("Você esta na cantina da universidade");
        departamento = new Ambiente("Você esta no departamento de computacao", livro);
        laboratorio = new Ambiente("Você esta no laboratorio de aulas de programacao");
        porao = new Ambiente("você esta no porão do DCC",espada);
        // inicializa as saidas dos ambientes
        //reitoria.ajustarSaidas(null, pavilhao, departamento, cantina);
        reitoria.ajustarSaidas("norte", null);
        reitoria.ajustarSaidas("leste", pavilhao);
        reitoria.ajustarSaidas("sul", departamento);
        reitoria.ajustarSaidas("oeste", cantina);
        //pavilhao.ajustarSaidas(null, null, null, reitoria);
        pavilhao.ajustarSaidas("oeste", reitoria);
        //cantina.ajustarSaidas(null, reitoria, null, null);
        cantina.ajustarSaidas("leste", reitoria);
        //departamento.ajustarSaidas(reitoria, laboratorio, null, null);
        departamento.ajustarSaidas("norte", reitoria);
        departamento.ajustarSaidas("leste", laboratorio);
        departamento.ajustarSaidas("oeste",porao);
        //laboratorio.ajustarSaidas(null, null, null, departamento);
        laboratorio.ajustarSaidas("oeste", departamento);
        porao.ajustarSaidas("sul", departamento);
 
     /*  // inicializa as saidas dos ambientes
        reitoria.ajustarSaidas(null, pavilhao, departamento, cantina);
        pavilhao.ajustarSaidas(null, null, null, reitoria);
        cantina.ajustarSaidas(null, reitoria, null, null);
        departamento.ajustarSaidas(reitoria, laboratorio, null, null);
        laboratorio.ajustarSaidas(null, null, null, departamento); */ 
        
        ambienteAtual = reitoria;  // o jogo comeca em frente à reitoria
    }

    /**
     *  Rotina principal do jogo. Fica em loop ate terminar o jogo.
     */
    public void jogar()  {
        imprimirBoasVindas();

        // Entra no loop de comando principal. Aqui nós repetidamente lemos comandos e 
        // os executamos até o jogo terminar.
                
        boolean terminado = false;
        while (! terminado) {
            Comando comando = analisador.pegarComando();
            terminado = processarComando(comando);
        }
        System.out.println("Obrigado por jogar. Até mais!");
    }

    /**
     * Imprime a mensagem de abertura para o jogador.
     */
    private void imprimirBoasVindas() {
        System.out.println();
        System.out.println("Bem-vindo ao Salvar DCC!");
        System.out.println("Salvar DCC eh um novo jogo de aventura.");
        System.out.println("Digite 'ajuda' se voce precisar de ajuda.");
        System.out.println();
        
        localizacaoAtual();
    }

    private void localizacaoAtual() {
            System.out.println(ambienteAtual.getDescricao());
    }

    /**
     * Dado um comando, processa-o (ou seja, executa-o)
     * @param comando O Comando a ser processado.
     * @return true se o comando finaliza o jogo.
     */
    private boolean processarComando(Comando comando)  {
        boolean querSair = false;

        if(comando.ehDesconhecido()) {
            System.out.println("Eu nao entendi o que voce disse...");
            return false;
        }

        String palavraDeComando = comando.getPalavraDeComando();
        if (palavraDeComando.equals("ajuda")) {
            imprimirAjuda();
        }
        else if (palavraDeComando.equals("ir")) {
            irParaAmbiente(comando);
        }
        else if (palavraDeComando.equals("sair")) {
            querSair = sair(comando);
        }else if (palavraDeComando.equals("observar")) {
            observar(comando);
        }else if (palavraDeComando.equals("pegar")) {
           pegarItem(comando);
        } 
        return querSair;
    }

    /**
     * Exibe informações de ajuda.
     * Aqui nós imprimimos algo bobo e enigmático e a lista de  palavras de comando
     */
    private void imprimirAjuda()  {
        System.out.println("Voce esta perdido. Voce esta sozinho. Voce caminha");
        System.out.println("pela universidade.");
        System.out.println();
        System.out.println("Suas palavras de comando sao:");
        System.out.println(analisador.getComandosValidos());
    }

    /** 
     * Tenta ir em uma direcao. Se existe uma saída para lá entra no novo ambiente, 
     * caso contrário imprime mensagem de erro.
     */
    private void irParaAmbiente(Comando comando)  {
        // se não há segunda palavra, não sabemos pra onde ir...
        if(!comando.temSegundaPalavra()) {            
            System.out.println("Ir pra onde?");
            return;
        }

        String direcao = comando.getSegundaPalavra();

        // Tenta sair do ambiente atual
        Ambiente proximoAmbiente = ambienteAtual.getAmbiente(direcao);

        if (proximoAmbiente == null) {
            System.out.println("Nao ha passagem!");
        }
        else {
            ambienteAtual = proximoAmbiente;
            
            localizacaoAtual();
        }
    }

    /** 
     * "Sair" foi digitado. Verifica o resto do comando pra ver se nós queremos 
     * realmente sair do jogo.
     * @return true, se este comando sai do jogo, false, caso contrário.
     */
    private boolean sair(Comando comando)  {
        if(comando.temSegundaPalavra()) {
            System.out.println("Sair o que?");
            return false;
        }
        else {
            return true;  // sinaliza que nós realmente queremos sair
        }
    }
    private void observar(Comando comando){
        //localizacaoAtual();
        System.out.println(ambienteAtual.getDescricaoLonga());
        aluno.imprimirItens();
    }
    private void pegarItem(Comando comando){
        if(!comando.temSegundaPalavra()) {           
            System.out.println("Pegar o que ?");
            return;
        }else if (ambienteAtual.temItem()) {  
            System.out.println("Existe o item : " + ambienteAtual.getItem().getNome());
            if(ambienteAtual.getItem().getNome().equals(comando.getSegundaPalavra())){
                System.out.println("Você pegou o "+ambienteAtual.getItem().getNome()+ " e "+ ambienteAtual.getDescricao());
                aluno.adicionarItens(ambienteAtual.pegarItem());
            }
        }    
        
          
    }
}
