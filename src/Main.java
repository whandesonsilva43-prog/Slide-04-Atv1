public class Main {
    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Whandeson", 22);
        Pessoa pessoa2 = new Pessoa("Erix", 50);

        System.out.println("Pessoa 1: Nome = " + pessoa1.nome + ", Idade = " + pessoa1.idade);
        System.out.println("Pessoa 2: Nome = " + pessoa2.nome + ", Idade = " + pessoa2.idade);
    }
}
