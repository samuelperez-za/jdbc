package model;

public class Usuario {
    private Long id;
    private String nombre;
    private Long edad;


    public Usuario(String nombre, Long edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Usuario(Long id, String nombre, Long edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

   
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getEdad() { return edad; }
    public void setEdad(Long edad) { this.edad = edad; }
}
