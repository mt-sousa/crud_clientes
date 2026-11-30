package com.example.mtprojetos.crud_clientes.repositories;

import com.example.mtprojetos.crud_clientes.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//Esse repositório estenderá JpaRepository permitindo que utilizemos os métodos fornecidos para interagir com o banco de dados.
public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> id(Long id);
}
