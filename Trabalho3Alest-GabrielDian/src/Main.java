public class Main {
    public static void main(String[] args) {

        ArvoreBinaria ab = new ArvoreBinaria();

        try {
            long tempo = ab.execute("recursos/caso12.txt");

            System.out.println("Altura da árvore: " + ab.getAltura());
            System.out.println("Raiz da árvore: " + ab.getRaizValor());
            System.out.println("Tempo de execução em milissegundos: " + (tempo / 1_000_000.0) + " ms");


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
