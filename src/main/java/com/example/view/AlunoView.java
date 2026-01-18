package com.example.view;

import com.example.model.Aluno;

import java.util.List;
import java.util.Scanner;

public class AlunoView {
    private Scanner scanner;
    
    public AlunoView() {
        this.scanner = new Scanner(System.in);
    }
    
    public void exibirMenu() {
        System.out.println("\n=== SISTEMA DE GERENCIAMENTO DE ALUNOS ===");
        System.out.println("1. Cadastrar aluno");
        System.out.println("2. Listar todos os alunos");
        System.out.println("3. Buscar aluno por ID");
        System.out.println("4. Atualizar aluno");
        System.out.println("5. Excluir aluno");
        System.out.println("6. Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    public Aluno obterDadosAluno() {
        System.out.println("\n--- Cadastro de Aluno ---");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        
        return new Aluno(nome, email, idade);
    }
    
    public int obterIdAluno() {
        System.out.print("Digite o ID do aluno: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        return id;
    }
    
    public Aluno obterDadosAlunoAtualizacao() {
        System.out.println("\n--- Atualização de Aluno ---");
        
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Novo Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Novo Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Nova Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();
        
        Aluno aluno = new Aluno(nome, email, idade);
        aluno.setId(id);
        return aluno;
    }
    
    public void exibirAlunos(List<Aluno> alunos) {
        System.out.println("\n--- Lista de Alunos ---");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
        } else {
            System.out.printf("%-5s %-30s %-30s %-10s %-20s%n", 
                "ID", "Nome", "Email", "Idade", "Data Cadastro");
            System.out.println("-".repeat(100));
            
            for (Aluno aluno : alunos) {
                System.out.printf("%-5d %-30s %-30s %-10d %-20s%n",
                    aluno.getId(),
                    aluno.getNome(),
                    aluno.getEmail(),
                    aluno.getIdade(),
                    aluno.getDataCadastro().toString().substring(0, 19)
                );
            }
        }
    }
    
    public void exibirAluno(Aluno aluno) {
        System.out.println("\n--- Dados do Aluno ---");
        System.out.println("ID: " + aluno.getId());
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Email: " + aluno.getEmail());
        System.out.println("Idade: " + aluno.getIdade());
        System.out.println("Data de Cadastro: " + aluno.getDataCadastro());
    }
    
    public void exibirMensagem(String mensagem) {
        System.out.println("\n" + mensagem);
    }
    
    public void exibirErro(String erro) {
        System.err.println("\nERRO: " + erro);
    }
    
    public int obterOpcaoMenu() {
        return scanner.nextInt();
    }
    
    public void limparBuffer() {
        scanner.nextLine();
    }
}
