import accidentes.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static void lanzarMenu(){
        System.out.println("------Ingrese la opción--------");
        System.out.println("1. Ingresar Carro");
        System.out.println("2. Ingresar Marca");
        System.out.println("3. Ingresar Dueño");
        System.out.println("4. Ingresar Incidente");
        System.out.println("5. Ingresar Comentario");
        System.out.println("6. Listar Marcas");
        System.out.println("7. Listar  Carros");
        System.out.println("8. Listar Dueños");
        System.out.println("9. Mostrar marca más vendida");
        System.out.println("10. Mostrar marca con más incidente");
        System.out.println("11. Mostrar país más común y cuantos autos tiene");
        System.out.println("12. Mostrar incidentes por cada dueño");
        System.out.println("0. Salir");
    }

    public static void main(String[] args) {
        ArrayList<Carro> carros = new ArrayList<>();
        ArrayList<Dueno> duenos = new ArrayList<>();
        ArrayList<Marca> marcas = new ArrayList<>();
        ArrayList<Comentario> comentarioos = new ArrayList<>();
        ArrayList<Incidente> incidentes = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        System.out.println("******Bienvenido******");
        lanzarMenu();
        opcion = Integer.parseInt(sc.nextLine());
        boolean salir = false;
        while (!salir) {
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la placa del auto: ");
                    String placa = sc.nextLine();
                    System.out.println("Ingrese el modelo del auto: ");
                    String modelo = sc.nextLine();
                    System.out.println("Ingrese el año de lanzamiento: ");
                    int anioLanzamiento = Integer.parseInt(sc.nextLine());
                    Carro Caarro = new Carro(placa, modelo, anioLanzamiento);

                    System.out.println("Seleccione el ID de la marca para este carro:");
                    for (int i = 0; i < marcas.size(); i++) {
                        System.out.println(marcas.get(i).getId() + " - " + marcas.get(i).getNombre());
                    }
                    long idMarca = Long.parseLong(sc.nextLine());
                    for (int i = 0; i < marcas.size(); i++) {
                        if (marcas.get(i).getId() == idMarca) {
                            Caarro.setMarca(marcas.get(i));
                            break;
                        }
                    }
                    System.out.println("Seleccione la cédula del dueño:");
                    for (int i = 0; i < duenos.size(); i++) {
                        System.out.println(duenos.get(i).getCedula() + " - " + duenos.get(i).getNombre());
                    }
                    long cedulaDueno = Long.parseLong(sc.nextLine());
                    for (int i = 0; i < duenos.size(); i++) {
                        if (duenos.get(i).getCedula() == cedulaDueno) {
                            Caarro.vincularDueno(duenos.get(i));
                            break;
                        }
                    }
                    carros.add(Caarro);
                    break;

                case 2:
                    System.out.println("Ingrese el id de la marca: ");
                    long id = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese el nombre de la marca: ");
                    String nombre = sc.nextLine();
                    System.out.println("Ingrese el pais de origen: ");
                    String pais = sc.nextLine();
                    Marca Maarca = new Marca(id, nombre, pais);
                    marcas.add(Maarca);
                    break;
                case 3:
                    System.out.println("Ingrese la cedula del dueño: ");
                    long cedula = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese el nombre del dueño(SOLO NOMBREEE): ");
                    String nombre2 = sc.nextLine();
                    System.out.println("Ingrese el apellido del dueño: ");
                    String apellido = sc.nextLine();
                    System.out.println("Ingrese el teléfono: ");
                    String telefono = sc.nextLine();
                    Dueno Duueno = new Dueno(cedula, nombre2, apellido, telefono);
                    duenos.add(Duueno);
                    break;
                case 4:
                    System.out.println("Ingrese el codigo del incidente: ");
                    long codigo = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese el tipo de incidente: ");
                    String tipoIncidente = sc.nextLine();
                    System.out.println("Ingrese la fecha del incidente: ");
                    String fechaIncidente = sc.nextLine();
                    System.out.println("Ingrese el teléfono: ");
                    String telefono2 = sc.nextLine();
                    Incidente Iincidente = new Incidente(codigo, tipoIncidente, fechaIncidente, telefono2);
                    System.out.println("Seleccione la cédula del dueño:");
                    for (int i=0; i<duenos.size(); i++) {
                        System.out.println(duenos.get(i).getCedula() + " - " + duenos.get(i).getNombre());
                    }
                    long cedulaD = Long.parseLong(sc.nextLine());
                    for (int i=0; i<duenos.size(); i++) {
                        if (duenos.get(i).getCedula() == cedulaD) {
                            Iincidente.setDueno(duenos.get(i));
                            duenos.get(i).agregarIncidente(Iincidente);
                            break;
                        }
                    }
                    System.out.println("Seleccione la placa del carro involucrado:");
                    for (int i=0; i<carros.size(); i++) {
                        System.out.println(carros.get(i).getPlaca() + " - " + duenos.get(i).getNombre());
                    }
                    String placaCarro = sc.nextLine();
                    for (int  i=0; i<carros.size(); i++) {
                        if (carros.get(i).getPlaca().equals(placaCarro)) {
                            Iincidente.setCarro(carros.get(i));
                            break;
                        }
                    }
                    incidentes.add(Iincidente);
                    break;
                case 5:
                    System.out.println("Ingrese el id del comentario: ");
                    long id2 = Long.parseLong(sc.nextLine());
                    System.out.println("Ingrese la descripción del comentario: ");
                    String descripcion = sc.nextLine();
                    System.out.println("Ingrese la fecha del comentario: ");
                    String fechaComentario = sc.nextLine();
                    Comentario Coomentario = new Comentario(id2, descripcion, fechaComentario);
                    comentarioos.add(Coomentario);
                    break;
                case 6:
                    for(int i=0; i<marcas.size(); i++){
                            System.out.println(marcas.get(i).getId() + " - " + marcas.get(i).getNombre());
                    }
                    break;
                case 7:
                    for(int i=0; i<carros.size(); i++){
                        System.out.println(carros.get(i).getPlaca() + " - " + carros.get(i).getModelo());
                    }
                    break;
                case 8:
                    for(int i=0; i<duenos.size(); i++){
                        System.out.println(duenos.get(i).getCedula() + " - " + duenos.get(i).getNombre() + " - " + duenos.get(i).getApellido());
                    }
                    break;
                case 9:
                    if(marcas.isEmpty() || carros.isEmpty()){
                        System.out.println("No hay marcas o carros registrados. ");
                        break;
                    }
                    int maxVendidos = 0;
                    String marcaMasVendida = marcas.get(maxVendidos).getNombre();
                    for(int j=0; j<marcas.size(); j++){
                        if(marcas.get(j).getCarros().size()>maxVendidos){
                            marcaMasVendida = marcas.get(j).getNombre();
                            maxVendidos=marcas.get(j).getCarros().size();

                        }
                    }

                    System.out.println("La marca más vendida es: " + marcaMasVendida + " con " + maxVendidos + " autos.");
                    break;
                case 10:
                    if (incidentes.isEmpty()) {
                        System.out.println("No hay incidentes registrados.");
                        break;
                    }
                    String marcaMasIncidentes = "";
                    int maxIncidentes = 0;
                    for (int i=0; i<marcas.size(); i++) {
                        int contador = 0;
                        for (int j=0; j<incidentes.size(); j++) {
                            if (incidentes.get(j).getCarro() != null && incidentes.get(j).getCarro().getMarca() != null) {
                                if(incidentes.get(j).getCarro().getMarca().equals(marcas.get(i))) {
                                    contador++;
                                }
                            }
                        }
                        if (contador > maxIncidentes) {
                            maxIncidentes = contador;
                            marcaMasIncidentes = marcas.get(i).getNombre();
                        }
                    }

                    System.out.println("La marca con más incidentes es: " + marcaMasIncidentes + " con " + maxIncidentes + " incidentes.");
                    break;

                case 11:
                    if(marcas.isEmpty() || carros.isEmpty()){
                        System.out.println("No hay marcas o carros registrados. ");
                        break;
                    }
                    String paisMasComun = "";
                    int maxAutosPais = 0;
                    for(int i=0; i<marcas.size(); i++){
                        int contador = 0;
                        for(int j=0; j<carros.size(); j++){
                            if(carros.get(j).getMarca().equals(marcas.get(i))){
                                contador++;
                            }
                        }
                        if(contador > maxAutosPais){
                            maxAutosPais = contador;
                            paisMasComun = marcas.get(i).getPais();
                        }
                    }

                    System.out.println("El país más común es: " + paisMasComun + " con " + maxAutosPais + " autos.");
                    break;
                case 12:
                    for (int i = 0; i < duenos.size(); i++) {
                        System.out.println("Dueño: " + duenos.get(i).getNombre() + " " + duenos.get(i).getApellido());
                        System.out.println("Incidentes:");
                        System.out.println(duenos.get(i).mostrarIncidentes());
                    }
                    break;
                case 0:
                    salir = true;
                    System.out.println("Sesión cerrada. Feliz día");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opcion no valida, ingrese otra opción");
                    break;
            }
            lanzarMenu();
            opcion = Integer.parseInt(sc.nextLine());
        }
    }
}
