package cl.duoc.vivero.model;

import java.time.LocalDate;

public class PlantaInterior extends PedidosPlantas {

    private int diametroMaceta;
    private String luzRequerida;
    public PlantaInterior(int id, String codigo, String descripcion, LocalDate fechaRegistro, int cantidad,
                         String estado, Comprador comprador, int diametroMaceta, String luzRequerida) {
        super (id,codigo,descripcion,fechaRegistro,cantidad, estado,comprador);
        setDiametroMaceta(diametroMaceta);
        setLuzRequerida(luzRequerida);
    }
    @Override
    public String getTipo() {
        return "Planta de interior";
    }
    @Override
    public double calcularValor(){
        return calcularBase() - calcularDescuento();
    }

    @Override
    public double calcularDescuento(){
        if ( getCantidad() >=5){
            return calcularBase () *0.10;
        }
        return 0;
    }
    private double calcularBase (){
      return (3000 + 100 * diametroMaceta) * getCantidad();

    }
    public int getDiametroMaceta() {
        return diametroMaceta;
    }
    public void setDiametroMaceta(int diametroMaceta) {
        if ( diametroMaceta <8 ||  diametroMaceta > 40){
            throw new IllegalArgumentException("El diametroMaceta debe estar entre 8 y 40 cm");
        }
        this.diametroMaceta = diametroMaceta;
    }
    public String getLuzRequerida() {
        return luzRequerida;
    }
    public void setLuzRequerida(String luzRequerida) {
        if ( luzRequerida == null || !(luzRequerida.equals("baja")|| luzRequerida.equals("media")|| luzRequerida.equals("alta"))){
            throw new IllegalArgumentException("La luz requerida debe ser baja, media o alta");
        }
        this.luzRequerida = luzRequerida;
    }

}
