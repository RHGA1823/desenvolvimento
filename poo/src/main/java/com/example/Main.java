package com.example;

import java.sql.ClientInfoStatus;

import com.example.encapsulamento.Cliente;
import com.example.encapsulamento.Funcionario;
import com.example.encapsulamento.Livro;
import com.example.encapsulamento.Pet;

public class Main {

   public static void main(String[] args) {
    
    Cliente cliente1 = new Cliente();

    cliente1.setNome("jose");
    cliente1.setIdade(12);  
}

public static void main(String[] args) {
    
    Funcionario funcionario new Funcionario();

    funcionario.setNome(mario);
    funcionario.setCargo(gerente);
    funcionario.setSalario(3200);
}

public static void main(String[] args) {
    
    Livro livro = new Livro();

    livro.setTitulo(null);
    livro.setAutor(null);
    livro.setPreco(0);
}

public static void main(String[] args) {
    
    Pet pet = new Pet();

    pet.setNome(null);
    pet.setIdade(0);
}