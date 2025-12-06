package com.salesmanagement.estoque.repository;

import com.salesmanagement.estoque.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    Optional<Produto> findByCodigoProduto(Integer codigoProduto);

    boolean existsByCodigoProduto(Integer codigoProduto);
}
