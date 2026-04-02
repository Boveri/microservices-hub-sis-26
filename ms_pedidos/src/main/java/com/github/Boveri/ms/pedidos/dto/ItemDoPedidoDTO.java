package com.github.Boveri.ms.pedidos.dto;

import com.github.Boveri.ms.pedidos.entities.ItemDoPedido;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemDoPedidoDTO {

    private Long id;

    @NotNull(message = "Quantidade requerido")
    @Positive(message = "Quantidade deve ser um número positiva")
    private Integer quantidade;

    @NotNull(message = "Descrição requerido")
    private String descricao;

    @NotNull(message = "Valor unitário requerido")
    @Positive(message = "Valor unitário deve ser positivo")
    private BigDecimal precoUnitario;

    public ItemDoPedidoDTO(ItemDoPedido itemDoPedido){
            id = itemDoPedido.getId();
            quantidade = itemDoPedido.getQuantidade();
            descricao = itemDoPedido.getDescricao();
            precoUnitario = itemDoPedido.getPrecoUnitario();
    }
}
