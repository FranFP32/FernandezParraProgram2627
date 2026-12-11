package U3.EjNaveEspacial;

/**
 *
 * private String nombre,
 * private double combustible
 * private boolean enMision
 *
 * public
 *
 * * funciones del objeto:
 *     * despegar()=> cambia enMision de false a true;
 *     * aterrizar()=>
 *     * consumirCombustile(DOUBLE LITROS)=>los litros que va gastando get.Combustible los litos que le paso
 *
 * */

public class NaveEspacial {
    /**
     * Atributos iniciales
     * */
   public String nombre;
   public double combustible;
   public boolean enMision;


   /*Constructor completo */
    public NaveEspacial(String nombre, double combustible, boolean enMision) {
        this.nombre = nombre;
        this.combustible = combustible;
        this.enMision = enMision;
    }


    /*Constructor solo nombre y combustible*/
    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        this.combustible = combustible;
    }
    /*Constructor nombre y enMision*/

    public NaveEspacial(String nombre, boolean enMision) {
        this.nombre = nombre;
        this.enMision = enMision;
    }
    /*GETTER AND SETTER*/

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {

        if (nombre.equals("")) {
            nombre = "N/A";
            this.nombre = nombre;
        }

    }

    public double getCombustible() {

        return combustible;
    }

    public void setCombustible(double combustible) {
        if (combustible > 0.00 || combustible <= 999.99) {
            this.combustible = combustible;
        }else {
            this.combustible = 100.00;
        }
    }

    public boolean isEnMision() {
        return enMision;
    }

    public void setEnMision(boolean enMision) {
        this.enMision = enMision;
    }

    /**Metodos despegue y a aterrizaje*/

    /**Despegar*/
    public void  despegar(double combustible,boolean enMision) {
        String mensaje="";
        boolean despegar=false;
        if ((combustible >= 100.00)) {
            despegar=true;
            enMision=true;
            mensaje="Puede salir de mision "+despegar;
            System.out.println(mensaje);

        }else{
            despegar=false;
            enMision=false;
            mensaje="No puede salir sin combustible "+despegar;
            System.out.println(mensaje);
        }

    }
    /**Aterrizar*/
    public void aterrizar(boolean enMision) {
        String mensaje="";
        enMision=true;
        boolean aterrizar=false;
        if (enMision==true) {
            aterrizar=true;
            mensaje="Puede aterrizar";
        }else{
            mensaje="No puede aterrizar";
        }
        System.out.println(mensaje);

    }
    /**Consumo a los 100*/
    public  void consumirCombustible(double consumo) {
        String mensaje="";
        consumo=consumo;
        double queda=this.combustible-consumo;

        if(consumo<0&&consumo>999.99){
            mensaje="No se puede consumir mas de lo que tiene ";
        }else{
            if (queda<0){
                mensaje="No hay sopa ";
            }else{
                if(this.combustible<0){
                    mensaje="No hay sopa";
                }else{
                    mensaje="Le quedan "+queda;
                }
            }
        }

        System.out.println(mensaje);
    }


    /*ToString*/

    @Override
    public String toString() {
        return "NaveEspacial{" +
                "nombre='" + nombre + '\'' +
                ", combustible=" + combustible +
                ", enMision=" + enMision +
                '}';
    }
}

