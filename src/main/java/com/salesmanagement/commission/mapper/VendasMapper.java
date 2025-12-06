package com.salesmanagement.commission.mapper;

import com.salesmanagement.commission.dto.VendaDTO;
import com.salesmanagement.commission.entity.Venda;

public class VendasMapper {

    public static Venda toEntity(VendaDTO dto){
        return Venda.builder()
                .id(dto.getIdVenda())
                .valor(dto.getValor())
                .vendedor(dto.getVendedor())
                .build();
    }
    public static VendaDTO toDto(Venda entity){
        return VendaDTO.builder()
                .idVenda(entity.getId())
                .valor(entity.getValor())
                .vendedor(entity.getVendedor())
                .build();
    }
}

