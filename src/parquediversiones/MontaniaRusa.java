package parquediversiones;

import java.util.ArrayList;

public class MontaniaRusa extends Atraccion {

    private ArrayList<Giro> giros;
    public static final int GIRO_INTENSO = 180;

    public MontaniaRusa(ArrayList<Giro> giros, String nombre, int capacidadMaxPersonas, int diasDesdeMantenimiento) {
        super(nombre, capacidadMaxPersonas, diasDesdeMantenimiento);
        this.giros = giros;
    }

    @Override
    public double nivelIntensidadEspecifica() {
        return acumuladorIntensidad(GIRO_INTENSO);
    }

    public double acumuladorIntensidad(double valorGiro) {
        double intensidad = 0;
        for (Giro g : giros) {
            if (g.isMayorOIgualA(valorGiro)) {
                intensidad += g.getFuerzaG();
            }
        }
        return intensidad;
    }

}
