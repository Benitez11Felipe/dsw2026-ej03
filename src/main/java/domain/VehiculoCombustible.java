package domain;

public class VehiculoCombustible extends Vehiculo {

    private double kilometrosPorLitro;
    private double litrosExtra;

    public VehiculoCombustible(String patente, String marca, String modelo, int anio, double capacidadCarga, Sucursal sucursal, double kilometrosPorLitro, double litrosExtra) {
        
        super(VehiculoTipo.COMBUSTIBLE, patente, marca, modelo, anio, capacidadCarga, sucursal);
        this.kilometrosPorLitro = kilometrosPorLitro;
        this.litrosExtra = litrosExtra;

    }
    
     public double getKilometrosPorLitro() {

        return kilometrosPorLitro;

    }

    public double getLitrosExtra() {

        return litrosExtra;

    }

    @Override

    public double calcularConsumo(double kilometros) {
        // Antes se hacía kilometrosPorLitro - litrosExtra, lo cual no representaba
        // el consumo real del vehículo.

        // Se calcula correctamente el consumo base:
        double consumo = kilometros / kilometrosPorLitro;

        // Se incorpora la lógica de antigüedad (> 5 años)
        int anioActual = java.time.Year.now().getValue();
        int antiguedad = anioActual - anio;

        // Se agregan litros extra cada 15 km recorridos, según el enunciado
        if (antiguedad > 5) {

            consumo += (kilometros / 15) * litrosExtra;

        }

        return consumo;

    }

}
