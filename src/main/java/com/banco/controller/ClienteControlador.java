package com.banco.controller;

import com.banco.model.Cliente;
import com.banco.service.ClienteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@Slf4j
public class ClienteControlador {
    private final ClienteService clienteService;

   public  ClienteControlador(ClienteService clienteService){
       this.clienteService = clienteService;
   }

   @GetMapping
    public ResponseEntity<List<Cliente>> getClientes(){
       return ResponseEntity.ok(clienteService.getClientes());
   }

   @PostMapping
    public ResponseEntity<Cliente> guardarCliente(@RequestBody Cliente cliente){
       log.info("Guardando cliente con nombre: "+ cliente.getNombre());
       return new ResponseEntity<>(clienteService.guardarCliente(cliente),HttpStatus.CREATED);
   }
}
