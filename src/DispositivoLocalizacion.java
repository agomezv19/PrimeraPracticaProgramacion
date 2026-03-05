import java.util.ArrayList;
import java.util.List;

public class DispositivoLocalizacion {

    private String codigoDispositivo;
    private String estadoDispositivo;
    private List<RegistroUbicacion> registros;

    DispositivoLocalizacion(String codigoDispositivo, String estadoDispositivo) {
        this.codigoDispositivo = codigoDispositivo;
        this.estadoDispositivo = estadoDispositivo;
        this.registros = new ArrayList<>();
    }

    public String getCodigoDispositivo() { return codigoDispositivo; }
    public String getEstadoDispositivo() { return estadoDispositivo; }
    public List<RegistroUbicacion> getRegistros() { return registros; }
    public void setCodigoDispositivo(String codigoDispositivo) { this.codigoDispositivo = codigoDispositivo; }
    public void setEstadoDispositivo(String estadoDispositivo) { this.estadoDispositivo = estadoDispositivo; }

    public void registrarUbicacion(int id, String informacion) {
        this.registros.add(new RegistroUbicacion(id, informacion));
    }

    @Override
    public String toString() {
        return "DispositivoLocalizacion { codigo='" + codigoDispositivo
                + "', estado='" + estadoDispositivo
                + "', totalRegistros=" + registros.size() + " }";
    }
}