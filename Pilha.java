public class Pilha {
    private int topo;
    private final char[] vetor;
    private final int capacidade;

    public Pilha(int vectorLength){
        this.topo = -1;
        this.vetor = new char[vectorLength];
        this.capacidade = vectorLength;
    }

    boolean cheia(){
        return topo == capacidade - 1;
    }

    boolean vazia(){
        return topo == -1;
    }

    public boolean adicionar(char novo_valor){
        if(cheia()) return false;
        this.vetor[++topo] = novo_valor;
        return true;
    }

    public boolean deletar(){
        if (vazia()) return false;
        this.topo--;
        return true;
    }

    public char imprimirTopo(){
        if(!vazia())
            return this.vetor[topo];
        return ' ';
    }

    public char[] imprimir(){
        char[] vetor_temp = new char[topo + 1];
        if(!vazia()){
            for(int i = 0; i <= topo; i++){
                vetor_temp[i] = this.vetor[i];
            }
        }
        return vetor_temp;
    }
}