// Classe principal
public class Main {
    public static void main(String[] args) {
        // Criando um objeto da classe filha Cachorro
        Cachorro meuCachorro = new Cachorro("Rex");

        // Usando o método herdado da classe pai (Animal)
        System.out.println("Nome do cachorro: " + meuCachorro.nome);
        meuCachorro.comer();

        // Usando o método específico da classe filha (Cachorro)
        meuCachorro.latir();

        Aves passaro = new Aves("pombinho");
        System.out.println("O nome da ave é: " + passaro.nome);
        passaro.voar();
        passaro.andar();
    }
}