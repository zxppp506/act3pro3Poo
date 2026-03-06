import java.time.LocalDate;
import java.util.ArrayList;

public class act3pro3Vehiculo {

    private String marca;
    private String modelo;
    private float maxCarga;
    private LocalDate fechaAdquisicion;
    private ArrayList<act3pro3Viaje> viajes;

    public act3pro3Vehiculo(String marca, String modelo, float maxCarga,LocalDate fechaAdquisicion){
        this.marca=marca;
        this.modelo=modelo;
        this.maxCarga=maxCarga;
        this.fechaAdquisicion=fechaAdquisicion;
        this.viajes=new ArrayList<>();
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public float getMaxCarga() {
        return maxCarga;
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public ArrayList<act3pro3Viaje> getHistorialViaje() {
        return viajes;
    }

    public void addViaje(act3pro3Viaje v){
        viajes.add(v);
    }

    public void removeViaje(act3pro3Viaje v){
        viajes.remove(v);
    }

    @Override
    public String toString() {
        return "Marca: " + marca +
                "\nModelo: " + modelo +
                "\nCarga máxima: " + maxCarga +
                "\nFecha de Adquisión: " + fechaAdquisicion +
                "\nViajes realizados: " + viajes;
    }
}
