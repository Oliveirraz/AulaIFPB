package com.IFPBMonteiro.Informatica.services;


import com.IFPBMonteiro.Informatica.model.Aluno;
import com.IFPBMonteiro.Informatica.repository.AlunoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/* @Service: indica que a classe é responsável por implementar
as regras de negócio e a lógica da aplicação. */
@Service
public class AlunoService {

    // Repository responsável pelo acesso aos dados dos alunos no banco de dados.
    private final AlunoRepository alunoRepository;

    /*Injeção de dependência via construtor:
   o Spring fornece automaticamente uma instância do AlunoRepository
para que o Service possa utilizar seus métodos.*/
    public AlunoService(AlunoRepository alunoRepository){
        this.alunoRepository = alunoRepository;
    }

    // Método responsável por buscar todos os alunos cadastrados.
    public List<Aluno> listarAlunos(){

        /*Utiliza o método findAll() do Repository para buscar
    todos os registros no banco de dados e retorna a lista.*/
        return alunoRepository.findAll();
    }


    // Método responsável por buscar um aluno específico pelo seu ID.
    public Aluno buscarAlunoPorId(Long id){

        /* Utiliza o findById() do Repository para buscar o aluno pelo ID.
    Se o aluno não for encontrado, lança uma exceção HTTP 404 (Not Found). */
        return alunoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado"));
    }

    // Método responsável por cadastrar um novo aluno no banco de dados.
    public Aluno cadastrarAluno(Aluno aluno){
        /* Define o ID como null para garantir que o registro seja tratado
    como um novo cadastro, e não como uma atualização. */
        aluno.setId(null);

        /*Utiliza o método save() do Repository para salvar o aluno
    no banco de dados e retorna o objeto cadastrado.*/
        return alunoRepository.save(aluno);
    }

    // Método responsável por atualizar os dados de um aluno existente.
    public Aluno atualizarAluno(Long id, Aluno aluno){
        /* Verifica se o aluno com o ID informado existe no banco de dados.
    Caso não exista, lança uma exceção 404 (Not Found). */
        buscarAlunoPorId(id);

        /* Define o ID no objeto recebido para identificar
    qual registro será atualizado.*/
        aluno.setId(id);

        /* Utiliza o método save() do Repository para salvar
    as alterações no banco de dados e retorna o aluno atualizado. */
        return alunoRepository.save(aluno);
    }

    public String situacaoDoAluno(Long id){

        // Busca o aluno pelo ID e armazena seus dados em um objeto.
        Aluno aluno = buscarAlunoPorId(id);

        // Verifica se o aluno foi reprovado por faltas.
        boolean reprovadoPorFalta = aluno.getFaltas() >= 25;

        // Verifica se o aluno foi reprovado por nota.
        boolean reprovadoPorNota = aluno.getNota() < 7.0;

        // Verifica se foi reprovado pelos dois critérios.
        if (reprovadoPorFalta && reprovadoPorNota){
            System.out.println("Reprovado por faltas e por nota");
        }

        // Verifica se foi reprovado por faltas
        if (reprovadoPorFalta){
            System.out.println("Reprovado por faltas");
        }

        // Verifica se foi reprovado por nota
        if (reprovadoPorNota){
            System.out.println("Reprovado por nota");
        }

        // Se não atender a nenhum critério de reprovação.
        return "Aprovado!";

    }

    // Método responsável por excluir um aluno do banco de dados pelo seu ID.
    public void deletarAluno(Long id){
        /*Utiliza o método deleteById() do Repository para excluir
    o registro correspondente ao ID informado. */
        alunoRepository.deleteById(id);
    }


}
