package com.itb.pizzaria.pizzaria.model.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pedido {
    private Long id;
    private double valorPedido;
    private LocalDateTime dataHoraPedido;
    private LocalDateTime dataHoraEntrega;
    private String status;
    private boolean codStatus;
    }
