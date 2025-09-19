package GB;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.awt.event.ActionEvent;
import java.util.List;      
import java.util.ArrayList;
import java.util.Map;

public class V1 extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JLabel lblNewLabel;
    private JTextField txtCP;
    private JButton btnAP;
    private JScrollPane scrollPane;
    private JTextArea txtA;
    
    private int numB = 10000001;
    private JLabel lblIngreseCantidadDe;
    private JTextField txtCant;
    private JButton btnGB;

    
    private JLabel lblUsuario;

    
    public V1(String usuario) {
        this(); 
        lblUsuario.setText(usuario);
    }

   
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                V1 frame = new V1("Modo prueba");
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

 
    public V1() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        lblNewLabel = new JLabel("Ingrese Codigo de Producto:");
        lblNewLabel.setFont(new Font("Yu Gothic", Font.BOLD, 10));
        lblNewLabel.setBounds(10, 40, 201, 13);
        contentPane.add(lblNewLabel);
        
        txtCP = new JTextField();
        txtCP.setBounds(180, 37, 96, 19);
        contentPane.add(txtCP);
        txtCP.setColumns(10);
        
        btnAP = new JButton("Agregar a Carrito");
        btnAP.addActionListener(this);
        btnAP.setBounds(300, 36, 150, 21);
        contentPane.add(btnAP);
        
        scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 120, 560, 200);
        contentPane.add(scrollPane);
        
        txtA = new JTextArea();
        scrollPane.setViewportView(txtA);
        
        lblIngreseCantidadDe = new JLabel("Ingrese Cantidad de Producto:");
        lblIngreseCantidadDe.setFont(new Font("Yu Gothic", Font.BOLD, 10));
        lblIngreseCantidadDe.setBounds(10, 70, 201, 13);
        contentPane.add(lblIngreseCantidadDe);
        
        txtCant = new JTextField();
        txtCant.setBounds(180, 67, 96, 19);
        contentPane.add(txtCant);
        txtCant.setColumns(10);
        
        btnGB = new JButton("Generar Boleta");
        btnGB.addActionListener(this);
        btnGB.setBounds(300, 66, 150, 21);
        contentPane.add(btnGB);

        lblUsuario = new JLabel("Usuario no definido");
        lblUsuario.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblUsuario.setBounds(10, 10, 400, 20);
        contentPane.add(lblUsuario);
        
        btnModificarLista = new JButton("Modificar Lista");
        btnModificarLista.addActionListener(this);
        btnModificarLista.setBounds(456, 33, 130, 53);
        contentPane.add(btnModificarLista);

      
    }

    public void actionPerformed(ActionEvent e) {
    	if (e.getSource() == btnModificarLista) {
    		do_btnModificarLista_actionPerformed(e);
    	}
        if (e.getSource() == btnGB) {
            do_btnGB_actionPerformed(e);
        }
        if (e.getSource() == btnAP) {
            do_btnAP_actionPerformed(e);
        }
    }
    protected void do_btnAP_actionPerformed(ActionEvent e) {
    	 try {
    	        int cod = Integer.parseInt(txtCP.getText()); 
    	        double cant = Double.parseDouble(txtCant.getText());  

    	        AP(cod, cant);  
    	        txtA.setText("");  
    	    } catch (NumberFormatException ex) {
    	        JOptionPane.showMessageDialog(this, "Por favor ingrese datos válidos.");
    	    }
        
    }
    Productos ps = new Productos();
    private JButton btnModificarLista;
     private void AP(int cod,double cant) {
    	 Boleta prod = ps.Devolver(cod);  
    	    if (prod != null) {
    	        ProdB pdb = new ProdB(prod, cant);  
    	        ps.Ac(pdb);  
    	    } else {
    	        JOptionPane.showMessageDialog(this, "No existe el Código");  
    	    }
     }
     private void listar() {
    	 double total = 0;
    	    txtA.append("==================================================================\n");
    	    txtA.append("Numero de Boleta: " + numB + "\n");
    	    txtA.append("==================================================================\n");

    	    for (ProdB prb : ps.LlamarCar()) {
    	        txtA.append("Código: " + prb.getBl().getCod() + " | Producto: " + prb.getBl().getProd() +
    	                    " | Cantidad: " + prb.getCant() + " | Precio: $" + prb.getBl().getPrecio() +
    	                    " | Subtotal: $" + prb.total() + "\n");
    	        total += prb.total();
    	    }

    	    txtA.append("Total: $" + total + "\n");
    	    numB++;  
    	    ps.limpiarC();
         
     }

    protected void do_btnGB_actionPerformed(ActionEvent e) {
        listar();
    }
	protected void do_btnModificarLista_actionPerformed(ActionEvent e) {
		new V3().setVisible(true);
	}
}

