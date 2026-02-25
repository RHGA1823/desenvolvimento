package com.example.encapsulamento;

public class Main {
    public static void main(String[] args) {


        Cliente cliente1 = new Cliente();
        cliente1.setNome("Marta");
        cliente1.setIdade(22);

        Pet pet1 = new Pet();
        pet1.setNome("Rex");
        pet1.setIdade(5);

        Livro livro1 = new Livro();
        livro1.setTitulo("O Senhor dos Anéis");
        livro1.setAutor("J.R.R. Tolkien");

        Preco preco1 = new Preco();
        preco1.setValor(49.99);

        Funcionario funcionario1 = new Funcionario();
        funcionario1.setNome("João");
        funcionario1.setCargo("Gerente");
        funcionario1.setSalario(3500.00);

        System.out.println("Nome:" + funcionario1.getNome());
        System.out.println("Cargo:" + funcionario1.getCargo());
        System.out.println("Salário:" + funcionario1.getSalario());

        System.out.println();
        System.out.println("-----------------------------");
        System.out.println();

        System.out.println("Titulo:" + livro1.getTitulo());
        System.out.println("Autor:" + livro1.getAutor());
        System.out.println("Preço:" + preco1.getValor());

        System.out.println();
        System.out.println("-----------------------------");
        System.out.println();

        System.out.println("Nome:" + cliente1.getNome());
        System.out.println("Idade:" + cliente1.getIdade());


        System.out.println();
        System.out.println("-----------------------------");
        System.out.println();


        System.out.println("Nome:" + pet1.getNome());
        System.out.println("Idade:" + pet1.getIdade());
        System.out.println();

    }

}