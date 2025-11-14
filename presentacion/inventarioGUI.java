import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class inventarioGUI extends JFrame {
    private ArrayList<Producto> inventario;
    private DefaultListModel<String> modeloLista;
    private JList<String> listaProductos;
    private JTextField campoNombre;
    private JTextField campoStock;

    public inventarioGUI() {
        inventario = new ArrayList<>();
        modeloLista = new DefaultListModel<>();

        setTitle("Inventario del Almacén");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        add(panel);

        JPanel panelSuperior = new JPanel(new GridLayout(2, 2, 5, 5));
        panelSuperior.add(new JLabel("Nombre del producto:"));
        campoNombre = new JTextField();
        panelSuperior.add(campoNombre);
        panelSuperior.add(new JLabel("Stock inicial:"));
        campoStock = new JTextField();
        panelSuperior.add(campoStock);
        panel.add(panelSuperior, BorderLayout.NORTH);

        listaProductos = new JList<>(modeloLista);
        panel.add(new JScrollPane(listaProductos), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnSalir = new JButton("Salir");
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnSalir);
        panel.add(panelBotones, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> agregarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void agregarProducto() {
        String nombre = campoNombre.getText();
        String textoStock = campoStock.getText();

        if (nombre.isEmpty() || textoStock.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.");
            return;
        }

        try {
            int stock = Integer.parseInt(textoStock);
            Producto nuevo = new Producto(nombre, stock);
            inventario.add(nuevo);
            modeloLista.addElement(nuevo.toString());
            campoNombre.setText("");
            campoStock.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El stock debe ser un número válido.");
        }
    }

    private void eliminarProducto() {
        int index = listaProductos.getSelectedIndex();
        if (index != -1) {
            inventario.remove(index);
            modeloLista.remove(index);
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un producto para eliminar.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new inventarioGUI().setVisible(true));
    }
}

// Clase Producto
class Producto {
    private String nombre;
    private int stock;

    public Producto(String nombre, int stock) {
        this.nombre = nombre;
        this.stock = stock;
    }

    @Override
    public String toString() {
        return nombre + " - Stock: " + stock;
    }
}