import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ArvoreBinaria {
    private Nodo raiz;
    private int altura;
    private int preIndex;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    public long execute(String nomeArquivo) throws IOException {
        long inicio = System.nanoTime();

        BufferedReader br = new BufferedReader(new FileReader(nomeArquivo));
        String linhaPre = br.readLine();
        String linhaIn  = br.readLine();
        br.close();

        if (linhaPre == null || linhaIn == null) {
            throw new IllegalArgumentException("Arquivo incompleto: necessita duas linhas");
        }

        String[] pre = linhaPre.trim().split("\\s+");
        String[] in  = linhaIn.trim().split("\\s+");

        Map<String, Integer> mapaInOrdem = new HashMap<>();
        for (int i = 0; i < in.length; i++) {
            mapaInOrdem.put(in[i], i);
        }

        preIndex = 0;
        raiz = construirRec(pre, in, 0, in.length - 1, mapaInOrdem);
        altura = calcularAltura(raiz);

        long fim = System.nanoTime();

        return (fim - inicio);
    }

    private Nodo construirRec(String[] pre, String[] in, int inInicio, int inFim, Map<String, Integer> mapa) {
        if (inInicio > inFim) return null;

        String valorRaiz = pre[preIndex++];
        Nodo nodo = new Nodo(valorRaiz);

        int indice = mapa.get(valorRaiz);
        nodo.setEsquerda(construirRec(pre, in, inInicio, indice - 1, mapa));
        nodo.setDireita(construirRec(pre, in, indice + 1, inFim, mapa));

        return nodo;
    }

    private int calcularAltura(Nodo nodo) {
        if (nodo == null) return 0;
        int esq = calcularAltura(nodo.getEsquerda());
        int dir = calcularAltura(nodo.getDireita());
        return 1 + Math.max(esq, dir);
    }

    public int getAltura() {
        return altura;
    }

    public String getRaizValor() {
        return raiz != null ? raiz.getValor() : null;
    }
}