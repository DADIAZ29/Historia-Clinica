package com.spring_Historia_Clinica.app.Entidad;

import jakarta.validation.constraints.*;

public class Registro {

    @NotBlank
    @Size(min = 3, max = 50)
    private String nombre;

    @Min(0)
    @Max(120)
    private int edad;

    @NotBlank
    private String sexo;

    @NotBlank
    @Size(min = 10, max = 20)
    private String cedula;

    private String direccion;

    @Pattern(regexp = "(\\+593)?\\d{7,10}", message = "Teléfono inválido")
    private String telefono;

    @Email(message = "Correo electrónico inválido")
    private String email;

    @NotBlank
    @Size(min = 0, max = 500)
    private String antecedentes;

    @NotBlank
    private String alergias;

    @NotBlank
    @Size(min = 5, max = 300)
    private String diagnostico;

    public Registro() {
    }

    // Getters y Setters con validaciones

    public @NotBlank @Size(min = 3, max = 50) String getNombre() {
        return nombre;
    }

    public void setNombre(@NotBlank @Size(min = 3, max = 50) String nombre) {
        this.nombre = nombre;
    }

    public @Min(0) @Max(120) int getEdad() {
        return edad;
    }

    public void setEdad(@Min(0) @Max(120) int edad) {
        this.edad = edad;
    }

    public @NotBlank String getSexo() {
        return sexo;
    }

    public void setSexo(@NotBlank String sexo) {
        this.sexo = sexo;
    }

    public @NotBlank @Size(min = 10, max = 20) String getCedula() {
        return cedula;
    }

    public void setCedula(@NotBlank @Size(min = 10, max = 20) String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public @Pattern(regexp = "(\\+593)?\\d{7,10}", message = "Teléfono inválido") String getTelefono() {
        return telefono;
    }

    public void setTelefono(@Pattern(regexp = "(\\+593)?\\d{7,10}", message = "Teléfono inválido") String telefono) {
        this.telefono = telefono;
    }

    public @Email(message = "Correo electrónico inválido") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "Correo electrónico inválido") String email) {
        this.email = email;
    }

    public @NotBlank @Size(min = 10, max = 500) String getAntecedentes() {
        return antecedentes;
    }

    public void setAntecedentes(@NotBlank @Size(min = 10, max = 500) String antecedentes) {
        this.antecedentes = antecedentes;
    }

    public @NotBlank String getAlergias() {
        return alergias;
    }

    public void setAlergias(@NotBlank String alergias) {
        this.alergias = alergias;
    }

    public @NotBlank @Size(min = 5, max = 300) String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(@NotBlank @Size(min = 5, max = 300) String diagnostico) {
        this.diagnostico = diagnostico;
    }
}