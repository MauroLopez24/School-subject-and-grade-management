package vistas.swing;

import controlador.Controlador;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import vista.interfaces.IListaAlumnos;

public class ListaAlumnos extends javax.swing.JFrame implements IListaAlumnos{

    public ListaAlumnos() {
        initComponents();
    }
    
    @Override
    public void ejecutar() {
        this.setVisible(true);
    }

    @Override
    public void setControlador(Controlador control) {
    this.menuItemAgregarAlumno.setActionCommand(IListaAlumnos.BTN_NUEVO_ALUMNO);
    this.menuItemAgregarAlumno.addActionListener(control);
    
    this.menuItemCargarParcial1.setActionCommand(IListaAlumnos.BTN_CARGAR_PARCIAL1);
    this.menuItemCargarParcial1.addActionListener(control);
    
    this.menuItemCargarParcial2.setActionCommand(IListaAlumnos.BTN_CARGAR_PARCIAL2);
    this.menuItemCargarParcial2.addActionListener(control);
    
    this.menuItemCargarParcial3.setActionCommand(IListaAlumnos.BTN_CARGAR_PARCIAL3);
    this.menuItemCargarParcial3.addActionListener(control);
}

    @Override
    public void cargarDatosAlfabetico(ArrayList alumnos) {
        DefaultTableModel tabla = new DefaultTableModel();
        tabla.addColumn("id");
        tabla.addColumn("Apellido");
        tabla.addColumn("Nombre");
        tabla.addColumn("Promedio");
        tabla.addColumn("Nota Final 1");
        tabla.addColumn("Nota Final 2");
        tabla.addColumn("Nota Final 3");
        tabla.addColumn("Estado"); 
    
        if (alumnos != null) {
            for (int i = 0; i < alumnos.size(); i++) {
                Object[] fila = (Object[]) alumnos.get(i);
                tabla.addRow(fila);
            }
        }
    
        this.tblAlfa.setModel(tabla);
    }

@Override
    public void cargarDatosMerito(ArrayList alumnos) {
        DefaultTableModel tabla = new DefaultTableModel();
        tabla.addColumn("id");
        tabla.addColumn("Apellido");
        tabla.addColumn("Nombre");
        tabla.addColumn("Promedio");
        tabla.addColumn("Nota Final 1");
        tabla.addColumn("Nota Final 2");
        tabla.addColumn("Nota Final 3");
        tabla.addColumn("Estado");
    
        if (alumnos != null) {
            for (int i = 0; i < alumnos.size(); i++) {
                Object[] fila = (Object[]) alumnos.get(i);
                tabla.addRow(fila);
            }
        }
    
        this.tblMerito.setModel(tabla);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMerito = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblAlfa = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        menuItemCargarParcial1 = new javax.swing.JMenuItem();
        menuItemCargarParcial2 = new javax.swing.JMenuItem();
        menuItemCargarParcial3 = new javax.swing.JMenuItem();
        menuItemAgregarAlumno = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Orden alfabético");

        tblMerito.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "Nombre", "Apellido", "Promedio", "Nota Final 1", "Nota Final 2", "Nota Final 3", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblMerito);

        jLabel2.setText("Orden por mérito");

        tblAlfa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "Nombre", "Apellido", "Promedio", "Nota Final 1", "Nota Final 2", "Nota Final 3", "Estado"
            }
        ));
        jScrollPane2.setViewportView(tblAlfa);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(69, 69, 69))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(85, 85, 85))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 657, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 657, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        jMenu1.setText("Opciones");

        menuItemCargarParcial1.setText("cargar parcial 1");
        jMenu1.add(menuItemCargarParcial1);

        menuItemCargarParcial2.setText("cargar parcial 2");
        jMenu1.add(menuItemCargarParcial2);

        menuItemCargarParcial3.setText("cargar parcial 3");
        jMenu1.add(menuItemCargarParcial3);

        menuItemAgregarAlumno.setText("Agregar nuevo alumno");
        jMenu1.add(menuItemAgregarAlumno);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ListaAlumnos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ListaAlumnos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ListaAlumnos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ListaAlumnos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ListaAlumnos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JMenuItem menuItemAgregarAlumno;
    private javax.swing.JMenuItem menuItemCargarParcial1;
    private javax.swing.JMenuItem menuItemCargarParcial2;
    private javax.swing.JMenuItem menuItemCargarParcial3;
    private javax.swing.JTable tblAlfa;
    private javax.swing.JTable tblMerito;
    // End of variables declaration//GEN-END:variables

}
