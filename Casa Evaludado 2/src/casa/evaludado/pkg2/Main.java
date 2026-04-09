/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casa.evaludado.pkg2;

import javax.swing.JOptionPane;

/**
 *
 * @author Alejandro
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Habitacion[][] a = new Habitacion[3][3];

        // Cargar avion manual sin bucle para ahorrarme demasiado tiempo
        
        a[0][0] = new Habitacion("1","Simple", 500 , "Libre");
        a[0][1] = new Habitacion("2","Simple", 500 , "Libre");
        a[0][2] = new Habitacion("3","Simple", 500 , "Sucia");

        a[1][0] = new Habitacion("4","Doble", 300 , "Ocupada");
        a[1][1] = new Habitacion("5","Doble", 300 , "Ocupada");
        a[1][2] = new Habitacion("6","Doble", 300 , "Sucia");

        a[2][0] = new Habitacion("7","Triple", 100 , "Libre");
        a[2][1] = new Habitacion("8","Triple", 100 , "Ocupada");
        a[2][2] = new Habitacion("9","Triple", 100 , "Sucia");

        String opcion = "";
        
        
        //Bucle para menu 
        
        while (!opcion.equals("4")) {

            opcion = JOptionPane.showInputDialog(
                    
                "1. Ver mapa\n"
              + "2. Realizar cambios\n"
              + "3. Reporte\n"
              + "4. Salir\n"

            );
            
            if (opcion.equals("1")) {
                
                //String para concatenarlo con los datos
                

                String msg = "";

                for (int i=0;i<3;i++){
                    for (int j=0;j<3;j++){
                        msg = msg + a[i][j].codigo + " - " + a[i][j].clase + " - " + a[i][j].estado + " - " + a[i][j].precioBase + "\n";
                    }
                    msg = msg + "\n";
                }

                JOptionPane.showMessageDialog(null,msg);
                
                // Editar los valores solamente pide fila, columna y pasa a editar todo 
            } if (opcion.equals("2")) {
                
                String fila = JOptionPane.showInputDialog("Fila (1 - 3)");
                String col = JOptionPane.showInputDialog("Columna (1 - 3)");

                int f = Integer.parseInt(fila) - 1;
                int c = Integer.parseInt(col) - 1;
                
                String nuevoEstado = JOptionPane.showInputDialog("Ingrese el cambio de estado (Libre - Ocupada - Sucia): ");
                String nuevaClase = JOptionPane.showInputDialog("Ingrese el cambio de clase (Simple - Doble - Triple): ");
                int nuevoPrecioBase = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el cambio de precio: "));
                
                a[f][c].estado = (nuevoEstado);
                a[f][c].clase = (nuevaClase);
                a[f][c].precioBase = (nuevoPrecioBase);
                
                
                // Permite el reporte 
            } if (opcion.equals("3")) {
                
                
                int contadorLibre = 0;
                int contadorOcupadas = 0;
                int contadorSucias = 0;
                double ganancia = 0;
                
                
                
                //Detecta el estado y suma 
                for(int i = 0; i < 3; i++){
                    for(int j = 0; j < 3; j++){
                        
                         
                        if("Libre".equals(a[i][j].estado)){
                            contadorLibre ++;

                        }else if("Ocupada".equals(a[i][j].estado)){
                            contadorOcupadas ++;
                            
                        }else if("Sucia".equals(a[i][j].estado)){
                            contadorSucias ++;
                            
                            
                        }
                    }
                }
                
                //Detecta los precio y los suma
                
                for(int i = 0; i < 3; i++){
                    for(int j = 0; j <3; j++){
                        
                        if("Ocupada".equals(a[i][j].estado)){
                            
                            int precio = (a[i][j].precioBase);
                            ganancia += precio;
                            
                            
                        }
                    }
                }
                
                
                
                //Reporte
                
                double promediolibre = (contadorLibre/9) * 100 ;
                double promedioOcupadas = (contadorOcupadas/9) * 100;
                double promedioSucias = (contadorSucias/9) * 100;
                
                /*
                
                Intente de todo.. multiplique x 100, hice conversiones de datos, me arriegue cambiando partes del codigo faltando 30min
                -> la logica del calculo esta bien pero no se donde esta el error.
                
                */
                
                JOptionPane.showMessageDialog(null, 
                        "Contador de habitaciones libres: " + contadorLibre + "\n" +
                        "Promedio libres: " + promediolibre + "\n" +
                        "Contador de habitaciones ocupadas: " + contadorOcupadas + "\n" +
                        "Promedio ocupadas: " + promedioOcupadas + "\n" +      
                        "Contador de habitacion sucias: " + contadorSucias + "\n" +
                        "Promedio sucias: " + promedioSucias + "\n" +       
                        "Ganacias totales: " + ganancia);
            }
        }
    }
}
    
    
    
    
