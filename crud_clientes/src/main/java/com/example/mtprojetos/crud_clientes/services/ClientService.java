package com.example.mtprojetos.crud_clientes.services;

import com.example.mtprojetos.crud_clientes.dto.ClientDTO;
import com.example.mtprojetos.crud_clientes.entities.Client;
import com.example.mtprojetos.crud_clientes.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

//Anotação marca a classe como um componente de serviço do Spring.
@Service
public class ClientService {

    @Autowired //Anotação usada para injeção de dependência automática pelo Spring.
    private ClientRepository repository;

    //@Transactional = anotação para definir as características da transação. No caso, somente leitura.
    @Transactional(readOnly = true)
    public ClientDTO findByID(Long id){
        Client client = repository.findById(id).get(); //"findById(Long id)" = recupera um produto específico pelo seu ID. "get()" extraí o produto, se presente.
        return new ClientDTO(client); //O cliente recuperado é então convertido em um ProductDTO
    }
}
