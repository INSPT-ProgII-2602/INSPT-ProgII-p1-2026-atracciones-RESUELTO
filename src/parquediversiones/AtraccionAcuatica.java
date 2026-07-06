package parquediversiones;

public class AtraccionAcuatica extends Atraccion {

    private double volumenAgua;
    private boolean conCaidasAbruptas;
    public static final double DIVISOR_VOLUMEN_INTENSIDAD = 1000;
    public static final int PUNTOS_POR_CAIDAS = 20;

    public AtraccionAcuatica(double volumenAgua, boolean conCaidasAbruptas, String nombre, int capacidadMaxPersonas, int diasDesdeMantenimiento) {
        super(nombre, capacidadMaxPersonas, diasDesdeMantenimiento);
        this.volumenAgua = Utilitaria.validarMayorACero(volumenAgua);
        this.conCaidasAbruptas = conCaidasAbruptas;
    }

    @Override
    public double nivelIntensidadEspecifica() {
        double intensidadAgua;
        intensidadAgua=volumenAgua/DIVISOR_VOLUMEN_INTENSIDAD;
        if (conCaidasAbruptas) {
            intensidadAgua += PUNTOS_POR_CAIDAS;
        }
        return intensidadAgua;
    }

}