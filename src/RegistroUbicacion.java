import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroUbicacion {

    private int id;
    private LocalDateTime fechaHora;
    private String informacionUbicacion;

    RegistroUbicacion(int id, String informacionUbicacion) {
        this.id = id;
        this.fechaHora = LocalDateTime.now();
        this.informacionUbicacion = informacionUbicacion;
    }

    public int getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getInformacionUbicacion() { return informacionUbicacion; }
    public void setInformacionUbicacion(String informacionUbicacion) {
        this.informacionUbicacion = informacionUbicacion;
    }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "RegistroUbicacion { id=" + id
                + ", fechaHora=" + fechaHora.format(fmt)
                + ", ubicacion='" + informacionUbicacion + "' }";
    }
}