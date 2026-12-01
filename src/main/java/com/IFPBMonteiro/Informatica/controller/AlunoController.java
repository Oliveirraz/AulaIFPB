package com.IFPBMonteiro.Informatica.controller;

import com.IFPBMonteiro.Informatica.model.Aluno;
import com.IFPBMonteiro.Informatica.services.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/* @RestController: indica que a classe é um Controller REST,
responsável por receber requisições e retornar dados, geralmente em JSON. */
@RestController

/* @RequestMapping("/alunos"): define o caminho base (URL)
para todos os endpoints dessa classe.*/
@RequestMapping("/alunos")
/* Responsável por receber as requisições do FrontEnd
e direcioná-las para os serviços da API. */

public class AlunoController {

    /* Recebe o AlunoService e armazena sua referência
para que o Controller possa utilizar seus métodos. */
    private final AlunoService alunoService;

    /*Injeção de dependência via construtor:
o Spring fornece automaticamente uma instância do AlunoService. */
    public AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;
    }

    /* @GetMapping: define um endpoint para receber requisições HTTP GET,
utilizado para buscar/listar dados. */
    @GetMapping
    public List<Aluno> listarAlunos(){
        /* Chama o Service para buscar a lista de alunos
     e retorna os dados para quem fez a requisição. */
       return alunoService.listarAlunos();
    }

    /* @GetMapping("/{id}"): define um endpoint para buscar um aluno
específico, utilizando seu ID na URL.*/
    @GetMapping("/{id}")
    public Aluno buscarAlunoPorId(@PathVariable Long id){
        /* @PathVariable: captura o ID informado na URL
    e o recebe como parâmetro do método.*/

        return alunoService.buscarAlunoPorId(id);
        /* Solicita ao Service que busque o aluno pelo ID
    e retorna o aluno encontrado.*/
    }

    /* @GetMapping("/{id}/situacao"): define um endpoint para consultar
a situação de um aluno específico, utilizando seu ID na URL.*/
    @GetMapping("/{id}/situacao")
    public String situacaoDoAluno(@PathVariable Long id){
        // @PathVariable: captura o ID informado na URL.

        /*Solicita ao Service que verifique a situação do aluno
    e retorna o resultado dessa consulta.*/
        return alunoService.situacaoDoAluno(id);
    }

    /*  @PostMapping: define um endpoint para receber requisições HTTP POST,
utilizado para cadastrar um novo aluno.*/
    @PostMapping
    /* @ResponseStatus(HttpStatus.CREATED): define que, após o cadastro,
a API retornará o status HTTP 201 (Created).*/
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno criarAluno(@RequestBody Aluno aluno){
        /* @RequestBody: recebe os dados enviados no corpo da requisição
    e os converte em um objeto Aluno. */

        return alunoService.cadastrarAluno(aluno);
        /* Solicita ao Service que realize o cadastro do aluno
    e retorna o aluno cadastrado. */
    }

    /* @PutMapping("/{id}"): define um endpoint para atualizar os dados
de um aluno existente, utilizando seu ID na URL. */
    @PutMapping("/{id}")
    public Aluno atualizarDadosAluno(@PathVariable Long id, @RequestBody Aluno aluno){
        // @PathVariable: recebe o ID do aluno que será atualizado.
        /* @RequestBody: recebe os novos dados do aluno enviados
    no corpo da requisição e os converte em um objeto Java. */

        return alunoService.atualizarAluno(id, aluno);
        /* Solicita ao Service que atualize os dados do aluno
    e retorna o objeto atualizado.*/
    }


    /* @DeleteMapping("/{id}"): define um endpoint para excluir um aluno
    específico, utilizando seu ID na URL.*/
    @DeleteMapping("/{id}")
    /* @ResponseStatus(HttpStatus.NO_CONTENT): define que a API retornará
o status HTTP 204, indicando que a exclusão foi realizada com sucesso. */
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAluno(@PathVariable Long id){
        // @PathVariable: recebe o ID do aluno que será excluído.

        /* Solicita ao Service que realize a exclusão do aluno
    correspondente ao ID informado.*/
        alunoService.deletarAluno(id);
    }
}
