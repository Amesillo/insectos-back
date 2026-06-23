package com.postgres.insectos_crud.dto;

public class InsectoDTO {
    private Long id;
    private String nombre; // Nota que aquí lo llamamos diferente para el cliente
    private String especie;
    private boolean peligroso; // Cambiamos el nombre del atributo por seguridad/diseño

    // Constructores
    public InsectoDTO() {}

    public InsectoDTO(Long id, String nombre, String especie, boolean peligroso) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.peligroso = peligroso;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public boolean isPeligroso() { return peligroso; }
    public void setPeligroso(boolean peligroso) { this.peligroso = peligroso; }
}