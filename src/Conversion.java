import java.text.DecimalFormat;

public class Conversion {
    private String monedaBase;
    private String monedaTarget;
    private String tasaConversion; // Cambiar a String para formatear
    private String cantidadOriginal; // Cambiar a String para formatear
    private String cantidadConvertida; // Cambiar a String para formatear
    private String fecha;

    public Conversion(String monedaBase, String monedaTarget, double tasaConversion, double cantidadOriginal, double cantidadConvertida, String fecha) {
        this.monedaBase = monedaBase;
        this.monedaTarget = monedaTarget;
        DecimalFormat df = new DecimalFormat("0.0000");
        this.tasaConversion = df.format(tasaConversion);
        this.cantidadOriginal = new DecimalFormat("0.00").format(cantidadOriginal);
        this.cantidadConvertida = new DecimalFormat("0.0000").format(cantidadConvertida);
        this.fecha = fecha;
    }

    public String getMonedaBase() {
        return monedaBase;
    }

    public void setMonedaBase(String monedaBase) {
        this.monedaBase = monedaBase;
    }

    public String getMonedaTarget() {
        return monedaTarget;
    }

    public void setMonedaTarget(String monedaTarget) {
        this.monedaTarget = monedaTarget;
    }

    public String getTasaConversion() {
        return tasaConversion;
    }

    public void setTasaConversion(double tasaConversion) {
        this.tasaConversion = String.valueOf(tasaConversion);
    }

    public String getCantidadOriginal() {
        return cantidadOriginal;
    }

    public void setCantidadOriginal(double cantidadOriginal) {
        this.cantidadOriginal = String.valueOf(cantidadOriginal);
    }

    public String getCantidadConvertida() {
        return cantidadConvertida;
    }

    public void setCantidadConvertida(double cantidadConvertida) {
        this.cantidadConvertida = String.valueOf(cantidadConvertida);
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
