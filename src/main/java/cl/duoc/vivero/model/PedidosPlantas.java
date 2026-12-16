package cl.duoc.vivero.model;

import java.time.LocalDate;

public abstract class PedidosPlantas implements IValorizable {
    private int id;
    private String codigo;
    private String descripcion;
    private LocalDate fechaRegistro;
    private int cantidad;
    private String estado;
    private Comprador comprador;

    public PedidosPlantas(int id, String codigo, String descripcion, LocalDate fechaRegistro, int cantidad, String estado, Comprador comprador) {
        this.id = id;
        setCodigo(codigo);
        setDescripcion(descripcion);
        setFechaRegistro(fechaRegistro);
        setCantidad(cantidad);
        setEstado(estado);
        setComprador(comprador);
    }

    public abstract String getTipo();

    public String getResumen() {
        return codigo +  " - " + descripcion;
    }

    public String getResumen(String separador) {
        return codigo +separador+descripcion+separador+getFechaRegistro();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if ( codigo == null || !codigo.matches("VIV-[0-9]{4}")){
            throw new IllegalArgumentException("El codigo debe tener el formato VIV-0000");
        }
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if ( descripcion == null ||descripcion.trim().isEmpty()){
            throw new IllegalArgumentException("La descripcion debe ser obligatoria");
        }
        this.descripcion = descripcion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        if ( fechaRegistro == null){
            throw new IllegalArgumentException("La fecha de registro es obligatoria");
        }
        this.fechaRegistro = fechaRegistro;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if ( cantidad < 1 || cantidad > 100){
            throw new IllegalArgumentException("La cantidad debe estar entre 1 y 100");
        }
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if ( estado == null || estado.trim().isEmpty()){
            throw new IllegalArgumentException("El estado es obligatorio");
        }
        this.estado = estado;
    }

    public Comprador getComprador() {
        return comprador;
    }

    public void setComprador(Comprador comprador) {
        if ( comprador == null){
            throw new IllegalArgumentException("El comprador es obligatorio");
        }
        this.comprador = comprador;
    }

    public String getNombreComprador(){
        return comprador.getNombre();
    }
    public double getValor(){
        return calcularValor();
    }
}
