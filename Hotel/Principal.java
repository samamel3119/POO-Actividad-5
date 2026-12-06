package Hotel;

public class Principal {
    public static void main(String[] args) {
        VentanaPrincipal miVentanaPrincipal;
        Hotel hotel = new Hotel();
        miVentanaPrincipal = new VentanaPrincipal(hotel);
        miVentanaPrincipal.setVisible(true);
    }
}