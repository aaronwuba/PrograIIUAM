/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Veterinaria.gui;

import Veterinaria.dao.VeterinarioDAO;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import veterinaria.Veterinario;

/**
 *
 * @author Wuba
 */
public class FrmVeterinarios extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmVeterinarios.class.getName());
    private int filaSeleccionada = -1;
    private final VeterinarioDAO veterinarioDAO = new VeterinarioDAO();
    private java.util.ArrayList<Veterinario> veterinariosActuales = new java.util.ArrayList<>();
    private String codigoOriginal = null;

    /**
     * Creates new form FrmVeterinarios
     */
    public FrmVeterinarios() {
        initComponents();
        setLocationRelativeTo(null);
        configurarTabla();
        cargarTabla();
        limpiarFormulario();
    }

    private void configurarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"Codigo", "Nombre", "Especialidad"}, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tblVeterinarios.setModel(modelo);
        tblVeterinarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblVeterinarios.setAutoCreateRowSorter(false);
    }

    private void cargarTabla() {
        veterinariosActuales = veterinarioDAO.listar();
        DefaultTableModel modelo = (DefaultTableModel) tblVeterinarios.getModel();
        modelo.setRowCount(0);

        for (Veterinario v : veterinariosActuales) {
            modelo.addRow(new Object[]{v.getCodigo(), v.getNombre(), v.getEspecialidad()});
        }
        filaSeleccionada = -1;
        codigoOriginal = null;
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtEspecialidad.setText("");
        tblVeterinarios.clearSelection();
        filaSeleccionada = -1;
        codigoOriginal = null;
        txtCodigo.requestFocus();
    }

    private boolean validarCampos() {
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese el codigo del veterinario.");
            txtCodigo.requestFocus();
            return false;
        }

        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese el nombre del veterinario.");
            txtNombre.requestFocus();
            return false;
        }

        if (txtEspecialidad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Ingrese la especialidad del veterinario.");
            txtEspecialidad.requestFocus();
            return false;
        }

        return true;
    }

    private Veterinario obtenerDesdeControles() {
        return new Veterinario(
                txtCodigo.getText().trim(),
                txtNombre.getText().trim(),
                txtEspecialidad.getText().trim());
    }

    private void seleccionarVeterinario() {
        int f = tblVeterinarios.getSelectedRow();
        if (f < 0) {
            return;
        }
        filaSeleccionada = tblVeterinarios.convertRowIndexToModel(f);
        Veterinario v = veterinariosActuales.get(filaSeleccionada);
        codigoOriginal = v.getCodigo();
        txtCodigo.setText(v.getCodigo());
        txtNombre.setText(v.getNombre());
        txtEspecialidad.setText(v.getEspecialidad());
    }

    private void guardarVeterinario() {
        if (!validarCampos()) {
            return;
        }
        if (veterinarioDAO.insertar(obtenerDesdeControles())) {
            cargarTabla();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo guardar; revise la consola/BD.");
        }
    }

    private void actualizarVeterinario() {
        if (codigoOriginal == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un veterinario.");
            return;
        }
        if (!validarCampos()) {
            return;
        }
        if (veterinarioDAO.actualizar(codigoOriginal, obtenerDesdeControles())) {
            cargarTabla();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar.");
        }
    }

    private void eliminarVeterinario() {
        if (codigoOriginal == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un veterinario.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "¿Eliminar veterinario?",
                "Confirmación", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        if (veterinarioDAO.eliminar(codigoOriginal)) {
            cargarTabla();
            limpiarFormulario();
        } else {
            JOptionPane.showMessageDialog(this, "No se puede eliminar: podría tener consultas asociadas.");
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblVeterinarios = new javax.swing.JLabel();
        lblLogo = new javax.swing.JLabel();
        pnlDatosVeterinario = new javax.swing.JPanel();
        lblNombre = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        lblEspecialidad = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtEspecialidad = new javax.swing.JTextField();
        pnlAcciones = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        pnlListado = new javax.swing.JScrollPane();
        tblVeterinarios = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("VeterinariaUAM - Veterinarios");
        setResizable(false);

        pnlEncabezado.setPreferredSize(new java.awt.Dimension(850, 200));

        lblTitulo.setFont(new java.awt.Font("Arial", 1, 22)); // NOI18N
        lblTitulo.setText("Sistema Veterinaria UAM");

        lblVeterinarios.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        lblVeterinarios.setText("Veterinarios");

        lblLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/image.png"))); // NOI18N

        javax.swing.GroupLayout pnlEncabezadoLayout = new javax.swing.GroupLayout(pnlEncabezado);
        pnlEncabezado.setLayout(pnlEncabezadoLayout);
        pnlEncabezadoLayout.setHorizontalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblLogo)
                .addGroup(pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(lblTitulo))
                    .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                        .addGap(140, 140, 140)
                        .addComponent(lblVeterinarios)))
                .addContainerGap(338, Short.MAX_VALUE))
        );
        pnlEncabezadoLayout.setVerticalGroup(
            pnlEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEncabezadoLayout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblVeterinarios)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEncabezadoLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlDatosVeterinario.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de Cliente"));

        lblNombre.setText("Nombre: ");

        lblCodigo.setText("Codigo:");

        lblEspecialidad.setText("Especialidad:");

        txtCodigo.setPreferredSize(new java.awt.Dimension(260, 28));

        txtNombre.setPreferredSize(new java.awt.Dimension(420, 28));

        txtEspecialidad.setPreferredSize(new java.awt.Dimension(260, 28));

        javax.swing.GroupLayout pnlDatosVeterinarioLayout = new javax.swing.GroupLayout(pnlDatosVeterinario);
        pnlDatosVeterinario.setLayout(pnlDatosVeterinarioLayout);
        pnlDatosVeterinarioLayout.setHorizontalGroup(
            pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosVeterinarioLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEspecialidad)
                    .addComponent(lblNombre)
                    .addComponent(lblCodigo))
                .addGap(18, 18, 18)
                .addGroup(pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(264, Short.MAX_VALUE))
        );
        pnlDatosVeterinarioLayout.setVerticalGroup(
            pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDatosVeterinarioLayout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(pnlDatosVeterinarioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEspecialidad)
                    .addComponent(txtEspecialidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/guardar.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnGuardar.setPreferredSize(new java.awt.Dimension(125, 23));
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/nuevo.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnNuevo.setPreferredSize(new java.awt.Dimension(125, 23));
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);

        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/actualizar.png"))); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnActualizar.setPreferredSize(new java.awt.Dimension(125, 23));
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/eliminar.png"))); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnEliminar.setPreferredSize(new java.awt.Dimension(125, 23));
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/limpiar.png"))); // NOI18N
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnLimpiar.setPreferredSize(new java.awt.Dimension(125, 23));
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        btnCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Veterinaria/gui/iconos/iconosgui/cerrar.png"))); // NOI18N
        btnCerrar.setText("Cerrar");
        btnCerrar.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnCerrar.setPreferredSize(new java.awt.Dimension(125, 23));
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);

        javax.swing.GroupLayout pnlAccionesLayout = new javax.swing.GroupLayout(pnlAcciones);
        pnlAcciones.setLayout(pnlAccionesLayout);
        pnlAccionesLayout.setHorizontalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );
        pnlAccionesLayout.setVerticalGroup(
            pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAccionesLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlAccionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        tblVeterinarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblVeterinarios.setPreferredSize(new java.awt.Dimension(850, 250));
        tblVeterinarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblVeterinariosMouseClicked(evt);
            }
        });
        pnlListado.setViewportView(tblVeterinarios);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlDatosVeterinario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlListado, javax.swing.GroupLayout.PREFERRED_SIZE, 834, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 825, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlDatosVeterinario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlAcciones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlListado, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pnlDatosVeterinario.getAccessibleContext().setAccessibleName("Datos de Veterinario");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
