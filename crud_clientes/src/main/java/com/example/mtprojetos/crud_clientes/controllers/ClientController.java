package com.example.mtprojetos.crud_clientes.controllers;

import com.example.mtprojetos.crud_clientes.dto.ClientDTO;
import com.example.mtprojetos.crud_clientes.entities.Client;
import com.example.mtprojetos.crud_clientes.repositories.ClientRepository;
import com.example.mtprojetos.crud_clientes.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController //Anotação marca a classe como um controlador onde cada metodo retorna um domínio de objeto em vez de uma vista.
@RequestMapping(value = "/clients") //Define que todas as requisições que chegam para a rota /clients serão tratadas por este controlador.
public class ClientController {

    @Autowired //Anotação usada para injeção de dependência automática pelo Spring.
    private ClientService service;

    @GetMapping(value = "/{id}") //Anotação especifica que o metodo deve responder a requisições GET.
    public ClientDTO findById(@PathVariable Long id){
        return service.findByID(id);
    }
}

/*

 @Autowired //Anotação usada para injeção de dependência automática pelo Spring.
    private ClientRepository repository;

    @GetMapping //Anotação especifica que o metodo teste() deve responder a requisições GET.
    public String teste(){ //Metodo para teste.
        Optional<Client> result = repository.findById(1L); //Busca no banco de dados o Cliente com o ID 1.
        Client client = result.get(); //Obtém o Cliente do Optional.
        return client.getName(); //Obtém o atributo "nome" do objeto "Cliente".
    }
 */