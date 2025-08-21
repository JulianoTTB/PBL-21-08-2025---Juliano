public class Expressao {
    private char[] expressao;
    private Pilha pilha;
    private int tamanho;

    public Expressao(char[] expressao, int tamanho){
        this.expressao = expressao;
        this.tamanho = tamanho;
        this.pilha = new Pilha(tamanho);
    }

    public boolean caracter(char caractere){
        boolean resultado = switch (caractere){
            case '(' -> true;
            case '[' -> true;
            case '{' -> true;
            case ')' -> true;
            case ']' -> true;
            case '}' -> true;
            default -> false;
        };

        return resultado;
    }

    public int verificar(){
        for(char caractere : this.expressao){
           if(!caracter(caractere)) continue;

           boolean caracterAbertura = switch (caractere){
               case '(' -> true;
               case '[' -> true;
               case '{' -> true;
               default -> false;
           };


           if (caracterAbertura){
               pilha.adicionar(caractere);
           }else{
                char ultimo = pilha.imprimirTopo();

                if((caractere == ')' && ultimo == '(')
                        || (caractere == ']' && ultimo == '[')
                        || (caractere == '}' && ultimo == '{')){
                    pilha.deletar();
                }else return 0;
           }

        }

        if(!pilha.vazia()) return 0;

        return 1;
    }
}
