import java.util.*;

class Documento {
    private int id;
    private String tipo;
    private int paginas;

    public Documento(int id, String tipo, int paginas) {
        this.id = id;
        this.tipo = tipo;
        this.paginas = paginas;
    }

    public int getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return "[ID: " + id + " | Tipo: " + tipo + " | Páginas: " + paginas + "]";
    }
}

class FilaImpressao {

    private Deque<Documento> deque = new LinkedList<>();
    private Random random = new Random();
    private Set<Integer> idsGerados = new HashSet<>();

    private String[] tipos = {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};

    private int gerarIdUnico() {
        int id;
        do {
            id = random.nextInt(1000) + 1;
        } while (idsGerados.contains(id));
        idsGerados.add(id);
        return id;
    }

    private String gerarTipo() {
        return tipos[random.nextInt(tipos.length)];
    }

    private int gerarPaginas() {
        return random.nextInt(100) + 1;
    }


    public void adicionar_documento_normal() {
        int id = gerarIdUnico();
        String tipo = gerarTipo();
        int paginas = gerarPaginas();
        Documento doc = new Documento(id, tipo, paginas);
        deque.addLast(doc);
        System.out.println("Documento NORMAL adicionado: " + doc);
    }

    public void adicionar_documento_urgente() {
        int id = gerarIdUnico();
        String tipo = gerarTipo();
        int paginas = gerarPaginas();
        Documento doc = new Documento(id, tipo, paginas);
        deque.addFirst(doc);
        System.out.println("Documento URGENTE adicionado: " + doc);
    }

    public Documento processar_proximo() {
        if (deque.isEmpty()) {
            System.out.println("Nenhum documento para processar.");
            return null;
        }
        Documento doc = deque.removeFirst();
        System.out.println("Processando (início): " + doc);
        return doc;
    }

    public Documento processar_ultimo() {
        if (deque.isEmpty()) {
            System.out.println("Nenhum documento para processar.");
            return null;
        }
        Documento doc = deque.removeLast();
        System.out.println("Processando (final): " + doc);
        return doc;
    }

    public void visualizar_fila() {
        if (deque.isEmpty()) {
            System.out.println("Fila vazia.");
            return;
        }
        System.out.println("\n===== FILA DE IMPRESSÃO =====");
        for (Documento doc : deque) {
            System.out.println(doc);
        }
        System.out.println("=============================\n");
    }

    public boolean fila_vazia() {
        return deque.isEmpty();
    }

    public int total_documentos() {
        return deque.size();
    }

    public int total_paginas() {
        int total = 0;
        for (Documento doc : deque) {
            total += doc.getPaginas();
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        FilaImpressao fila = new FilaImpressao();

        fila.adicionar_documento_normal();
        fila.adicionar_documento_normal();
        fila.adicionar_documento_urgente();
        fila.adicionar_documento_normal();

        fila.visualizar_fila();

        fila.processar_proximo();
        fila.processar_ultimo();

        fila.visualizar_fila();

        System.out.println("Total de documentos: " + fila.total_documentos());
        System.out.println("Total de páginas: " + fila.total_paginas());
        System.out.println("Fila vazia? " + fila.fila_vazia());
    }
}
