/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package teatromoro;

import java.util.Scanner;

//CLASE PRINCIPAL.
public class TeatroMoro {

        //VARIABLES ESTATICAS GLOBALES
     static String nombreLugar ="Teatro Moro";
     static int capacidadTeatro = 60;
     static int entradaVIP=0;
     static int entradaPlatea=0;
     static int entradaGeneral=0;
     static int ventaTotalEntradas=0;
     static int totalIngresos=0;
     
      //VARIABLES INSTANCIA
     int numeroEntrada = 0;
     String ubicacion = "";
     boolean dctoEstudiante = false;
     boolean dctoTerceraEdad = false;
     double precioFinal = 0;
     
    
     public static void main(String[] args) {
          Scanner tc =new Scanner(System.in);       
       // SE CREA UNA CLASE PARA GUARDAR VARIABLES DE INSTANCIA
       TeatroMoro clase= new TeatroMoro();
          
            int opcion =0;
         
      System.out.println("===..::Bienvenido al sistema de compra de entradas de "+nombreLugar+"::..===");
      do{
      System.out.println("===..::MENU::..===");
      System.out.println("1.Venta De Entradas\n2.Promociones\n3.Busqueda De Entrada.\n4.Eliminar Entrada.\n5.Salir");
      System.out.print("Selecciona una opcion para continuar:");
           
      //VALIDA QUE EL DATO INGRESADO SEA UN NUMERO
          if (!tc.hasNextInt()) {
              System.out.println("Favor ingresa un numero valido");
              tc.next();
              continue;
          }
      
        opcion = tc.nextInt();
        tc.nextLine();
      
      switch(opcion){
          case 1: 
              //REVISAR SI HAY ENTRADAS DISPONIBLES
              if(ventaTotalEntradas>=capacidadTeatro){
                  System.out.println("Lo sentimos!No quedan entradas");
                  break;
                  }
              
        //ELIGE EL SECTOR
       System.out.println("\nSelecciona tu Sector: VIP, Platea, General");
        String sectorElegido = tc.nextLine().toUpperCase();       
              
       int disponible =0;
       boolean sectorValido = true;
       
        switch(sectorElegido){
            case "VIP": disponible = 18 - entradaVIP;
            break; 
            case "PLATEA": disponible =18 - entradaPlatea;
            break;
            case "GENERAL": disponible = 24 - entradaGeneral;
            break;
            default:
                System.out.println("Sector no valido");
            sectorValido = false;
            break;
        }//FIN DEL SWITCH SECTOR
        
        if(!sectorValido)continue;
        
       System.out.println("Cantidad de Entradas?: ");
       int cantEntradas = tc.nextInt();
       tc.nextLine();
       
       if (cantEntradas > disponible){
           System.out.println("No hay suficientes entradas disponibles en este Sector");
       break;
       }
       
       System.out.println("Favor Ingresa tu Edad");
        int edad = tc.nextInt();
        tc.nextLine();
        
        boolean dctoEstudiante = edad <=25;
        boolean dctoTerceraEdad = edad>=60;
        
        //CALCULO DE DESCUENTO SEGUN EDAD
        //ESTUDIANTE HASTA 25
        //TERCERA EDAD DESDE LOS 60
        
        
        //VALOR BASE
       double precioBase=0;
        switch(sectorElegido){
            case "VIP": precioBase = 35000;
            break;
            case "PLATEA": precioBase = 25000;
            break;
            case "GENERAL": precioBase = 15000;
            break;
       }//FIN SWITCH SECTOR
        
        double precioEntrTotal = precioBase * cantEntradas;
        //CALCULO SEGUN % DE DCTO
         double descuentoEdad = dctoEstudiante ? precioBase*0.10: dctoTerceraEdad? precioBase*0.15:0;
         double dctoTotalEdad = descuentoEdad * cantEntradas;
         
        //PRECIO TEMPORAL CON DCTO DE EDAD
         double precioTemporal = (precioEntrTotal- dctoTotalEdad);
         
            //SI SE COMPRAN 5 O MAS ENTRADAS SE HACE UN 30%DE DCTO
          boolean dctoCantidad = false; 
         if(cantEntradas>=5){precioTemporal*=0.70;
         dctoCantidad =true;
         }
      
            
           //ACTUALIZAR VARIABLES ESTATICAS CON LAS COMPRAS EFECTUADAS 
         ventaTotalEntradas += cantEntradas; 
           
        switch(sectorElegido){
           case "VIP": entradaVIP+=cantEntradas;
           break;
           case "PLATEA": entradaPlatea+=cantEntradas;
           break;
           case "GENERAL": entradaGeneral+=cantEntradas;
           break;
       }
        
       totalIngresos += precioTemporal;
       
       clase.numeroEntrada=ventaTotalEntradas;
    
       clase.numeroEntrada = ventaTotalEntradas;
       clase.ubicacion = sectorElegido;
       clase.dctoEstudiante = dctoEstudiante;
       clase.dctoTerceraEdad = dctoTerceraEdad;
       clase.precioFinal = precioTemporal;
             
     System.out.println("Entrada Vendida Con Exito");
     System.out.println("Numero de entrada asignado: "+ clase.numeroEntrada);
     System.out.println("Cantidad de entradas: "+ cantEntradas);
     System.out.println("ubicacion:"+ clase.ubicacion);
     System.out.print("Descuento Aplicado: ");
     
        if(clase.dctoEstudiante){
         System.out.println("Estudiante");
        }else if(clase.dctoTerceraEdad){System.out.println("Adulto Mayor");
        }else if(dctoCantidad){System.out.println("Dcto del 30% por 5 o mas entradas!");
        }else{System.out.println("No aplica a descuento");}
        
      
     System.out.println("Precio Final: $" + clase.precioFinal);
     break;
     
        //FIN DE LA OPCION DE VENTA DE ENTRADAS
       
          case 2:
        System.out.println("\n ===..::PROMOCIONES::..===");
        System.out.println("10% de descuento para Estudiantes");
        System.out.println("15% de descuento para Adulto Mayor");
        System.out.println("30% por la compra de 5 o mas entradas");
        System.out.println();
       break;
      
       //FIN OPCION DE PROMOCIONES
       
          case 3:
              if(clase.numeroEntrada ==0){
           System.out.println("\nNo se han registrado entradas.");
              break;}
              
        boolean cicloBusqueda = true;

    while (cicloBusqueda) {
        System.out.println("\n===..::BUSQUEDA DE ENTRADAS::..==");
        System.out.println("\n1.Por Numero\n2.Sector\n3.Por Tipo(estudiante/Tercera Edad)\n4.Salir de Busqueda");
        System.out.print("Elige como buscar tu entrada: ");
        int busqueda = tc.nextInt();
        tc.nextLine();

        boolean encontrada = false;

        switch (busqueda) {
            case 1:
                System.out.println("..::Indica tu numero de entrada::..");
                if (tc.nextInt() == clase.numeroEntrada) encontrada = true;
                tc.nextLine();
                break;

            case 2:
                System.out.println("..::Indica tu Sector::..");
                if (tc.nextLine().toUpperCase().equals(clase.ubicacion)) encontrada = true;
                break;

            case 3:
                int tipoUsr = 0;
                System.out.println("..::Busqueda por Tipo::..");
                System.out.println("\n1.Estudiante\n2.Tercera Edad");
                tipoUsr = tc.nextInt();
                tc.nextLine();
                
                if ((tipoUsr == 1 && clase.dctoEstudiante) || (tipoUsr == 2 && clase.dctoTerceraEdad)) encontrada = true;
                break;

            case 4:
                cicloBusqueda = false; //SALIR DE LA BUSQUEDA
                break;

                    default:
                        System.out.println("Indica una opcion Valida");
                        break;
                }

                if (encontrada) {
                    System.out.println("Entrada Encontrada!");
                    System.out.println("Cantidad: " + clase.numeroEntrada);
                    System.out.println("Sector: " + clase.ubicacion);
                    System.out.println("Precio Final: $" + clase.precioFinal);
                } else if (busqueda != 4) {
                    System.out.println("No se encontro entrada");
                 }
                    }// FIN DEL CICLO DE BUSQUEDA
                        break;

        case 4:
              if(clase.numeroEntrada == 0){
                  System.out.println("No hay entradas para eliminar");
                  break;
              }
              
              System.out.println("Indica el numero de entrada a eliminar");
              int borrarEntrada = tc.nextInt();
              tc.nextLine();
              
              if (borrarEntrada== clase.numeroEntrada){
                  //SE RESTA DE LOS INGRESOS
                  totalIngresos-= clase.precioFinal;
                  //SE RESTA DE LAS ENTRADAS VENDIDAS
                  ventaTotalEntradas=0;
                  entradaVIP=entradaPlatea=entradaGeneral=0;
                  
                  //REINICIA LAS VARIABLES DE INSTANCIA
                  clase.numeroEntrada =0;
                  clase.ubicacion = "";
                  clase.dctoEstudiante = false;
                  clase.dctoTerceraEdad = false;
                  clase.precioFinal=0;
                    
              System.out.println("Entrada Eliminada");
              } else{
                  System.out.println("No se encuentra el numero de entradas");
             } break;
              
         //FIN DE ELIMINAR
         
          case 5:
              System.out.println("Saliendo del sistema");
              break;
              
          default: 
              System.out.println("Opcion no valida");
        
      } //FIN DEL SWITCH DE OPCIONES MENU
      
     }while(opcion!=5);//FIN DEL DO WHILE
         
      
      tc.close();
     }//CLASE MAIN
    
} //FIN DE LA CLASE PRINCIPAL
