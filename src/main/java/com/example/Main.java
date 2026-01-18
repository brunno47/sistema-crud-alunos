package com.example;

import com.example.controller.AlunoController;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando Sistema de Gerenciamento de Alunos...");
        
        AlunoController controller = new AlunoController();
        controller.iniciar();
    }
}
