//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Pessoa {
    String nome;
    String morada;
    int idade;

    public Pessoa(String novoNome, String novaMorada, int novaIdade) {
        this.nome = novoNome;
        this.morada = novaMorada;
        this.idade = novaIdade;
    }
}

class Servico {
    String titulo;
    String descricao;
    Double preco;
    Boolean estaAtivo;

    public Servico(String novoTitulo, String novaDescricao, Double novoPreco, Boolean novoEstaAtivo) {
        this.titulo = novoTitulo;
        this.descricao = novaDescricao;
        this.preco = novoPreco;
        this.estaAtivo = novoEstaAtivo;
    }
}


public class Main {
    public static void main(String[] args) {

        Servico servico = new Servico("Movel", "Bom estado", 49.99, true);
        System.out.println("nome do servico: " + servico.titulo);
        System.out.println("nome do servico: " + servico.descricao);
        System.out.println("nome do servico: " + servico.preco);
        System.out.println("nome do servico: " + servico.estaAtivo);




        Pessoa pessoa1 = new Pessoa("Pedro", "Monte susego", 22);
        System.out.println("/---------Pessoa 1---------------/");

        System.out.println("nome da pessoa1: " + pessoa1.nome);
        System.out.println("morada da pessoa1: " + pessoa1.morada);
        System.out.println("idade da pessoa1: " + pessoa1.idade);

        System.out.println("/---------Pessoa 1---------------/");

        System.out.println("Hello world");

        String nome = "Ismael";
        String morada = "Achada Mato";
        int idade = 22;

        System.out.println("Nome: " + nome);
        System.out.println("Morada: " + morada);
        System.out.println("Idade: " + idade);


    }
}