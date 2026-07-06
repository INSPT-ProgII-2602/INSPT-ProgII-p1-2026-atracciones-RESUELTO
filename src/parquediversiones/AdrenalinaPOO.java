package parquediversiones;

import java.util.ArrayList;

public class AdrenalinaPOO {

    private ArrayList<Atraccion> atracciones;

    public AdrenalinaPOO() {
        atracciones = new ArrayList<Atraccion>();
    }

    public void agregarAtraccion(Atraccion atraccion) {
        atracciones.add(atraccion);
    }

    public void agregarAtraccion(double volumen, boolean caidas, String nombre, int capacidad, int diasMantenimiento) {
        atracciones.add(new AtraccionAcuatica(volumen, caidas, nombre, capacidad, diasMantenimiento));
    }

    public ArrayList<AtraccionResumida> atraccionesPeligrosas(double nivelIntensidad) {
        ArrayList<AtraccionResumida> atracPeligrosas = new ArrayList<AtraccionResumida>();
        for (Atraccion a : atracciones) {
            if (a.nivelIntensidadFinal() > nivelIntensidad) {
                atracPeligrosas.add(a.getInfoResumida());
            }
        }
        return atracPeligrosas;
    }

    public boolean requiereInspeccionEspecial(int diasLimite) {
        boolean algunaParaMantenimiento = false;
        int i = 0;
        while (i < atracciones.size() && !algunaParaMantenimiento) {
            algunaParaMantenimiento = atracciones.get(i).requiereInspeccionEspecial(diasLimite);
            i++;
        }
        return algunaParaMantenimiento;
    }

}
