package Grafipel_do_pacu;



public class livro implements Publicacao {
    private String titulo;
    private String autor;
    private int totPaginas;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leitor;


    //


    public String Detalhes() {
        return "livro{" +
                "Título: '" + titulo + '\'' +
                ", Autor: '" + autor + '\'' +
                ", Total de páginas: " + totPaginas +
                ", Página Atual: " + pagAtual +
                ", Aberto: " + aberto +
                ", Leitor: '" + leitor.getNome() + '\'' +
                '}';
    }


    //CONSTRUTOR


    public livro(String titulo, String autor, int totPaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totPaginas = totPaginas;
        this.pagAtual = 0;
        this.aberto = false;
        this.leitor = leitor;
    }


    //GETTERS E SETTERS


    public String getTitulo() {
        return titulo;
    }


    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public String getAutor() {
        return autor;
    }


    public void setAutor(String autor) {
        this.autor = autor;
    }


    public int getPagAtual() {
        return pagAtual;
    }


    public void setPagAtual(int pagAtual) {
        this.pagAtual = pagAtual;
    }


    public Pessoa getLeitor() {
        return leitor;
    }


    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }


    public boolean isAberto() {
        return aberto;
    }


    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }


    public int getTotPaginas() {
        return totPaginas;
    }


    public void setTotPaginas(int totPaginas) {
        this.totPaginas = totPaginas;
    }


    @Override
    public void abrir() {
        this.setAberto(true);
    }


    @Override
    public void fechar() {
        this.setAberto(false);
    }


    @Override
    public void folhear(int p) {
        if (p > this.getTotPaginas()) {
            System.out.println("Não tem essas páginas");
        } else if (this.isAberto() == false) {
            System.out.println("Abra o livro");
        } else {
            this.setPagAtual(p);
        }
    }


    @Override
    public void avancarPag() {
        this.setPagAtual(this.getPagAtual() + 1);
    }


    @Override
    public void voltarPag() {
        this.setPagAtual(this.getPagAtual() - 1);
    }
}
