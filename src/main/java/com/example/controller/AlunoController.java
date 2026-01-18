package com.example.controller;

import com.example.model.Aluno;
import com.example.service.AlunoService;
import com.example.view.AlunoView;

import java.sql.SQLException;
import java.util.List;

public class AlunoController {
    private AlunoService alunoService;
    private AlunoView alunoView;
    
    public AlunoController() {
        this.alunoService = new AlunoService();
        this.alunoView = new AlunoView();
    }
    
    public void iniciar() {
        int opcao;
        do {
            alunoView.exibirMenu();
            opcao = alunoView.obterOpcaoMenu();
            alunoView.limparBuffer();
            
            try {
                switch (opcao) {
                    case 1:
                        cadastrarAluno();
                        break;
                    case 2:
                        listarTodosAlunos();
                        break;
                    case 3:
                        buscarAlunoPorId();
                        break;
                    case 4:
                        atualizarAluno();
                        break;
                    case 5:
                        excluirAluno();
                        break;
                    case 6:
                        alunoView.exibirMensagem("Saindo do sistema...");
                        break;
                    default:
                        alunoView.exibirErro("Opção inválida! Tente novamente.");
                }
            } catch (SQLException e) {
                alunoView.exibirErro("Erro no banco de dados: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                alunoView.exibirErro(e.getMessage());
            } catch (Exception e) {
                alunoView.exibirErro("Erro inesperado: " + e.getMessage());
            }
            
        } while (opcao != 6);
    }
    
    private void cadastrarAluno() throws SQLException {
        Aluno aluno = alunoView.obterDadosAluno();
        alunoService.cadastrarAluno(aluno);
        alunoView.exibirMensagem("Aluno cadastrado com sucesso!");
    }
    
    private void listarTodosAlunos() throws SQLException {
        List<Aluno> alunos = alunoService.listarTodosAlunos();
        alunoView.exibirAlunos(alunos);
    }
    
    private void buscarAlunoPorId() throws SQLException {
        int id = alunoView.obterIdAluno();
        Aluno aluno = alunoService.buscarAlunoPorId(id);
        alunoView.exibirAluno(aluno);
    }
    
    private void atualizarAluno() throws SQLException {
        Aluno aluno = alunoView.obterDadosAlunoAtualizacao();
        alunoService.atualizarAluno(aluno);
        alunoView.exibirMensagem("Aluno atualizado com sucesso!");
    }
    
    private void excluirAluno() throws SQLException {
        int id = alunoView.obterIdAluno();
        alunoService.excluirAluno(id);
        alunoView.exibirMensagem("Aluno excluído com sucesso!");
    }
}
