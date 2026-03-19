package com.banco.repository;

import com.banco.model.Cliente;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteRepository{
    private List<Cliente> clientes = new ArrayList<>();
    private static Long id = 1L;

    public List<Cliente> getClientes(){
        return clientes;
    }

    public Cliente guardarCliente(Cliente cliente){
        cliente.setId(id++);
        clientes.add(cliente);
        return cliente;
    }
}

