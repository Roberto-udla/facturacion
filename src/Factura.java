public class Factura {
    String numeroPieza;
    String descripcionPieza;
    int cantidad;
    double precioPorArticulo;

    public Factura(String numeroPieza, String descripcionPieza, int cantidad, double precioPorArticulo) {
        this.numeroPieza = numeroPieza;
        this.descripcionPieza = descripcionPieza;
        this.cantidad = cantidad > 0 ? cantidad : 0;
        this.precioPorArticulo = precioPorArticulo > 0 ? precioPorArticulo : 0.0;
    }

    public String getNumeroPieza() { return numeroPieza; }
    public String getDescripcionPieza() { return descripcionPieza; }
    public int getCantidad() { return cantidad; }
    public double getPrecioPorArticulo() { return precioPorArticulo; }
    public double obtenerMontoFactura() { return cantidad * precioPorArticulo; }
}