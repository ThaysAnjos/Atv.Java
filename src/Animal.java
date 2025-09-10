// Exercicio Casa POO
//Incluir codigo no github e enviar no grupo da disciplina

// 1. Implementar Raça
// 2. Implementar ação de Voar e Andar


// Classe pai
class Animal {
    // Atributo
    String nome;

    // Construtor
    public Animal(String nome) {
        this.nome = nome;
    }

    // Método
    public void comer() {
        System.out.println(nome + " está comendo.");
    }
}

// Classe filha, que herda de Animal
class Cachorro extends Animal {
    // Construtor da classe filha
    public Cachorro(String nome) {
        // Chama o construtor da classe pai
        // Isso é necessário para inicializar os atributos herdados
        super(nome);
    }

    // Método específico da classe Cachorro
    public void latir() {
        System.out.println(nome + " está latindo: Au au!");
    }
}

class Aves extends Animal {
    public Aves(String nome){
        super (nome);
    }

    public void voar(){
        System.out.println(nome + " está voando!");
    }

    public void andar(){
        System.out.println(nome + " está andando!");
    }
}