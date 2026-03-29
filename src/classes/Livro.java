package classes;

public class Livro {
    private String nome;
    private String autor;
    private int anoLancamento;

    public Livro(String nome, String autor, int anoLancamento){
        this.nome = nome;
        this.autor = autor;
        this.anoLancamento = anoLancamento;
    }

    public String getNome(){
        return nome;
    }

    public String getAutor(){
        return autor;
    }

    public int getAnoLancamento(){
        return anoLancamento;
    }

    public String toString(){
      return  "Título: " + nome + " | Autor: " + autor + " | Ano de Lançamento: " + anoLancamento;
    }
}
