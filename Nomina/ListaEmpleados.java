package Nomina;

import java.util.Vector;

public class ListaEmpleados {
    public Vector<Empleado> lista;
    public double totalNomina = 0;

    public ListaEmpleados() {
        lista = new Vector<>();
    }

    public void agregarEmpleado(Empleado a) {
        lista.add(a);
    }

    public double calcularTotalNomina() {
        double total = 0;
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            total = total + e.calcularNomina();
        }
        totalNomina = total;
        return totalNomina;
    }

    public String[][] obtenerMatriz() {
        String[][] datos = new String[lista.size()][3];
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            datos[i][0] = e.getNombre();
            datos[i][1] = e.getApellidos();
            datos[i][2] = Double.toString(e.calcularNomina());
        }
        return datos;
    }

    public String convertirTexto() {
        String texto = "";
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            texto = texto
                    + "Nombre = " + e.getNombre() + "\n"
                    + "Apellidos = " + e.getApellidos() + "\n"
                    + "Cargo = " + e.getCargo() + "\n"
                    + "Género = " + e.getGenero() + "\n"
                    + "Salario = $" + e.getSalarioDia() + "\n"
                    + "Días trabajados = " + e.getDiasTrabajados() + "\n"
                    + "Otros ingresos = $" + e.getOtrosIngresos() + "\n"
                    + "Pagos salud = $" + e.getPagosSalud() + "\n"
                    + "Aportes pensiones = $" + e.getAportePensiones() + "\n"
                    + "---------\n";
        }
        texto = texto + "Total nómina = $" + String.format("%.2f", calcularTotalNomina());
        return texto;
    }
}