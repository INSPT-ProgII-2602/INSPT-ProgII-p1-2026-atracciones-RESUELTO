package parquediversiones;

public class Utilitaria {

    private Utilitaria() {
    }

    public static String validarCadena(String cadena) {
        if(cadena==null||cadena.length()<=2)
            throw new RuntimeException("La cadena "+ cadena+ " es vacia o tiene menos de 3 caracteres");
        return cadena;
    }

    public static double validarMayorACero(double n) {
        if(n<=0)
            throw new RuntimeException("El valor "+ n+ " debe ser mayor a cero");
        return n;
    }

    public static double validarEntre(double n, double min, double max) {
        if(n<min||n>max)
            throw new RuntimeException("El valor "+ n+ " debe estar entre "+ min+" y "+ max);
        return n;
    }

}