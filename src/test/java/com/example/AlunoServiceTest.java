package com.example;

import com.example.model.Aluno;
import com.example.service.AlunoService;
import org.junit.Test;
import static org.junit.Assert.*;

public class AlunoServiceTest {
    
    @Test(expected = IllegalArgumentException.class)
    public void testNomeVazio() throws Exception {
        AlunoService service = new AlunoService();
        Aluno aluno = new Aluno("", "test@email.com", 20);
        service.cadastrarAluno(aluno);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testEmailVazio() throws Exception {
        AlunoService service = new AlunoService();
        Aluno aluno = new Aluno("Test", "", 20);
        service.cadastrarAluno(aluno);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testIdadeInvalida() throws Exception {
        AlunoService service = new AlunoService();
        Aluno aluno = new Aluno("Test", "test@email.com", 0);
        service.cadastrarAluno(aluno);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testIdadeMuitoAlta() throws Exception {
        AlunoService service = new AlunoService();
        Aluno aluno = new Aluno("Test", "test@email.com", 150);
        service.cadastrarAluno(aluno);
    }
}
