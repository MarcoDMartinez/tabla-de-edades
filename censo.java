import java.util.Scanner;

public class censo {

    public static void main(String[] args) {
    
    int edad;
    char genero;
    int nino = 0, nina = 0, adolecenteh = 0, adolecentem = 0, adultojovemh = 0, adultojovenm = 0, adultoh = 0, adultom = 0, terceraedadh = 0, terceraedadm = 0;
    char salir = 'n';
    Scanner scanner = new Scanner(System.in);

    while(salir != 's'){

        System.out.println("Ingresa tu edad: ");
        edad = scanner.nextInt();

        System.out.println("Ingresa tu genero con H para hombre y M para mujer: ");
        genero = scanner.next().charAt(0);

        if (edad < 16 && genero == 'h' ){

            System.out.println("Eres un niño.");
            nino++;
        } else {
            if(edad < 16 && genero == 'm'){

                System.out.println("Eres una niña.");
                nina++;
            } else{
                if(edad < 22 && genero == 'h'){

                    System.out.println("Eres un adolecente hombre.");
                    adolecenteh++;
                } else {
                    if(edad < 22 && genero == 'm'){
                        System.out.println("Eres un adolecente mujer.");
                        adolecentem++;
                    } else {
                        if(edad < 31 && genero == 'h'){
                            System.out.println("Eres un adulto joven hombre.");
                            adultojovemh++;
                        } else {
                            if(edad < 31 && genero == 'm'){
                                System.out.println("Eres un adulto joven mujer.");
                                adultojovenm++;
                            } else {
                                if(edad < 61 && genero == 'h'){
                                    System.out.println("Eres un adulto hombre.");
                                    adultoh++;
                                } else {
                                    if(edad < 61 && genero == 'm'){
                                        System.out.println("Eres un adulto mujer.");
                                        adultom++;
                                    } else {
                                        if(edad > 60 && genero == 'h'){
                                            System.out.println("Eres una persona de la tercera edad hombre.");
                                            terceraedadh++;
                                        } else {
                                            System.out.println("Eres una persona de la tercera edad mujer.");
                                            terceraedadm++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } 
        System.out.println("Presiona S para salir del sistema, de lo contrario, presione otra tecla.");
        salir = scanner.next().charAt(0);
    }
    System.out.println("Tabla de reporte: ");
    System.out.println("Niños: "+nino);
    System.out.println("Niñas: "+nina);
    System.out.println(" ");
    System.out.println("Adolecente Hombre: "+adolecenteh);
    System.out.println("Adolecente mujer: "+adolecentem);
    System.out.println(" ");
    System.out.println("Adulto joven Hombre: "+ adultojovemh);
    System.out.println("Adulto joven Mujer: "+ adultojovenm);
    System.out.println(" ");
    System.out.println("Adulto Hombre: "+adultoh);
    System.out.println("Adulto Mujer: "+ adultom);
    System.out.println(" ");
    System.out.println("Persona de la tercera edad Hombre: "+terceraedadh);
    System.out.println("Persona de la tercera edad Mujer: "+terceraedadm);
    
    }
}
