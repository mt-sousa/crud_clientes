package com.example.mtprojetos.crud_clientes.services;

import com.example.mtprojetos.crud_clientes.dto.ClientDTO;
import com.example.mtprojetos.crud_clientes.entities.Client;
import com.example.mtprojetos.crud_clientes.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service //Anotação marca a classe como um componente de serviço do Spring.
public class ClientService {

    @Autowired //Anotação usada para injeção de dependência automática pelo Spring.
    private ClientRepository repository;

// Metodo para localizar um cliente pelo ID.
    @Transactional(readOnly = true) //Anotação para definir as características da transação. No caso, somente leitura.
    public ClientDTO findByID(Long id){
        Client client = repository.findById(id).get(); //"findById(Long id)" = recupera um produto específico pelo seu ID. "get()" extraí o produto, se presente.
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
        Client entity = repository.getReferenceById(id); // "getReferenceById" busca uma referência à entidade Product com o ID fornecido.
        copyDtoToEntity(dto, entity); // Copia os dados de um ProductDTO para a entidade Product.
        entity = repository.save(entity);
        return new ClientDTO(entity);
    }

    private void copyDtoToEntity (ClientDTO dto, Client entity){
        entity.setName(dto.getName());
        entity.setCpf(dto.getCpf());
        entity.setIncome(dto.getIncome());
        entity.setBirthDate(dto.getBirthDate());
        entity.setChildren(dto.getChildren());
    }

//---------------- DELETE - EXCLUI INFORMAÇÕES ----------------\\
    @Transactional
    public void delete(Long id){
        repository.deleteById(id);
    }

}
