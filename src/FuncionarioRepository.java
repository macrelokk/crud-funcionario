package br.uniesp.si.techback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.uniesp.si.techback.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}