package parquediversiones;

public class Giro {

    private double grados;
    private double fuerzaG;
    public static final int GIRO_MIN = 0;
    public static final int GIRO_MAX = 360;

    public Giro(double grados, double fuerzaG) {
        setGrados(grados);
        setFuerzaG(fuerzaG);
    }

    private void setGrados(double grados) {        
        this.grados = Utilitaria.validarEntre(grados, GIRO_MIN, GIRO_MAX);
    }

    private void setFuerzaG(double fuerzaG) {
        this.fuerzaG = Utilitaria.validarMayorACero(grados);
    }
       
    public double getFuerzaG() {
        return fuerzaG;
    }

    boolean isMayorOIgualA(double cantGrados) {
        return grados>=cantGrados;
    }

}