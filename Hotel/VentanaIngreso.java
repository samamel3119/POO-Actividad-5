package Hotel;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class VentanaIngreso extends JFrame implements ActionListener {
    private Container contenedor;
    private JLabel habitacion;
    private JButton aceptar, cancelar;
    private JLabel nombre, apellidos, documentoIdentidad;
    private JLabel huesped;
    private JTextField campoNombre, campoApellidos, campoDocumentoIdentidad;
    private JLabel fechaIngreso;
    private JTextField campoFechaIngreso;
    private int numeroHabitacionReservada;
    private Hotel hotel;
    private Habitacion habitacionReservada;

    public VentanaIngreso(Hotel hotel, int numeroHabitacionReservada) {
        this.hotel = hotel;
        this.numeroHabitacionReservada = numeroHabitacionReservada;
        inicio();
        setTitle("Ingreso");
        setSize(290, 250);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(3, 3, 3, 3);

        habitacion = new JLabel();
        habitacion.setText("Habitación: " + numeroHabitacionReservada);
        c.gridx = 0;
        c.gridy = 0;
        contenedor.add(habitacion, c);

        fechaIngreso = new JLabel();
        fechaIngreso.setText("Fecha (aaaa-mm-dd):");
        c.gridx = 0;
        c.gridy = 1;
        contenedor.add(fechaIngreso, c);

        campoFechaIngreso = new JTextField();
        c.gridx = 1;
        c.gridy = 1;
        contenedor.add(campoFechaIngreso, c);

        huesped = new JLabel();
        huesped.setText("Huesped");
        c.gridx = 0;
        c.gridy = 2;
        contenedor.add(huesped, c);

        nombre = new JLabel();
        nombre.setText("Nombre: ");
        c.gridx = 0;
        c.gridy = 3;
        contenedor.add(nombre, c);

        campoNombre = new JTextField();
        c.gridx = 1;
        c.gridy = 3;
        contenedor.add(campoNombre, c);

        apellidos = new JLabel();
        apellidos.setText("Apellidos: ");
        c.gridx = 0;
        c.gridy = 4;
        contenedor.add(apellidos, c);

        campoApellidos = new JTextField();
        c.gridx = 1;
        c.gridy = 4;
        contenedor.add(campoApellidos, c);

        documentoIdentidad = new JLabel();
        documentoIdentidad.setText("Doc. Identidad: ");
        c.gridx = 0;
        c.gridy = 5;
        contenedor.add(documentoIdentidad, c);

        campoDocumentoIdentidad = new JTextField();
        c.gridx = 1;
        c.gridy = 5;
        contenedor.add(campoDocumentoIdentidad, c);

        aceptar = new JButton("Aceptar");
        c.gridx = 0;
        c.gridy = 6;
        contenedor.add(aceptar, c);
        aceptar.addActionListener(this);

        cancelar = new JButton("Cancelar");
        c.gridx = 1;
        c.gridy = 6;
        contenedor.add(cancelar, c);
        cancelar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == aceptar) {
            int posicion = -1;
            for (int i = 0; i < hotel.listaHabitaciones.size(); i++) {
                Habitacion hab = (Habitacion) hotel.listaHabitaciones.elementAt(i);
                if (hab.getNumeroHabitacion() == this.numeroHabitacionReservada) {
                    try {
                        posicion = i;
                        String nom = campoNombre.getText().trim();
                        String ape = campoApellidos.getText().trim();
                        String docTexto = campoDocumentoIdentidad.getText().trim();
                        String fechaIngresada = campoFechaIngreso.getText().trim();

                        if (nom.isEmpty() || ape.isEmpty() || docTexto.isEmpty() || fechaIngresada.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    this,
                                    "Todos los campos son obligatorios",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                            return;
                        }

                        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd");
                        Date fecha = formatoFecha.parse(fechaIngresada);
                        Huesped nuevoHuesped = new Huesped(nom, ape, Integer.parseInt(docTexto));
                        nuevoHuesped.setFechaIngreso(fecha);
                        hab.setHuesped(nuevoHuesped);
                        hab.setDisponible(false);
                        habitacionReservada = hab;
                        hotel.listaHabitaciones.set(posicion, hab);
                        JOptionPane.showMessageDialog(
                                this,
                                "El huésped ha sido registrado",
                                "Mensaje",
                                JOptionPane.INFORMATION_MESSAGE,
                                null
                        );
                        setVisible(false);
                        break;
                    } catch (ParseException e) {
                        JOptionPane.showMessageDialog(
                                this,
                                "La fecha no está en el formato solicitado",
                                "Mensaje",
                                JOptionPane.ERROR_MESSAGE
                        );
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(
                                this,
                                "Campo nulo o error en formato de numero",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
            }
        }
        if (evento.getSource() == cancelar) {
            setVisible(false);
        }
    }
}