package com.example.demo.dto;


public class UsuarioResponseDTO {

    private Long id;
    private String name;
    private String email;


    public UsuarioResponseDTO(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }


    public Long getId() { return this.id; }
    public String getName() { return this.name; }
    public String getEmail() { return this.email; }
}
