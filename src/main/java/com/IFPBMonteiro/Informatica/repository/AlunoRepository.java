package com.IFPBMonteiro.Informatica.repository;

import com.IFPBMonteiro.Informatica.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

/* Repository: responsável pela comunicação com o banco de dados,
permitindo realizar operações de cadastro, consulta, atualização e exclusão. */

/* JpaRepository: disponibiliza métodos prontos para realizar operações CRUD
na entidade Aluno, utilizando o Long como tipo do seu ID.*/
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // save()       -> Salvar ou atualizar um aluno.
    // findAll()    -> Buscar todos os alunos.
    // findById()   -> Buscar um aluno pelo ID.
    // deleteById() -> Excluir um aluno pelo ID.
    // existsById() -> Verificar se um aluno existe pelo ID.

}
