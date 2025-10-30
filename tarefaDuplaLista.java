import java.util.Scanner;
import java.util.Random;

class No {
    int valor;
    No anterior;
    No proximo;
    public No(int valor) {
        this.valor = valor;
        this.anterior = null;
        this.proximo = null;
    }
}

class ListaDuplamenteEncadeada {
    No inicio;
    No fim;

    public ListaDuplamenteEncadeada() {
        this.inicio = null;
        this.fim = null;
    }

    public void inserirInicio(int valor) {
        No novoNo = new No(valor);
        if (this.inicio == null) {
            this.inicio = novoNo;
            this.fim = novoNo;
        } else {
            novoNo.proximo = this.inicio;
            this.inicio.anterior = novoNo;
            this.inicio = novoNo;
        }
    }

    public void inserirOrdenadoPositivo(int valor) {
        No novoNo = new No(valor);
        if (inicio == null) {
            inicio = novoNo;
            fim = novoNo;
            return;
        }
        No atual = inicio;
        while (atual != null && atual.valor < 0) {
            atual = atual.proximo;
        }
        if (atual == null) {
            fim.proximo = novoNo;
            novoNo.anterior = fim;
            fim = novoNo;
            return;
        }
        while (atual != null && atual.valor < valor) {
            atual = atual.proximo;
        }
        if (atual == null) {
            fim.proximo = novoNo;
            novoNo.anterior = fim;
            fim = novoNo;
        } else {
            No anterior = atual.anterior;
            novoNo.proximo = atual;
            novoNo.anterior = anterior;
            atual.anterior = novoNo;
            if (anterior != null) {
                anterior.proximo = novoNo;
            } else {
                inicio = novoNo;
            }
        }
    }

    public void exibir() {
        System.out.print("Lista: [ ");
        No atual = this.inicio;
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) {
                System.out.print(", ");
            }
            atual = atual.proximo;
        }
        System.out.println(" ]");
    }
    
    public void exibirPrimos() {
        System.out.print("Primos: [ ");
        No atual = this.inicio;
        String separador = "";
        while (atual != null) {
            if (ehPrimo(atual.valor)) {
                System.out.print(separador + atual.valor);
                separador = ", ";
            }
            atual = atual.proximo;
        }
        System.out.println(" ]");
    }
    
    private boolean ehPrimo(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i < n; i = i + 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

public class tarefaDuplaLista {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    private static int[] vetorNumeros;
    private static ListaDuplamenteEncadeada listaOrdenada;

    public static void main(String[] args) {
        boolean executando = true;
        while (executando) {
            System.out.println("\n1. Gerar Numeros | 2. Inserir na Lista | 3. Exibir Primos | 4. Imprimir Vetor | 5. Imprimir Lista | 0. Sair");
            System.out.print("Opcao: ");
            String opcao = scanner.nextLine();
            
            switch (opcao) {
                case "1": gerarNumeros(); break;
                case "2": inserirNaLista(); break;
                case "3": exibirPrimos(); break;
                case "4": imprimirVetor(); break;
                case "5": imprimirLista(); break;
                case "0": executando = false; System.out.println("Saindo..."); break;
                default: System.out.println("Invalido."); break;
            }
        }
        scanner.close();
    }
    
    public static void gerarNumeros() {
        vetorNumeros = new int[1000];
        System.out.println("Gerando 1000 numeros...");
        for (int i = 0; i < 1000; i++) {
            vetorNumeros[i] = random.nextInt(19999) - 9999;
        }
        System.out.println("Vetor gerado.");
        imprimirVetor();
    }
    
    public static void inserirNaLista() {
        if (vetorNumeros == null) {
            System.out.println("Erro: Gere os numeros (Opcao 1) primeiro.");
            return;
        }
        listaOrdenada = new ListaDuplamenteEncadeada();
        System.out.println("Inserindo na lista...");
        for (int i = 0; i < vetorNumeros.length; i++) {
            int numero = vetorNumeros[i];
            if (numero < 0) {
                listaOrdenada.inserirInicio(numero);
            } else {
                listaOrdenada.inserirOrdenadoPositivo(numero);
            }
        }
        System.out.println("Lista criada.");
        imprimirLista();
    }
    
    public static void exibirPrimos() {
        if (listaOrdenada == null) {
            System.out.println("Erro: Crie a lista (Opcao 2) primeiro.");
            return;
        }
        listaOrdenada.exibirPrimos();
        System.out.println("Lista completa:");
        imprimirLista();
    }
    
    public static void imprimirVetor() {
        if (vetorNumeros == null) {
            System.out.println("Vetor vazio. (Use Opcao 1)");
            return;
        }
        System.out.print("Vetor: [ ");
        for (int i = 0; i < vetorNumeros.length; i++) {
            System.out.print(vetorNumeros[i]);
            if (i < vetorNumeros.length - 1) System.out.print(", ");
        }
        System.out.println(" ]");
    }
    
    public static void imprimirLista() {
        if (listaOrdenada == null) {
            System.out.println("Lista vazia. (Use Opcao 2)");
            return;
        }
        listaOrdenada.exibir();
    }
}