//        if (!validarCampos()) {
//            return;
//        }
//        Veterinario nuevo = obtenerDesdeControles();
//
//        for (Veterinario c : DatosAplicacion.VETERINARIOS.obtenerTodos()) {
//            if (c.getCodigo().equals(nuevo.getCodigo())) {
//                JOptionPane.showMessageDialog(this, "Ya existe un veterinario con esa identificacion");
//                return;
//            }
//
//        }
//
//        DatosAplicacion.VETERINARIOS.agregar(nuevo);
//        cargarTabla();
//        limpiarFormulario();
//        JOptionPane.showMessageDialog(this, "Veterinario Guardado");
guardarVeterinario();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
//        if (filaSeleccionada < 0) {
//            JOptionPane.showMessageDialog(this, "Seleccione un veterinario de la tabla");
//            return;
//        }
//
//        if (!validarCampos()) {
//            return;
//        }
//
//        Veterinario actual = DatosAplicacion.VETERINARIOS.obtener(filaSeleccionada);
//
//        if (actual == null) {
//            cargarTabla();
//            limpiarFormulario();
//            return;
//        }
//
//        String nuevoId = txtCodigo.getText().trim();
//        for (Veterinario otro : DatosAplicacion.VETERINARIOS.obtenerTodos()) {
//            if (otro != actual && otro.getCodigo().equals(nuevoId)) {
//                JOptionPane.showMessageDialog(this, "La identificacion ya pertenece a otro veterinario.");
//                return;
//            }
//        }
//
//        actual.setCodigo(nuevoId);
//        actual.setNombre(txtNombre.getText().trim());
//        actual.setEspecialidad(txtEspecialidad.getText().trim());
//
//        cargarTabla();
//        limpiarFormulario();
//
//        JOptionPane.showMessageDialog(this, "Veterinario actualizado.");
actualizarVeterinario();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
//        if (filaSeleccionada < 0) {
//            JOptionPane.showMessageDialog(this, "Seleccione un veterinario de la tabla");
//            return;
//        }
//
//        Veterinario actual = DatosAplicacion.VETERINARIOS.obtener(filaSeleccionada);
//
//        for (Consulta consulta : DatosAplicacion.CONSULTAS.obtenerTodos()) {
//            if (consulta.getVeterinario()== actual) {
//                JOptionPane.showMessageDialog(this, "No se puede eliminar: tiene mascotas asociadas.");
//                return;
//            }
//        }
//
//        int respuesta = JOptionPane.showConfirmDialog(this, "Eliminar el veterinario seleccionado?", "Confirmacion",
//                JOptionPane.YES_NO_OPTION);
//        if (respuesta != JOptionPane.YES_OPTION) {
//            return;
//        }
//
//        DatosAplicacion.VETERINARIOS.eliminar(filaSeleccionada);
//        cargarTabla();
//        limpiarFormulario();
eliminarVeterinario();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void tblVeterinariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblVeterinariosMouseClicked
//        int vista = tblVeterinarios.getSelectedRow();
//        if (vista < 0) {
//            return;
//        }
//
//        int filaSeleccionada = tblVeterinarios.convertRowIndexToModel(vista);
//
//        Veterinario elegido = DatosAplicacion.VETERINARIOS.obtener(filaSeleccionada);
//
//        if (elegido == null) {
//            return;
//        }
//
//        txtCodigo.setText(elegido.getCodigo());
//        txtNombre.setText(elegido.getNombre());
//        txtEspecialidad.setText(elegido.getEspecialidad());
seleccionarVeterinario();
    }//GEN-LAST:event_tblVeterinariosMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmVeterinarios().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblEspecialidad;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVeterinarios;
    private javax.swing.JPanel pnlAcciones;
    private javax.swing.JPanel pnlDatosVeterinario;
    private javax.swing.JPanel pnlEncabezado;
    private javax.swing.JScrollPane pnlListado;
    private javax.swing.JTable tblVeterinarios;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtEspecialidad;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
