package com.github.Boveri.ms.pedidos.dto;

import com.github.Boveri.ms.pedidos.entities.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class StatusDTO {

    private Status status;
}
