package com.example.mtprojetos.crud_clientes.controllers;

import com.example.mtprojetos.crud_clientes.dto.ClientDTO;
import com.example.mtprojetos.crud_clientes.services.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController //Anotação marca a classe como um controlador onde cada metodo retorna um domínio de objeto em vez de uma vista.
@RequestMapping(value = "/clients") //Define que todas as requisições que chegam para a rota /clients serão tratadas por este controlador.
public class ClientController {


//---------------- GET - BUSCAR INFORMAÇÕES ----------------\\

    @Autowired //Injeção de dependência automática pelo Spring.
    private ClientService service;

//Busca informação específica conforme id informado.
    @GetMapping(value = "/{id}") //Especifica que o metodo deve responder a requisições GET.
    public ResponseEntity<ClientDTO> findById(@PathVariable Long id){
        ClientDTO dto = service.findByID(id);
        return ResponseEntity.ok(dto);
    }

//Busca informações gerais e organizadas por páginas.
    @GetMapping
    public ResponseEntity<Page<ClientDTO>> findAll(Pageable pageable){
        Page<ClientDTO> dto = service.findAll(pageable);
        return ResponseEntity.ok(dto);
    }

//---------------- POST - INSERIR NOVAS INFORMAÇÕES ----------------\\

    @PostMapping //Metodo responde a requisições POST na URL especificada em "@RequestMapping".
    public ResponseEntity<ClientDTO> insert(@Valid @RequestBody ClientDTO dto){
        dto = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

//---------------- PUT - ATUALIZA INFORMAÇÕES ----------------\\

    @PutMapping(value = "/{id}")
    public ResponseEntity<ClientDTO> update(@PathVariable Long id, @Valid @RequestBody ClientDTO dto){
        dto = service.update(id,dto);
        return ResponseEntity.ok(dto);
    }

//---------------- DELETE - EXCLUI INFORMAÇÕES ----------------\\
    @DeleteMapping(value = "/{id}")// Metodo responderá a requisições HTTP DELETE enviadas para a URL.
    public ResponseEntity<Void> delete (@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build(); // Retorna uma resposta HTTP com status 204 (No Content).
    }

}
