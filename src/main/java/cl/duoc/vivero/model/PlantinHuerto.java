package cl.duoc.vivero.model;

import java.time.LocalDate;

public class PlantinHuerto extends PedidosPlantas{
    private String especie;
    private String temporada;

    public PlantinHuerto(int id,String codigo, String descripcion, LocalDate fechaRegistro,int cantidad,
                         String estado,Comprador comprador,String especie,String temporada) {
        super (id,codigo,descripcion,fechaRegistro,cantidad, estado,comprador);
        setEspecie(especie);
        setTemporada(temporada);
    }
    @Override
    public String getTipo() {
        return "Plantin de huerto";
    }
    @Override
    public double calcularValor(){
        return calcularBase() - calcularDescuento();
    }

    @Override
    public double calcularDescuento(){
        if ( getCantidad() >=10){
         return calcularBase () *0.05;
        }
        return 0;
    }
    private double calcularBase (){
        double precio = 1500;
        if ( especie.equals("tomate") || especie.equals("albahaca") ){
            precio = precio + 500;

        }
        return precio * getCantidad()   ;
    }

    public void setEspecie(String especie){
        if(especie == null || !(especie.equals("tomate") || especie.equals("lechuga")|| especie.equals("albahaca"))){
            throw new IllegalArgumentException("La especie debe ser tomate, lechuga o albahaca");
        }
        this.especie = especie;
    }
    public String getEspecie(){
        return especie;
    }

    public String getTemporada() {
        return temporada;
    }
    public void setTemporada(String temporada) {
        if ( temporada == null || !(temporada.equals("primavera") || temporada.equals("verano") || temporada.equals("otoño"))){
            throw new IllegalArgumentException("La temporada debe ser primavera, verano u otoño");
        }
        this.temporada = temporada;
    }
}
