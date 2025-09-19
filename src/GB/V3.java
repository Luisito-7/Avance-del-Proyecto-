package GB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class V3 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtCod;
	private JTextField txtNom;
	private JTextField txtPr;
	private JTextField txtCANT;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JButton btnNewButton;
	private JButton btnEliminar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					V3 frame = new V3();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public V3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 400, 248);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtCod = new JTextField();
		txtCod.setBounds(65, 10, 96, 19);
		contentPane.add(txtCod);
		txtCod.setColumns(10);
		
		txtNom = new JTextField();
		txtNom.setColumns(10);
		txtNom.setBounds(65, 79, 96, 19);
		contentPane.add(txtNom);
		
		txtPr = new JTextField();
		txtPr.setColumns(10);
		txtPr.setBounds(263, 10, 96, 19);
		contentPane.add(txtPr);
		
		txtCANT = new JTextField();
		txtCANT.setColumns(10);
		txtCANT.setBounds(263, 79, 96, 19);
		contentPane.add(txtCANT);
		
		lblNewLabel = new JLabel("Cod:");
		lblNewLabel.setBounds(10, 13, 45, 13);
		contentPane.add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Nombre");
		lblNewLabel_1.setBounds(10, 82, 45, 13);
		contentPane.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("Precio");
		lblNewLabel_2.setBounds(208, 13, 45, 13);
		contentPane.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Cantidad");
		lblNewLabel_3.setBounds(208, 82, 45, 13);
		contentPane.add(lblNewLabel_3);
		
		btnNewButton = new JButton("Agregar");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(70, 135, 128, 32);
		contentPane.add(btnNewButton);
		
		btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(this);
		btnEliminar.setBounds(208, 135, 128, 32);
		contentPane.add(btnEliminar);
		
		btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(this);
		btnModificar.setBounds(139, 169, 128, 32);
		contentPane.add(btnModificar);

	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnModificar) {
			do_btnModificar_actionPerformed(e);
		}
		if (e.getSource() == btnEliminar) {
			do_btnEliminar_actionPerformed(e);
		}
		if (e.getSource() == btnNewButton) {
			do_btnNewButton_actionPerformed(e);
		}
	}
	Productos prd=new Productos();
	private JButton btnModificar;
	protected void do_btnNewButton_actionPerformed(ActionEvent e) {
		try {
            int cod = Integer.parseInt(txtCod.getText()); 
            String nom = txtNom.getText();  
            double prec = Double.parseDouble(txtPr.getText());  
            double cant = Double.parseDouble(txtCANT.getText());  

            
            Boleta nuevo= new Boleta(cod, nom, prec, cant);
            prd.Add(nuevo);
            JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");
            dispose();  
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error en los datos ingresados. Asegúrese de que los campos sean correctos.");
        }
	}
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		try {
            int cod = Integer.parseInt(txtCod.getText());  
            Boleta x = prd.Buscar(cod); 
            if (x != null) {
                prd.Eliminar(x); 
                JOptionPane.showMessageDialog(this, "Producto eliminado.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No existe el Código.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese un código válido.");
        }
	}
	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		try {
	        int cod = Integer.parseInt(txtCod.getText());
	        Boleta prod = prd.Buscar(cod); 

	        if (prod != null) {
	            txtNom.setText(prod.getProd());
	            txtPr.setText(String.valueOf(prod.getPrecio()));
	            txtCANT.setText(String.valueOf(prod.getCant()));


	            int confirm = JOptionPane.showConfirmDialog(this, "¿Desea modificar este producto?", "Confirmar Modificación", JOptionPane.YES_NO_OPTION);
	            if (confirm == JOptionPane.YES_OPTION) {
	                String nom = txtNom.getText();
	                double prec = Double.parseDouble(txtPr.getText());
	                double cant = Double.parseDouble(txtCANT.getText());
	                if (nom.isEmpty() || prec <= 0 || cant <= 0) {
	                    JOptionPane.showMessageDialog(this, "Por favor ingrese valores válidos.");
	                    return;
	                }
	                prod.setProd(nom);
	                prod.setPrecio(prec);
	                prod.setCant(cant);
	                prd.Eliminar(prod);  
	                prd.Add(prod);  

	                JOptionPane.showMessageDialog(this, "Producto modificado correctamente.");
	                dispose();  
	            }
	        } else {
	            JOptionPane.showMessageDialog(this, "Producto no encontrado.");
	        }
	    } catch (NumberFormatException ex) {
	        JOptionPane.showMessageDialog(this, "Por favor ingrese un código válido.");
	    }
	}
}
