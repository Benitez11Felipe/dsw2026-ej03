package domain;

public class VehiculoElectrico extends Vehiculo {

    private double kwhBase;

    public VehiculoElectrico(String patente, String marca, String modelo, int anio, double capacidadCarga, Sucursal sucursal, double kwhBase) {

        super(VehiculoTipo.ELECTRICO, patente, marca, modelo, anio, capacidadCarga, sucursal);

        this.kwhBase = kwhBase;

    }

    @Override

    public double calcularConsumo(double kilometros) {

        // Antes el método no recibía parámetros, por lo que NO sobrescribía
        // el método de la clase padre (calcularConsumo(double)).
        // Esto provocaba que siempre se use el método base que devuelve 0.

        // Se ajusta la fórmula para calcular el consumo correctamente
        // según los km recorridos (kWh cada 100 km).
        double total = (kwhBase * kilometros) / 100;
    
        // Antes se sumaba 0.15 en vez de multiplicar.
        // Ahora se aplica un incremento del 15% cuando corresponde.
        if (capacidadCarga > 1200) {

            total = total * 1.15;

        }

        return total;

    }

}
