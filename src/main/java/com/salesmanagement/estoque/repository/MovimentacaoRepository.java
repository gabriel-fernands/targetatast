package com.salesmanagement.estoque.repository;

import com.salesmanagement.estoque.entity.Movimentacao;
import com.salesmanagement.estoque.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findByProdutoOrderByDataHoraDesc(Produto produto);

    boolean existsByNumeroIdentificador(String numeroIdentificador);
}
