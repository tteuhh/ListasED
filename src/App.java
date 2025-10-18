public class App {
    public static void main(String[] args) throws Exception {
         ListaSimples lista = new ListaSimples();
        
        System.out.println("Testando os Métodos");
        
        
        System.out.println("Inserção:");
        lista.insertNoInicio(10);
        lista.insertNoInicio(5);
        lista.insertNoFinal(20);
        lista.insertNoFinal(30);
        lista.insertNaPosicao(2, 15);
        lista.insertNaPosicao(0, 1);
        lista.insertNaPosicao(6, 40);
        lista.exibir();
        
        System.out.println("Remoção:");
        
        lista.removeNoInicio();
        lista.removeNoFinal();
        lista.removeNaPosicao(2);
        lista.exibir();
        
        System.out.println("Operações:");
        
        lista.insertNaPosicao(1, 25);
        lista.insertNoFinal(35);
        lista.exibir();
        
        System.out.println(" Tentativas de remoção nas posições:");
        lista.removeNaPosicao(10); 
        lista.removeNaPosicao(-1); 
        
        System.out.println("Estado Final:");
        lista.exibir();
        System.out.println("Tamanho final: " + lista.tamanhoLista());
        
        System.out.println("Removendo todos os elementos:");
        while (lista.tamanhoLista() > 0) {
            lista.removeNoInicio();
        }
        lista.exibir();
        
        System.out.println(" Teste Lista Vazia:");
        lista.removeNoFinal(); 
        lista.removeNaPosicao(0); 
    }
    }

