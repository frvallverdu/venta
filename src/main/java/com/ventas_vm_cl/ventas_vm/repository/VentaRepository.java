package com.ventas_vm_cl.ventas_vm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventas_vm_cl.ventas_vm.model.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Integer> {

    List<Venta> findAllByRutClienteOrderByFechaVentaDesc(String rutCliente);

    Venta findFirstByRutClienteOrderByFechaVentaDesc(String rutCliente);


    
}
