
import javax.swing.*;
import javax.swing.UIManager;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class InterfazPersona extends JFrame {
    private ArrayList<Persona> listaPersonas;
    private JTextField txtCedula, txtNombre, txtEstatura, txtEdad;
    private JTextArea areaResultados;
    private JRadioButton rbEstatura, rbEdad, rbBurbuja, rbMergeSort;
    private JButton btnAgregar, btnOrdenar, btnLimpiar;
    
    public InterfazPersona() {
        listaPersonas = new ArrayList<>();
        initComponents();
        setupLayout();
        setupEvents();
    }
    
    private void initComponents() {
        setTitle("Ordenamiento de Personas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        
        // Campos de texto
        txtCedula = new JTextField(15);
        txtNombre = new JTextField(15);
        txtEstatura = new JTextField(15);
        txtEdad = new JTextField(15);
        
        // Área de resultados
        areaResultados = new JTextArea(15, 40);
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        // Radio buttons para criterio de ordenamiento
        rbEstatura = new JRadioButton("Estatura", true);
        rbEdad = new JRadioButton("Edad");
        ButtonGroup grupoCriterio = new ButtonGroup();
        grupoCriterio.add(rbEstatura);
        grupoCriterio.add(rbEdad);
        
        // Radio buttons para método de ordenamiento
        rbBurbuja = new JRadioButton("Burbuja", true);
        rbMergeSort = new JRadioButton("Merge Sort");
        ButtonGroup grupoMetodo = new ButtonGroup();
        grupoMetodo.add(rbBurbuja);
        grupoMetodo.add(rbMergeSort);
        
        // Botones
        btnAgregar = new JButton("Agregar Persona");
        btnOrdenar = new JButton("Ordenar");
        btnLimpiar = new JButton("Limpiar");
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel superior para entrada de datos
        JPanel panelEntrada = new JPanel(new GridBagLayout());
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Datos de la Persona"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panelEntrada.add(new JLabel("Cédula:"), gbc);
        gbc.gridx = 1;
        panelEntrada.add(txtCedula, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panelEntrada.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        panelEntrada.add(txtNombre, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panelEntrada.add(new JLabel("Estatura (m):"), gbc);
        gbc.gridx = 1;
        panelEntrada.add(txtEstatura, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panelEntrada.add(new JLabel("Edad:"), gbc);
        gbc.gridx = 1;
        panelEntrada.add(txtEdad, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panelEntrada.add(btnAgregar, gbc);
        
        // Panel de opciones
        JPanel panelOpciones = new JPanel(new GridBagLayout());
        panelOpciones.setBorder(BorderFactory.createTitledBorder("Opciones de Ordenamiento"));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panelOpciones.add(new JLabel("Ordenar por:"), gbc);
        gbc.gridx = 1;
        panelOpciones.add(rbEstatura, gbc);
        gbc.gridx = 2;
        panelOpciones.add(rbEdad, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panelOpciones.add(new JLabel("Método:"), gbc);
        gbc.gridx = 1;
        panelOpciones.add(rbBurbuja, gbc);
        gbc.gridx = 2;
        panelOpciones.add(rbMergeSort, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panelOpciones.add(btnOrdenar, gbc);
        gbc.gridx = 2; gbc.gridwidth = 1;
        panelOpciones.add(btnLimpiar, gbc);
        
        // Panel superior combinado
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.add(panelEntrada, BorderLayout.WEST);
        panelSuperior.add(panelOpciones, BorderLayout.EAST);
        
        // Panel de resultados
        JPanel panelResultados = new JPanel(new BorderLayout());
        panelResultados.setBorder(BorderFactory.createTitledBorder("Resultados"));
        panelResultados.add(new JScrollPane(areaResultados), BorderLayout.CENTER);
        
        add(panelSuperior, BorderLayout.NORTH);
        add(panelResultados, BorderLayout.CENTER);
    }
    
    private void setupEvents() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarPersona();
            }
        });
        
        btnOrdenar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPersonas();
            }
        });
        
        btnLimpiar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatos();
            }
        });
    }
    
    private void agregarPersona() {
        try {
            String cedula = txtCedula.getText().trim();
            String nombre = txtNombre.getText().trim();
            String estaturaStr = txtEstatura.getText().trim();
            String edadStr = txtEdad.getText().trim();
            
            if (cedula.isEmpty() || nombre.isEmpty() || estaturaStr.isEmpty() || edadStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double estatura = Double.parseDouble(estaturaStr);
            int edad = Integer.parseInt(edadStr);
            
            if (estatura <= 0 || edad <= 0) {
                JOptionPane.showMessageDialog(this, "La estatura y edad deben ser valores positivos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Persona persona = new Persona(cedula, nombre, estatura, edad);
            listaPersonas.add(persona);
            
            // Limpiar campos
            txtCedula.setText("");
            txtNombre.setText("");
            txtEstatura.setText("");
            txtEdad.setText("");
            
            // Mostrar lista actualizada
            mostrarPersonas();
            
            JOptionPane.showMessageDialog(this, "Persona agregada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Error en el formato de los números", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void ordenarPersonas() {
        if (listaPersonas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay personas para ordenar", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Convertir ArrayList a array
        Persona[] personas = listaPersonas.toArray(new Persona[0]);
        
        // Determinar método y criterio de ordenamiento
        if (rbBurbuja.isSelected()) {
            if (rbEstatura.isSelected()) {
                Ordenamiento.burbujaEstatura(personas);
                areaResultados.append("\n--- Ordenado por ESTATURA (Burbuja) ---\n");
            } else {
                Ordenamiento.burbujaEdad(personas);
                areaResultados.append("\n--- Ordenado por EDAD (Burbuja) ---\n");
            }
        } else {
            if (rbEstatura.isSelected()) {
                Ordenamiento.mergesortEstatura(personas);
                areaResultados.append("\n--- Ordenado por ESTATURA (Merge Sort) ---\n");
            } else {
                Ordenamiento.mergesortEdad(personas);
                areaResultados.append("\n--- Ordenado por EDAD (Merge Sort) ---\n");
            }
        }
        
        // Actualizar la lista con el array ordenado
        listaPersonas.clear();
        for (Persona persona : personas) {
            listaPersonas.add(persona);
        }
        
        // Mostrar resultados ordenados
        for (int i = 0; i < personas.length; i++) {
            areaResultados.append((i + 1) + ". " + personas[i].toString() + "\n");
        }
        areaResultados.append("\n");
    }
    
    private void mostrarPersonas() {
        areaResultados.setText("");
        areaResultados.append("=== LISTA DE PERSONAS ===\n");
        for (int i = 0; i < listaPersonas.size(); i++) {
            areaResultados.append((i + 1) + ". " + listaPersonas.get(i).toString() + "\n");
        }
        areaResultados.append("\n");
    }
    
    private void limpiarDatos() {
        listaPersonas.clear();
        areaResultados.setText("");
        txtCedula.setText("");
        txtNombre.setText("");
        txtEstatura.setText("");
        txtEdad.setText("");
        JOptionPane.showMessageDialog(this, "Datos limpiados", "Información", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new InterfazPersona().setVisible(true);
            }
        });
    }
}