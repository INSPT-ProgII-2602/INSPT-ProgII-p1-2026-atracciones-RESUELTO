package parquediversiones;

import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {
        AdrenalinaPOO parque= new AdrenalinaPOO();
        AtraccionAcuatica a1= new AtraccionAcuatica(752.38,true,"Tobogan de agua", 2, 28);
        AtraccionAcuatica a2= new AtraccionAcuatica(150,false,"Termas", 35, 10);
        AtraccionAcuatica a3= new AtraccionAcuatica(1500,true,"Balde gigante", 18, 65);
        ArrayList<Giro> girosMr1= new ArrayList<Giro>();
        Giro g1=new Giro(76,10.4);
        Giro g2=new Giro(215,13.8);
        Giro g3=new Giro(150,11.23);
        girosMr1.add(g1);
        girosMr1.add(g2);
        girosMr1.add(g3);
        MontaniaRusa mr1= new MontaniaRusa(girosMr1,"Montania Roja", 16, 88);
        ArrayList<Giro> girosMr2= new ArrayList<Giro>();
        Giro g4=new Giro(32,8.4);
        Giro g5=new Giro(61,9.9);
        girosMr2.add(g4);
        girosMr2.add(g5);
        MontaniaRusa mr2= new MontaniaRusa(girosMr2,"Montania Blanca", 22, 47);
        ArrayList<Giro> girosMr3= new ArrayList<Giro>();
        Giro g6=new Giro(42.5,9.4);
        Giro g7=new Giro(178,14.5);
        Giro g8=new Giro(122,13.9);
        girosMr3.add(g6);
        girosMr3.add(g7);
        girosMr3.add(g8);
        MontaniaRusaColgante mr3=new MontaniaRusaColgante(0.3,girosMr3,"Montania Vertiginosa",20,53);
        parque.agregarAtraccion(a1);
        parque.agregarAtraccion(a2);
        parque.agregarAtraccion(a3);
        parque.agregarAtraccion(mr1);
        parque.agregarAtraccion(mr2);
        parque.agregarAtraccion(mr3);
        System.out.println("Atracciones con intensidad mayor a 12 es: ");
        for(AtraccionResumida i: parque.atraccionesPeligrosas(12)){
            System.out.println(i);
        }
        System.out.println("Se requiere mantenimiento para alguna atraccion con un limite de 30 dias? "+parque.requiereInspeccionEspecial(35));
        System.out.println("Se requiere mantenimiento para alguna atraccion con un limite de 100 dias? "+parque.requiereInspeccionEspecial(100));
    }

}