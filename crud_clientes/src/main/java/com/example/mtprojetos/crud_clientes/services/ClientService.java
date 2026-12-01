package com.example.mtprojetos.crud_clientes.services;

import com.example.mtprojetos.crud_clientes.dto.ClientDTO;
import com.example.mtprojetos.crud_clientes.entities.Client;
import com.example.mtprojetos.crud_clientes.repositories.ClientRepository;
import com.example.mtprojetos.crud_clientes.services.exceptions.DataException;
import com.example.mtprojetos.crud_clientes.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service //Anotação marca a classe como um componente de serviço do Spring.
public class ClientService {

    @Autowired //Anotação usada para injeção de dependência automática pelo Spring.
    private ClientRepository repository;

//---------------- GET - BUSCAR INFORMAÇÕES ----------------\\

// Metodo para localizar um cliente pelo ID.
    @Transactional(readOnly = true) //Anotação para definir as características da transação. No caso, somente leitura.
    public ClientDTO findByID(Long id){
        //"findById(Long id)" = recupera um produto específico pelo seu ID. "get()" extraí o produto, se presente.
        Client client = repository.findById(id).orElseThrow( //Lança uma exceção caso não encontre o ID informado.
                () -> new ResourceNotFoundException("Cliente inexistente."));
        return new ClientDTO(client); //O cliente recuperado é então convertido em um ProductDTO
    }

// Metodo para busca paginada(vários clientes).
    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll(Pageable pageable){ // "findAll" busca todos os produtos. O objeto "Pageable" é um parâmetro que contém informações sobre a paginação e ordenação.
        Page<Client> result = repository.findAll(pageable);
        return result.map(x -> new ClientDTO(x));
    }

//---------------- POST - INSERIR NOVAS INFORMAÇÕES ----------------\\
    @Transactional
    public ClientDTO insert(ClientDTO dto){
        Client entity = new Client();
        copyDtoToEntity(dto, entity);
        entity = repository.save(entity);
        return new ClientDTO(entity);
    }

//---------------- PUT - ATUALIZA INFORMAÇÕES ----------------\\
    @Transactional
    public ClientDTO update(Long id, ClientDTO dto){
        try{
            Client entity = repository.getReferenceById(id); // "getReferenceById" busca uma referência à entidade Product com o ID fornecido.
            copyDtoToEntity(dto, entity); // Copia os dados de um ProductDTO para a entidade Product.
            entity = repository.save(entity);
            return new ClientDTO(entity);
        }
        catch (EntityNotFoundException e){
            throw  new ResourceNotFoundException("Cliente inexistente.");
        }

    }

    private void copyDtoToEntity (ClientDTO dto, Client entity){
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
    }

//---------------- DELETE - EXCLUI INFORMAÇÕES ----------------\\
    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new ResourceNotFoundException("Cliente inexistente.");
        }
        try {
            repository.deleteById(id);
        }
        catch (DataIntegrityViolationException e){
            throw new DataException("Falha de integridade referencial.");
        }
    }

}
