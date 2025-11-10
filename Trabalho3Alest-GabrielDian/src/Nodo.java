public class Nodo {
    String valor;
    Nodo esquerda;
    Nodo direita;

    public Nodo (String valor) {
        this.valor = valor;
        this.esquerda = null;
        this.direita = null;
    }


    public String getValor() {
        return valor;
    }

    public void adicionar(String valor) {

    }
    public void setValor(String valor) {
        this.valor = valor;
    }

    public Nodo getEsquerda() {
        return esquerda;
    }

    public void setEsquerda(Nodo esquerda) {
        this.esquerda = esquerda;
    }

    public Nodo getDireita() {
        return direita;
    }

    public void setDireita(Nodo direita) {
        this.direita = direita;
    }
}
