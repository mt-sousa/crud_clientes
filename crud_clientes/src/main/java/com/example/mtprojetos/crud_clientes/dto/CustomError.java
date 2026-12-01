package com.example.mtprojetos.crud_clientes.dto;

import java.time.Instant;

public class CustomError {

    private Instant timestamp; // timestamp atual
    private Integer status; // status HTTP
    private String erro; //mensagem de erro
    private String path; //caminho da URI solicitada

    public CustomError(Instant timestamp, Integer status, String erro, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.erro = erro;
        this.path = path;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public Integer getStatus() {
        return status;
    }

    public String getErro() {
        return erro;
    }

    public String getPath() {
        return path;
    }
}
