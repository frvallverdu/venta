package com.ventas_vm_cl.ventas_vm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ventas_vm_cl.ventas_vm.model.Venta;
import com.ventas_vm_cl.ventas_vm.repository.VentaRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    public List<Venta> findAll(){
        return ventaRepository.findAll();
    }

    public Venta findById(Integer id){
        return ventaRepository.findById(id).get();
    }

    public Venta save(Venta venta){
        return ventaRepository.save(venta);
    }

    public void deleteById(Integer id){
        ventaRepository.deleteById(id);
    }

    public List<Venta> obtenerHistorialPorRut(String rutCliente){
        return ventaRepository.findAllByRutClienteOrderByFechaVentaDesc(rutCliente);
    }

    public Venta findByRutCliente(String rutCliente){
        return ventaRepository.findFirstByRutClienteOrderByFechaVentaDesc(rutCliente);
    }

    
}
