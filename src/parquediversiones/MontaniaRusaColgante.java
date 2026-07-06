package parquediversiones;

import java.util.ArrayList;

public class MontaniaRusaColgante extends MontaniaRusa {

    private double coefAerodinamica;
    public static final double AERO_MIN = 0.1;
    public static final double AERO_MAX = 0.3;
    public static final int GIRO_FUERTE = 135;

    public MontaniaRusaColgante(double coefAerodinamica, ArrayList<Giro> giros, String nombre, int capacidadMaxPersonas, int diasDesdeMantenimiento) {
        super(giros, nombre, capacidadMaxPersonas, diasDesdeMantenimiento);
        this.coefAerodinamica = Utilitaria.validarEntre(coefAerodinamica, AERO_MIN, AERO_MAX);
    }

    @Override
    public double nivelIntensidadEspecifica() {
        return super.acumuladorIntensidad(GIRO_FUERTE) + coefAerodinamica * getCapacidadMaxPersonas();
    }

}