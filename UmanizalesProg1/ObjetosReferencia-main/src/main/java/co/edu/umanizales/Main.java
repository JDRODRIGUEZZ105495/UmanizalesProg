package co.edu.umanizales;

import co.edu.umanizales.model.Color;

public class Main {
    public static void main(String[] args) {


        Color red = new Color();
        red.code = 1;
        red.description = "Rojo";

        Color green = new Color();
        green.code = 2;
        green.description = "Verde";

        Color blue = new Color();
        blue.code = 3;
        blue.description = "Azul";

        Color[] colors = {red, green, blue};

        System.out.println( colors[0].description);
        for (Color color : colors) {
            System.out.println("El color es " + color.description);
            color.code = 1;
        }


        Color[] colores = new Color[4];

        colores[0] = red;
        colores[1] = green;
        colores[2] = blue;
        colores[3] = new Color();
        colores[3].code = 4;
        colores[3].description = "Amarillo";

        for(int i=0; i<colores.length; i++) {
            System.out.println("El color es " + colores[i].description);
        }
    }
}
