//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Sofia" , 3.5 , 3.9 , 4.5);
        e1.mostrarInformacion();

        System.out.println("El promedio es: " + e1.calcularPromedio());

        System.out.println(e1.estaAprovado(3.0));
        Estudiante e2 = new Estudiante("Laura");
        e2.asignarNotas(4.5, 2.9, 1.5);
        System.out.println("El promedio es: " + e2.calcularPromedio());

        // Calcular Promedio
        System.out.println(e2.estaAprovado(3.0));












    }
}