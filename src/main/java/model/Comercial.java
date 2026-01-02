package model;


public class Comercial {
    private Integer id;
    private String nombre;
    private Double comision;

    public Comercial() {}

    public Comercial(Integer id, String nombre, Double comision) {
        this.id = id;
        this.nombre = nombre;
        this.comision = comision;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Double getComision() { return comision; }
    public void setComision(Double comision) { this.comision = comision; }

    @Override
    public String toString() {
        return "Comercial{id=%d, nombre='%s', comision=%.2f}".formatted(id, nombre, comision);
    }
}