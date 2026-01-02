package model;

public class Repartidor {
    private Integer id;
    private String nombre;
    private String vehiculo;

    public Repartidor() {}

    public Repartidor(Integer id, String nombre, String vehiculo) {
        this.id = id;
        this.nombre = nombre;
        this.vehiculo = vehiculo;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getVehiculo() { return vehiculo; }
    public void setVehiculo(String vehiculo) { this.vehiculo = vehiculo; }

    @Override
    public String toString() {
        return "Repartidor{id=%d, nombre='%s', vehiculo='%s'}".formatted(id, nombre, vehiculo);
    }
}