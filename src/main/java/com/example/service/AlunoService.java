package com.example.service;

import com.example.dao.AlunoDAO;
import com.example.model.Aluno;

import java.sql.SQLException;
import java.util.List;

public class AlunoService {
    private AlunoDAO alunoDAO;
    
    public AlunoService() {
        this.alunoDAO = new AlunoDAO();
    }
    
    public void cadastrarAluno(Aluno aluno) throws SQLException {
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        
        if (aluno.getEmail() == null || aluno.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio");
        }
        
        if (aluno.getIdade() <= 0 || aluno.getIdade() > 120) {
            throw new IllegalArgumentException("Idade deve estar entre 1 e 120");
        }
        
        if (alunoDAO.existeEmail(aluno.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }
        
        alunoDAO.inserir(aluno);
    }
    
    public List<Aluno> listarTodosAlunos() throws SQLException {
        return alunoDAO.listarTodos();
    }
    
    public Aluno buscarAlunoPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID deve ser positivo");
        }
        
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }
        
        return aluno;
    }
    
    public void atualizarAluno(Aluno aluno) throws SQLException {
        if (aluno.getId() <= 0) {
            throw new IllegalArgumentException("ID deve ser positivo");
        }
        
        if (aluno.getNome() == null || aluno.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        
        if (aluno.getEmail() == null || aluno.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio");
        }
        
        if (aluno.getIdade() <= 0 || aluno.getIdade() > 120) {
            throw new IllegalArgumentException("Idade deve estar entre 1 e 120");
        }
        
        Aluno alunoExistente = alunoDAO.buscarPorId(aluno.getId());
        if (alunoExistente == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }
        
        if (!alunoExistente.getEmail().equals(aluno.getEmail()) && 
            alunoDAO.existeEmail(aluno.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado para outro aluno");
        }
        
        alunoDAO.atualizar(aluno);
    }
    
    public void excluirAluno(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID deve ser positivo");
        }
        
        Aluno aluno = alunoDAO.buscarPorId(id);
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não encontrado");
        }
        
        alunoDAO.deletar(id);
    }
}
