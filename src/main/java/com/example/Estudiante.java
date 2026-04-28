package com.example;

public class Estudiante {
    // ──── Atributos ────────────────────────────────────────────────────
    private int id;
    private String nombre;
    private String correo;
    private String ciudad;

    // ──── Constructor ──────────────────────────────────────────────────
    public Estudiante(int id, String nombre, String correo, String ciudad) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.ciudad = ciudad;
    }

    // ──── Métodos ──────────────────────────────────────────────────────

    /**
     * Permite al estudiante buscar una carrera dentro del sistema.
     */
    public void buscarCarrera() {
        System.out.println(nombre + " está buscando una carrera...");
    }

    /**
     * Suscribe al estudiante a la plataforma SIDCU.
     */
    public void suscribirse() {
        System.out.println(nombre + " se ha suscrito a SIDCU.");
    }

    // ──── Getters y Setters ────────────────────────────────────────────
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return "Estudiante{id=" + id + ", nombre='" + nombre + "', correo='" + correo + "', ciudad='" + ciudad + "'}";
    }
}
