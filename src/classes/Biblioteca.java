package classes;

import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Livro> livros;

    public Biblioteca(){
        this.livros = new ArrayList<>();
    }

    public void adicionarLivro(String nome, String autor, int anoLancamento){
        livros.add(new Livro(nome, autor, anoLancamento));
    }

    public void listarLivros(){
        if (livros.isEmpty()){
            System.out.println("Não há nenhum livro cadastrado!");
            return;
        }
        System.out.println("---- Livros cadastrados ----");
        for (int i = 0; i < livros.size(); i ++){
            System.out.println(i + " " + livros.get(i));
        }
        System.out.println("-----------------");
    }

    public void buscaTitulo(String busca){
        boolean encontrado = false;
        for (int i = 0; i < livros.size(); i++){
            if (livros.get(i).getNome().toLowerCase().contains(busca.toLowerCase())){
                System.out.println(livros.get(i));
                encontrado = true;
            }
        }

        if (!encontrado){
            System.out.println("Livro não encontrado!");
        }
    }
}
