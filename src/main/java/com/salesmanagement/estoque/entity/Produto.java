package com.salesmanagement.estoque.entity;

import jakarta.persistence.*;
import lombok.*;

@Builder
@Entity
@Table(name = "produtos")
@Data
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Integer codigoProduto;

    @Column(nullable = false)
    private String descricaoProduto;

    @Column(nullable = false)
    private Integer estoque;

    public Produto(Integer codigoProduto, String descricaoProduto, Integer estoque) {
        this.codigoProduto = codigoProduto;
        this.descricaoProduto = descricaoProduto;
        this.estoque = estoque;
    }
}
