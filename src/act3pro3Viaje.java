import java.time.LocalDate;

public class act3pro3Viaje {
    private String ciudadDestino;
    private String direccion;
    private LocalDate fechaViaje;
    private LocalDate fechaRegreso;
    private String descripcionCarga;
    private float montoViajeKg;
    private float montoViajePesos;
    private act3pro3Vehiculo autoAsignado;
    private boolean estadoViaje;

    public act3pro3Viaje(String ciudadDestino, String direccion, LocalDate fechaViaje,
                         LocalDate fechaRegreso, String descripcionCarga,
                         float montoViajeKg, float montoViajePesos,
                         act3pro3Vehiculo autoAsignado, boolean estadoViaje) {

        this.ciudadDestino = ciudadDestino;
        this.direccion = direccion;
        this.fechaViaje = fechaViaje;
        this.fechaRegreso = fechaRegreso;
        this.descripcionCarga = descripcionCarga;
        this.montoViajeKg = montoViajeKg;
        this.montoViajePesos = montoViajePesos;
        this.autoAsignado = autoAsignado;
        this.estadoViaje = estadoViaje;

        if(autoAsignado != null){
            autoAsignado.addViaje(this);
        }
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaViaje() {
        return fechaViaje;
    }

    public LocalDate getFechaRegreso() {
        return fechaRegreso;
    }

    public String getDescrCarga() {
        return descripcionCarga;
    }

    public float getMontoViajeKg() {
        return montoViajeKg;
    }

    public float getMontoViajePesos() {
        return montoViajePesos;
    }

    public act3pro3Vehiculo getAutoAsignado() {
        return autoAsignado;
    }

    public boolean getEstadoViaje() {
        return estadoViaje;
    }

    public void setEstadoViaje(boolean estado) {

        this.estadoViaje = estado;

        if (!estado && autoAsignado != null) {
            autoAsignado.removeViaje(this);
        }
    }

    public String toString() {
        return "Destino: " + ciudadDestino +
                "\nDireccion: " + direccion +
                "\nFecha viaje: " + fechaViaje +
                "\nFecha regreso: " + fechaRegreso +
                "\nDescripcion carga: " + descripcionCarga +
                "\nCarga (kg): " + montoViajeKg +
                "\nMonto ($): " + montoViajePesos +
                "\nVehiculo: " + autoAsignado.getMarca() + " " + autoAsignado.getModelo() +
                "\nEstado viaje: " + estadoViaje;
    }
}