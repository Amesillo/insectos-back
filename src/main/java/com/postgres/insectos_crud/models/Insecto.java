package com.postgres.insectos_crud.models;

import jakarta.persistence.*;

@Entity
@Table(name = "insectos")
public class Insecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreComun;
    private String especie;
    private boolean esVenenoso;

    public Insecto() {}

    // Constructor privado usado por el Builder
    private Insecto(Builder builder) {
        this.nombreComun = builder.nombreComun;
        this.especie = builder.especie;
        this.esVenenoso = builder.esVenenoso;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreComun() { return nombreComun; }
    public void setNombreComun(String nombreComun) { this.nombreComun = nombreComun; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public boolean isEsVenenoso() { return esVenenoso; }
    public void setEsVenenoso(boolean esVenenoso) { this.esVenenoso = esVenenoso; }

    // --- IMPLEMENTACIÓN DEL PATRÓN BUILDER ---
    public static class Builder {
        private String nombreComun;
        private String especie;
        private boolean esVenenoso;

        public Builder nombreComun(String nombreComun) {
            this.nombreComun = nombreComun;
            return this;
        }

        public Builder especie(String especie) {
            this.especie = especie;
            return this;
        }

        public Builder esVenenoso(boolean esVenenoso) {
            this.esVenenoso = esVenenoso;
            return this;
        }

        public Insecto build() {
            return new Insecto(this);
        }
    }
}