package com.example.mtprojetos.crud_clientes.dto;

import com.example.mtprojetos.crud_clientes.entities.Client;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class ClientDTO {

    //Atributos
    private Long id;
    @NotBlank(message = "Campo obrigatório. Não pode ser vazio.")
    private String name;
    private String cpf;
    private Double income;
    @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")
    @PastOrPresent(message = "Data de nascimento inválida. Não pode ser data futura.")
    private LocalDate birthDate;
    private Integer children;

    //Construtor vazio
    public ClientDTO(){};

    //Construtor com parâmetros
    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    //Construtor para criação de objeto do tipo DTO para ser utilizado na classe "ClientService"
    public ClientDTO(Client entity){
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }

    //Metodos Get e Set
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
