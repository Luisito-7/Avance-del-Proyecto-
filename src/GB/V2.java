package GB;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class V2 extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    
    // 🔹 Panel principal donde se colocan los componentes
    private JPanel contentPane;
    
    // 🔹 Botones para elegir tipo de usuario
    private JButton txtAdmin;
    private JButton txtEmpleado;
    
    // 🔹 Etiquetas de texto en la interfaz
    private JLabel lblNewLabel;
    private JLabel lblNewLabel_1;
    private JLabel lblFechaHora; // Muestra fecha y hora en tiempo real

    // ==========================================================
    // 📌 Constructor de la ventana principal (Interfaz V2)
    // ==========================================================
    public V2() {
        // Configuración de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 382, 243);
        
        // Panel principal
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Botón Administrador
        txtAdmin = new JButton("ADMINISTRADOR");
        txtAdmin.addActionListener(this);
        txtAdmin.setBounds(23, 107, 124, 46);
        contentPane.add(txtAdmin);

        // Botón Empleado
        txtEmpleado = new JButton("EMPLEADO");
        txtEmpleado.addActionListener(this);
        txtEmpleado.setBounds(205, 107, 135, 46);
        contentPane.add(txtEmpleado);

        // Título principal
        lblNewLabel = new JLabel("BODEGA DEL PUEBLO");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNewLabel.setBounds(85, 10, 255, 46);
        contentPane.add(lblNewLabel);

        // Subtítulo
        lblNewLabel_1 = new JLabel("INICIAR SESIÓN:");
        lblNewLabel_1.setBounds(10, 68, 96, 13);
        contentPane.add(lblNewLabel_1);

        // Etiqueta para mostrar fecha y hora en tiempo real
        lblFechaHora = new JLabel();
        lblFechaHora.setFont(new Font("Tahoma", Font.ITALIC, 12));
        lblFechaHora.setBounds(10, 180, 300, 20); 
        contentPane.add(lblFechaHora);

        // Timer que actualiza la hora cada segundo
        Timer timer = new Timer(1000, e -> {
            LocalDateTime ahora = LocalDateTime.now();
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            lblFechaHora.setText("Fecha y hora: " + ahora.format(formato));
        });
        timer.start();
    }

    // ==========================================================
    // 📌 Evento cuando se presionan botones (ADMIN / EMPLEADO)
    // ==========================================================
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == txtAdmin) {
            // 👉 Si el usuario presiona ADMINISTRADOR
            mostrarLoginAdmin();
        } else if (source == txtEmpleado) {
            // 👉 Si el usuario presiona EMPLEADO
            mostrarLoginEmpleado();
        }
    }

    // ==========================================================
    // 📌 Ventana de Login para Administrador
    // ==========================================================
    private void mostrarLoginAdmin() {
        JTextField txtUsuario = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        Object[] campos = {
            "Usuario:", txtUsuario,
            "Contraseña:", txtPass
        };

        // Login sin ícono de interrogación
        int opcion = JOptionPane.showConfirmDialog(
            this, campos, "Login Administrador", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (opcion == JOptionPane.OK_OPTION) {
            String usuario = txtUsuario.getText();
            String pass = new String(txtPass.getPassword());

            if (!usuario.isEmpty() && !pass.isEmpty()) {
                guardarRegistro("Administrador", usuario);
                JOptionPane.showMessageDialog(this, "Registro exitoso como Administrador");

                // Abrir ventana V1
                new V1("Administrador: " + usuario).setVisible(true);
                dispose(); // Cierra esta ventana (V2)
            } else {
                JOptionPane.showMessageDialog(this, "Complete todos los campos");
            }
        }
    }

    // ==========================================================
    // 📌 Ventana de Registro para Empleado
    // ==========================================================
    private void mostrarLoginEmpleado() {
        JTextField txtDni = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtApellidos = new JTextField();
        JTextField txtCargo = new JTextField();
        Object[] campos = {
            "DNI:", txtDni,
            "Nombre:", txtNombre,
            "Apellidos:", txtApellidos,
            "Cargo:", txtCargo
        };

       
        int opcion = JOptionPane.showConfirmDialog(
            this, campos, "Registro Empleado", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );

        if (opcion == JOptionPane.OK_OPTION) {
            String dni = txtDni.getText();
            String nombre = txtNombre.getText();
            String apellidos = txtApellidos.getText();
            String cargo = txtCargo.getText();

            if (!dni.isEmpty() && !nombre.isEmpty() && !apellidos.isEmpty() && !cargo.isEmpty()) {
                String datosEmpleado = nombre + " " + apellidos + " (" + cargo + ")";
                guardarRegistro("Empleado", dni + " - " + datosEmpleado);
                JOptionPane.showMessageDialog(this, "Registro exitoso como Empleado");

                // Abrir ventana V1
                new V1("Empleado: " + datosEmpleado).setVisible(true);
                dispose(); // Cierra esta ventana (V2)
            } else {
                JOptionPane.showMessageDialog(this, "Complete todos los campos");
            }
        }
    }

    // ==========================================================
    // 📌 Guardar registros en archivo con fecha y hora
    // ==========================================================
    private void guardarRegistro(String tipo, String datos) {
        try (FileWriter writer = new FileWriter("registros.txt", true)) {
            LocalDateTime ahora = LocalDateTime.now();
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String fechaHora = ahora.format(formato);

            writer.write("[" + fechaHora + "] " + tipo + ": " + datos + "\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar registro: " + e.getMessage());
        }
    }

    // ==========================================================
    // 📌 Método principal para ejecutar la aplicación
    // ==========================================================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new V2().setVisible(true);
        });
    }
}

