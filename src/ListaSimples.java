public class ListaSimples {
    private No inicio;
    private int tamanho;
    
    public ListaSimples() {
        this.inicio = null;
        this.tamanho = 0;
    }
    
    
    public void insertNoInicio(int valor) {
        No novoNo = new No(valor);
        novoNo.proximo = inicio;
        inicio = novoNo;
        tamanho++;
        System.out.println("Valor " + valor + " inserido no início.");
    }
    
    
    public void insertNoFinal(int valor) {
        No novoNo = new No(valor);
        
        if (inicio == null) {
            inicio = novoNo;
        } else {
            No atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }
        tamanho++;
        System.out.println("Valor " + valor + " inserido no final.");
    }
    
    
    public void insertNaPosicao(int pos, int valor) {
        if (pos < 0 || pos > tamanho) {
            System.out.println("Posição inválida! Posição deve estar entre 0 e " + tamanho);
            return;
        }
        
        if (pos == 0) {
            insertNoInicio(valor);
            return;
        }
        
        if (pos == tamanho) {
            insertNoFinal(valor);
            return;
        }
        
        No novoNo = new No(valor);
        No atual = inicio;
        
        
        for (int i = 0; i < pos - 1; i++) {
            atual = atual.proximo;
        }
        
        novoNo.proximo = atual.proximo;
        atual.proximo = novoNo;
        tamanho++;
        System.out.println("Valor " + valor + " inserido na posição " + pos + ".");
    }
    
    
    public void removeNoInicio() {
        if (inicio == null) {
            System.out.println("Lista vazia! Não há elementos para remover.");
            return;
        }
        
        int valorRemovido = inicio.valor;
        inicio = inicio.proximo;
        tamanho--;
        System.out.println("Valor " + valorRemovido + " removido do início.");
    }
    
    
    public void removeNoFinal() {
        if (inicio == null) {
            System.out.println("Lista vazia! Não há elementos para remover.");
            return;
        }
        
        if (inicio.proximo == null) {
            int valorRemovido = inicio.valor;
            inicio = null;
            tamanho--;
            System.out.println("Valor " + valorRemovido + " removido do final.");
            return;
        }
        
        No atual = inicio;
        while (atual.proximo.proximo != null) {
            atual = atual.proximo;
        }
        
        int valorRemovido = atual.proximo.valor;
        atual.proximo = null;
        tamanho--;
        System.out.println("Valor " + valorRemovido + " removido do final.");
    }
    
    
    public void removeNaPosicao(int pos) {
        if (inicio == null) {
            System.out.println("Lista vazia! Não há elementos para remover.");
            return;
        }
        
        if (pos < 0 || pos >= tamanho) {
            System.out.println("Posição inválida! Posição deve estar entre 0 e " + (tamanho - 1));
            return;
        }
        
        if (pos == 0) {
            removeNoInicio();
            return;
        }
        
        No atual = inicio;
        
        
        for (int i = 0; i < pos - 1; i++) {
            atual = atual.proximo;
        }
        
        int valorRemovido = atual.proximo.valor;
        atual.proximo = atual.proximo.proximo;
        tamanho--;
        System.out.println("Valor " + valorRemovido + " removido da posição " + pos + ".");
    }
    
   
    public int tamanhoLista() {
        return tamanho;
    }
    
    
    public void exibir() {
        if (inicio == null) {
            System.out.println("Lista vazia!");
            return;
        }
        
        No atual = inicio;
        System.out.print("Lista: ");
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("null");
        System.out.println("Tamanho da lista: " + tamanho);
    }
}
