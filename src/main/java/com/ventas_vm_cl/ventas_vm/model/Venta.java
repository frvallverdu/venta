package com.ventas_vm_cl.ventas_vm.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="venta")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false)
    private LocalDate fechaVenta;

    @Column(nullable = false)
    private LocalTime horaVenta;

    @Column(nullable = false)
    private BigDecimal montoTotal;

    @Column(nullable = true)
    private BigDecimal descuento;

    @Column(nullable = true, length = 300)
    private String comentario;

    @Column(nullable = false)
    private BigDecimal montoFinal;

    @Column(nullable = false, length = 50)
    private String nombreCliente;

    @Column(length = 10, nullable = false)
    private String rutCliente;

    @Column(nullable = false, length = 60)
    private String direccionCliente;

    @Column(nullable = false, length = 40)
    private String metodoPago;
    


}
