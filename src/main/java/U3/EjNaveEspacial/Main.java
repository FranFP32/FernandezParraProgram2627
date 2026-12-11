package U3.EjNaveEspacial;

public class Main {


    /*Crear una clse nave espacial
    *
    * aqui en el MAIN  creo dos instancias que cada una tiene que tener un constructor
    * nave 1 new nave contodos los atributos
    * nave 2 solo con el constructor de nave y combustible
    * justo despues hago un sout para comprobar que funciona
    * al que le falte los  datos  que me los rellene con el constructor
    * **/


    static void main() {
        NaveEspacial n1=new NaveEspacial("tardis",500,false);
        NaveEspacial n2=new NaveEspacial("mascarpone",0);
        System.out.println(n1);
        System.out.println(n2);
        n1.despegar(500,false);
        n1.aterrizar(true);
        n1.consumirCombustible(100.3);




    }


}
