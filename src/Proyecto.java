
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.util.TimerTask;
import javax.swing.JColorChooser;
import javax.swing.JPanel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;



public class Proyecto extends javax.swing.JFrame {
//============================================================================================
//                                                     INICIO PARAMETROS
//============================================================================================
    private int step =0;
    private java.util.Timer temporizador;
    private final int delay = 1000;
    int x = 500, y = 300, ancho = 100, alto = 100, giro = 0; // giro para la rotacion
    double sx = 0.0, sy = 0.0; // sesgado
    private Color Color1 = Color.BLACK;
    private Color Color2 = Color.BLACK;
    float n1 = 0, n2 = 0, n3 = 0, n4 = 0;
    int v = 10;
    String estado = "f";



//============================================================================================
//                                                     FIN PARAMETROS
//============================================================================================
    public Proyecto() {
        this.setContentPane(new Graficas());
        initComponents();
        // Configuración del sesgado en el eje X
        jsesx.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int ses = (int) jsesx.getValue();
                sx = (double) ses / 100;
                repaint(); // Redibuja el componente para reflejar el nuevo sesgado
            }     
        });
        
        // Configuración del sesgado en el eje Y
        jsesy.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int ses = (int) jsesy.getValue();
                sy = (double) ses / 100;
                repaint(); // Redibuja el componente para reflejar el nuevo sesgado
            }
        });
        
        // Configuración de la rotación
        jrotate.addChangeListener(new ChangeListener(){
            @Override
            public void stateChanged(ChangeEvent e) {
                giro = (int) jrotate.getValue();
                repaint(); // Redibuja el componente para reflejar la nueva rotación
            }
        });
        JPCOLORCHOSER.setVisible(false);
        botones(false, false, false, false);
         VJB1.setVisible(false);
        VJB2.setVisible(false);
         jPanel5.setVisible(false);
         jpgrafica.setVisible(false);
//        botones(false, false, false, false);
//        JL1.setVisible(false);
//        jPanel1.setVisible(false);
//        jButton1.setVisible(false);
//        jButton2.setVisible(false);
//        jButton6.setVisible(false);
//        B1.setVisible(true);
//        B2.setVisible(true);
//        B3.setVisible(true);
//        B4.setVisible(true);
//     
//        startTimer();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        B1 = new javax.swing.JButton();
        B2 = new javax.swing.JButton();
        B3 = new javax.swing.JButton();
        JT1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        VJB1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        VJB2 = new javax.swing.JButton();
        JT2 = new javax.swing.JLabel();
        JPCOLORCHOSER = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        JT3 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        JP2 = new javax.swing.JPanel();
        B4 = new javax.swing.JButton();
        BB2 = new javax.swing.JButton();
        BB3 = new javax.swing.JButton();
        BB4 = new javax.swing.JButton();
        TB1 = new javax.swing.JButton();
        TB3 = new javax.swing.JButton();
        TB4 = new javax.swing.JButton();
        TB2 = new javax.swing.JButton();
        TB5 = new javax.swing.JButton();
        TB6 = new javax.swing.JButton();
        jrotate = new javax.swing.JSpinner();
        JL1 = new javax.swing.JLabel();
        jsesx = new javax.swing.JSpinner();
        jsesy = new javax.swing.JSpinner();
        jpgrafica = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(153, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(100, 650));

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        B1.setBackground(new java.awt.Color(204, 0, 0));
        B1.setFont(new java.awt.Font("Book Antiqua", 2, 14)); // NOI18N
        B1.setForeground(new java.awt.Color(0, 0, 0));
        B1.setText("P1");
        B1.setBorder(null);
        B1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B1ActionPerformed(evt);
            }
        });

        B2.setBackground(new java.awt.Color(204, 0, 0));
        B2.setFont(new java.awt.Font("Book Antiqua", 2, 14)); // NOI18N
        B2.setForeground(new java.awt.Color(0, 0, 0));
        B2.setText("P2");
        B2.setBorder(null);
        B2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B2ActionPerformed(evt);
            }
        });

        B3.setBackground(new java.awt.Color(204, 0, 0));
        B3.setFont(new java.awt.Font("Book Antiqua", 2, 14)); // NOI18N
        B3.setForeground(new java.awt.Color(0, 0, 0));
        B3.setText("P3");
        B3.setBorder(null);
        B3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(B1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(B2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(B3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(B1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(B2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(B3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        JT1.setBackground(new java.awt.Color(102, 102, 102));
        JT1.setFont(new java.awt.Font("Bahnschrift", 2, 18)); // NOI18N
        JT1.setForeground(new java.awt.Color(102, 102, 102));
        JT1.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        JT1.setText("...");
        JT1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));

        VJB1.setBackground(new java.awt.Color(102, 102, 102));
        VJB1.setText("...");
        VJB1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VJB1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(VJB1, javax.swing.GroupLayout.DEFAULT_SIZE, 46, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(VJB1))
        );

        jPanel4.setBackground(new java.awt.Color(51, 51, 51));

        VJB2.setBackground(new java.awt.Color(102, 102, 102));
        VJB2.setText("...");
        VJB2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VJB2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(VJB2, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(VJB2))
        );

        JT2.setBackground(new java.awt.Color(102, 102, 102));
        JT2.setFont(new java.awt.Font("Bahnschrift", 2, 12)); // NOI18N
        JT2.setForeground(new java.awt.Color(102, 102, 102));
        JT2.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        JT2.setText("...");
        JT2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        JPCOLORCHOSER.setBackground(new java.awt.Color(255, 51, 51));

        jButton1.setText("Color 1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Color 2");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jPanel6.setBackground(new java.awt.Color(51, 51, 51));

        jButton4.setFont(new java.awt.Font("Zilla Slab", 2, 12)); // NOI18N
        jButton4.setText("H");
        jButton4.setBorder(null);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Zilla Slab", 2, 12)); // NOI18N
        jButton3.setText("V");
        jButton3.setBorder(null);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Zilla Slab", 2, 12)); // NOI18N
        jButton5.setText("C");
        jButton5.setBorder(null);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jButton4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jButton5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton6.setText("OK");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        JT3.setHorizontalAlignment(javax.swing.SwingConstants.TRAILING);
        JT3.setText("...");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 27, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 23, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 27, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 23, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout JPCOLORCHOSERLayout = new javax.swing.GroupLayout(JPCOLORCHOSER);
        JPCOLORCHOSER.setLayout(JPCOLORCHOSERLayout);
        JPCOLORCHOSERLayout.setHorizontalGroup(
            JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JPCOLORCHOSERLayout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JPCOLORCHOSERLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jButton6))
                    .addGroup(JPCOLORCHOSERLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(JT3, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        JPCOLORCHOSERLayout.setVerticalGroup(
            JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPCOLORCHOSERLayout.createSequentialGroup()
                .addGroup(JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(JPCOLORCHOSERLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(JPCOLORCHOSERLayout.createSequentialGroup()
                                .addGroup(JPCOLORCHOSERLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jButton1)
                                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(10, 10, 10)
                                .addComponent(jButton2))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JPCOLORCHOSERLayout.createSequentialGroup()
                        .addComponent(JT3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton6)))
                .addContainerGap(10, Short.MAX_VALUE))
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel5.setBackground(new java.awt.Color(0, 0, 0));
        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        JP2.setBackground(new java.awt.Color(51, 51, 51));
        JP2.setPreferredSize(new java.awt.Dimension(62, 650));

        B4.setBackground(new java.awt.Color(51, 51, 51));
        B4.setFont(new java.awt.Font("Bahnschrift", 0, 8)); // NOI18N
        B4.setForeground(new java.awt.Color(255, 255, 255));
        B4.setText("T");
        B4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                B4ActionPerformed(evt);
            }
        });

        BB2.setBackground(new java.awt.Color(51, 51, 51));
        BB2.setFont(new java.awt.Font("Bahnschrift", 0, 8)); // NOI18N
        BB2.setForeground(new java.awt.Color(255, 255, 255));
        BB2.setText("D");
        BB2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BB2ActionPerformed(evt);
            }
        });

        BB3.setBackground(new java.awt.Color(51, 51, 51));
        BB3.setFont(new java.awt.Font("Bahnschrift", 0, 8)); // NOI18N
        BB3.setForeground(new java.awt.Color(255, 255, 255));
        BB3.setText("R");
        BB3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BB3ActionPerformed(evt);
            }
        });

        BB4.setBackground(new java.awt.Color(51, 51, 51));
        BB4.setFont(new java.awt.Font("Bahnschrift", 0, 8)); // NOI18N
        BB4.setForeground(new java.awt.Color(255, 255, 255));
        BB4.setText("S");
        BB4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BB4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout JP2Layout = new javax.swing.GroupLayout(JP2);
        JP2.setLayout(JP2Layout);
        JP2Layout.setHorizontalGroup(
            JP2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JP2Layout.createSequentialGroup()
                .addComponent(B4, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BB2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BB3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BB4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        JP2Layout.setVerticalGroup(
            JP2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JP2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(JP2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(B4)
                    .addComponent(BB2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BB3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BB4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        TB1.setBackground(new java.awt.Color(51, 51, 51));
        TB1.setFont(new java.awt.Font("Lucida Console", 0, 8)); // NOI18N
        TB1.setForeground(new java.awt.Color(255, 255, 255));
        TB1.setText("▲");
        TB1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TB1ActionPerformed(evt);
            }
        });

        TB3.setBackground(new java.awt.Color(51, 51, 51));
        TB3.setFont(new java.awt.Font("Lucida Console", 0, 8)); // NOI18N
        TB3.setForeground(new java.awt.Color(255, 255, 255));
        TB3.setText("◄");
        TB3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TB3ActionPerformed(evt);
            }
        });

        TB4.setBackground(new java.awt.Color(51, 51, 51));
        TB4.setFont(new java.awt.Font("Lucida Console", 0, 8)); // NOI18N
        TB4.setForeground(new java.awt.Color(255, 255, 255));
        TB4.setText("►");
        TB4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TB4ActionPerformed(evt);
            }
        });

        TB2.setBackground(new java.awt.Color(51, 51, 51));
        TB2.setFont(new java.awt.Font("Lucida Console", 0, 8)); // NOI18N
        TB2.setForeground(new java.awt.Color(255, 255, 255));
        TB2.setText("▼");
        TB2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TB2ActionPerformed(evt);
            }
        });

        TB5.setBackground(new java.awt.Color(51, 51, 51));
        TB5.setFont(new java.awt.Font("Bahnschrift", 1, 10)); // NOI18N
        TB5.setForeground(new java.awt.Color(255, 255, 255));
        TB5.setText("+");
        TB5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        TB5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TB5ActionPerformed(evt);
            }
        });

        TB6.setBackground(new java.awt.Color(51, 51, 51));
        TB6.setFont(new java.awt.Font("Bahnschrift", 1, 10)); // NOI18N
        TB6.setForeground(new java.awt.Color(255, 255, 255));
        TB6.setText("-");
        TB6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102)));
        TB6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TB6ActionPerformed(evt);
            }
        });

        jrotate.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JL1.setBackground(new java.awt.Color(102, 102, 102));
        JL1.setFont(new java.awt.Font("Bahnschrift", 2, 10)); // NOI18N
        JL1.setForeground(new java.awt.Color(255, 255, 255));
        JL1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JL1.setText("...");
        JL1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        jsesx.setFont(new java.awt.Font("Bahnschrift", 0, 10)); // NOI18N
        jsesx.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        jsesy.setFont(new java.awt.Font("Bahnschrift", 0, 10)); // NOI18N
        jsesy.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(JP2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addComponent(TB5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jrotate, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(TB6, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jsesx, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jsesy, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(TB3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(TB4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(JL1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(TB1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(TB2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(JL1)
                .addGap(9, 9, 9)
                .addComponent(JP2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(TB1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TB3)
                    .addComponent(TB4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TB2)
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jsesx, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jsesy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TB5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TB6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jrotate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jpgrafica.setBackground(new java.awt.Color(255, 255, 153));
        jpgrafica.setPreferredSize(new java.awt.Dimension(450, 350));

        javax.swing.GroupLayout jpgraficaLayout = new javax.swing.GroupLayout(jpgrafica);
        jpgrafica.setLayout(jpgraficaLayout);
        jpgraficaLayout.setHorizontalGroup(
            jpgraficaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jpgraficaLayout.setVerticalGroup(
            jpgraficaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 327, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jpgrafica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JPCOLORCHOSER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 275, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(JT2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(JT1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jpgrafica, javax.swing.GroupLayout.DEFAULT_SIZE, 327, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(JPCOLORCHOSER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(JT2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JT1)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void B1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B1ActionPerformed
        JT1.setText("PRIMER PARCIAL");
        botones(false, false, false, false);
        VJB2.setVisible(false);
        jPanel5.setVisible(false);
        VJB1.setVisible(true);
        VJB2.setVisible(false);
        VJB1.setText("DRAWLINE");
        JT2.setText("");
        jpgrafica.setVisible(false);
        
          
    }//GEN-LAST:event_B1ActionPerformed

    private void B2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B2ActionPerformed
        JT1.setText("SEGUNDO PARCIAL");
        VJB1.setVisible(true);
        VJB2.setVisible(true);
        botones(false, false, false, false);
        jPanel5.setVisible(false);
       JT2.setText("");
        VJB1.setText("FIGURA");
        VJB2.setText("DIBUJO");
        jpgrafica.setVisible(false);
    }//GEN-LAST:event_B2ActionPerformed

    private void B3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B3ActionPerformed
        JT1.setText("TERCER PARCIAL");
          VJB1.setVisible(true);
        VJB2.setVisible(true);
        botones(false, false, false, false);
        jPanel5.setVisible(false);
       JT2.setText("");
        VJB1.setText("GRAFICA");
        VJB2.setText("DIBUJO 3D");
        jpgrafica.setVisible(true);
    }//GEN-LAST:event_B3ActionPerformed

    private void VJB1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VJB1ActionPerformed
   if(JT1.getText().equals("PRIMER PARCIAL")){
    JT2.setText("DRAWLINE");
    step = 0; // Reiniciar el paso
    tiempo(); // Iniciar el temporizador nuevamente
//         repaint();
       
   }
   if(JT1.getText().equals("SEGUNDO PARCIAL")){
        JT2.setText("FIGURA");
        botones(false, false, false, false);
        jPanel5.setVisible(true);

       
   }
   if(JT1.getText().equals("TERCER PARCIAL")){
       JT2.setText("GRAFICA");
         repaint();
       
   }
        
       
        
        
       
        
        
        
        
    }//GEN-LAST:event_VJB1ActionPerformed

    private void VJB2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VJB2ActionPerformed
        if(JT1.getText().equals("PRIMER PARCIAL")){
       
            
        } 
        if(JT1.getText().equals("SEGUNDO PARCIAL")){
            
            botones(false , false, false, false);
            JT2.setText("DIBUJO");
            jPanel5.setVisible(false);
        repaint();
            
        } 
        if(JT1.getText().equals("TERCER PARCIAL")){
        JT2.setText("FIGURA 3D");
        repaint();
            
        } 
    }//GEN-LAST:event_VJB2ActionPerformed

    private void B4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_B4ActionPerformed
        letrero("TRASLACION");
        botones(true, false, false, false);
        repaint();
    }//GEN-LAST:event_B4ActionPerformed

    private void BB2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BB2ActionPerformed

        botones(false, true, false, false);
        JT3.setText("HORIZONTAL");
        letrero("DEGRADADO");

    }//GEN-LAST:event_BB2ActionPerformed

    private void BB4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BB4ActionPerformed
        // TODO add your handling code here:
        repaint();
        JL1.setText("SESGADO");
        botones(false, false, false, true);
    }//GEN-LAST:event_BB4ActionPerformed

    private void BB3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BB3ActionPerformed
        // TODO add your handling code here:
        repaint();
        JL1.setText("ROTACION");
        botones(false, false, true, false);

    }//GEN-LAST:event_BB3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // SELECCIONAR COLOR 1
        Color1=Color.BLACK;

        Color1 = JColorChooser.showDialog(this, "SELECIONA UN COLOR", Color1);
        if(Color1== null){
            Color1 = Color.WHITE;
            this.Color1=Color1;
        }
        jPanel7.setBackground(Color1);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // SELECCIONAR COLOR 1
        Color2=Color.BLACK;

        Color2 = JColorChooser.showDialog(this, "SELECCIONA UN COLOR", Color2);
        if(Color2== null){
            Color2 = Color.WHITE;
            this.Color2=Color2;
        }
        jPanel8.setBackground(Color2);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        JT3.setText("HORIZONTAL");
        estado="f";
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        JT3.setText("VERTICAL");
        estado="f";
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        JT3.setText("CIRCULAR");
        estado="v";
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        JPCOLORCHOSER.setVisible(false);
        if(JT3.getText().equals("HORIZONTAL")){
            n3=0;
            n4=10;
            repaint();
        }
        if(JT3.getText().equals("VERTICAL")){
            n3=10;
            n4=0;
            repaint();
        }
        if(JT3.getText().equals("CIRCULAR")){

            repaint();
        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void TB2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TB2ActionPerformed
        //abajo
        y+=v;
        repaint();

    }//GEN-LAST:event_TB2ActionPerformed

    private void TB3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TB3ActionPerformed
        // izquierda
        x-=v;
        repaint();
    }//GEN-LAST:event_TB3ActionPerformed

    private void TB1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TB1ActionPerformed
        //arriba

        y-=v;
        repaint();
    }//GEN-LAST:event_TB1ActionPerformed

    private void TB4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TB4ActionPerformed
        //derecha
        x+=v;
        repaint();
    }//GEN-LAST:event_TB4ActionPerformed

    private void TB5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TB5ActionPerformed
        //mas rapido
        v+=5;
    }//GEN-LAST:event_TB5ActionPerformed

    private void TB6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TB6ActionPerformed
        //mas preciso
        v-=5;
    }//GEN-LAST:event_TB6ActionPerformed
//============================================================================================
//                                                     INICIO METODOS PROPIOS
//============================================================================================
//Metodo Paint figuras a traves de lineas

public void botones(boolean  t, boolean d,  boolean r, boolean s){
        TB1.setVisible(t);
        TB2.setVisible(t);
        TB3.setVisible(t);
        TB4.setVisible(t);
        TB5.setVisible(t);
        TB6.setVisible(t);
        JPCOLORCHOSER.setVisible(d);
        jrotate.setVisible(r);
        jsesx.setVisible(s);
        jsesy.setVisible(s);
}
 public void letrero(String a) {
        JL1.setVisible(true);
        JL1.setText(a);
    }  
       
       
  public void tiempo() {
    if (temporizador != null) {
        temporizador.cancel();
    }
    temporizador = new java.util.Timer();
    step = 0;

    TimerTask tarea = new TimerTask() {
        @Override
        public void run() {
            step++;
            repaint();

            if (step >= 20) {
                temporizador.cancel();
            }
        }
    };

    temporizador.schedule(tarea, delay, delay);
}

        
      
 
    public class Graficas extends JPanel {
    @Override
    public void paint (Graphics g){
    
    
    super.paint(g);
    Graphics2D g2d = (Graphics2D) g;
    g2d.setColor(Color1);
    g2d.setStroke(new BasicStroke(4.0f));
    g2d.fillRect(0, 0, 0, 0);
    //LINEAL
    if(JT1.getText().equals("PRIMER PARCIAL")){
   
        
        
        
     if(step==1){
    g.drawString("Bienvenido al primer parcial", 350, 100);  
    g.drawString("En este primer parcial, haremos un breve repaso para ti, programador, para ", 350, 140);
    g.drawString("asegurarnos de que no olvides las bases de la graficación. Empezaremos por", 350, 170);
    g.drawString(" lo más básico.", 350, 200);
    
     }
    if(step==2){
    g.drawString("1. Linea (drawline)", 180, 100);
    g.drawLine(100, 100, 200, 200);
    g.drawString("El método drawLine en Java se utiliza", 100, 235);
    g.drawString("para dibujar una línea recta entre dos", 100, 250);
    g.drawString("puntos en la pantalla. Forma parte de", 100, 265);
    g.drawString("la clase Graphics.", 100, 280);
    }
    if(step==3){
    //2 Luego hacer esto despues de 20 segundos
    
    g.drawString("Adentro del metodo paint escribimos", 100, 305);
         g.drawString("g.drawLine(x1, y1, x2, y2)", 100, 320);
    g.drawString("0", 80, 345);
    g.drawLine(100, 345, 280, 345);
    g.drawString("EJE X", 260, 360);
    g.drawString("1000", 290, 345);
    g.drawLine(100, 345, 100, 470);
    g.drawString("EJE Y", 105, 480);
    g.drawString("1000", 70, 490);
   
     }
    if(step==4){
     g.drawString("Un punto se  define  por  sus  coordenadas ", 100, 500);
    g.drawString("(x1, y1). Para trazar una línea, necesitamos ", 100, 515);
    g.drawString("dos puntos, representados por las  coorde- ", 100, 530);
    g.drawString("nadas (x1, y1) y (x2, y2).Estas coordenadas", 100, 545);
    g.drawString(" nos permiten trazar la línea.", 100, 560);
     }
     if(step==5){
     g.drawString("Un punto se  define  por  sus  coordenadas ", 100, 500);
    g.drawString("(x1, y1). Para trazar una línea, necesitamos ", 100, 515);
      
    g.drawString("dos puntos, representados por las  coorde- ", 100, 530);
    g.drawString("nadas (x1, y1) y (x2, y2).Estas coordenadas", 100, 545);
    g.drawString(" nos permiten trazar la línea.", 100, 560);
         
         g.setColor(Color.RED);
    g.drawString(" (x1, y1)", 100, 600);
    g.drawLine(100, 630, 110, 630);
    g.drawString(" (x2, y2)", 280, 600);
    g.drawLine(300, 630, 310, 630);
    g.setColor(Color.BLACK);
    g.drawLine(110, 630, 300, 630);
    }
    
   if(step==6){
        g.drawString("Sabiendo hacer lineas podemos trazar figuras con ellas...", 350, 240);
        g.drawString("Triangulos", 350, 270);
     g.drawLine(360, 290, 360, 390);
     g.drawLine(360, 390, 460, 390);
     g.drawLine(460, 390, 360, 290);
    g.drawString("Cuadrados", 550, 270);
     g.drawLine(560, 290, 560, 390);
     g.drawLine(560, 390, 660, 390);
     g.drawLine(660, 390, 660, 290);
     g.drawLine(660, 290, 560, 290);
    g.drawString("Pentagonos", 750, 270);
     g.drawLine(810, 290, 760, 330);
     g.drawLine(760, 330, 780, 390);
     g.drawLine(780, 390, 840, 390);
     g.drawLine(840, 390, 860, 330);
     g.drawLine(860, 330, 810, 290);
    
    
   
     }
    if(step==7){
        
        g.drawString("Sabiendo hacer lineas podemos trazar figuras con ellas...", 350, 240);
        g.drawString("Triangulos", 350, 270);
     g.drawLine(360, 290, 360, 390);
     g.drawLine(360, 390, 460, 390);
     g.drawLine(460, 390, 360, 290);
    g.drawString("Cuadrados", 550, 270);
     g.drawLine(560, 290, 560, 390);
     g.drawLine(560, 390, 660, 390);
     g.drawLine(660, 390, 660, 290);
     g.drawLine(660, 290, 560, 290);
    g.drawString("Pentagonos", 750, 270);
     g.drawLine(810, 290, 760, 330);
     g.drawLine(760, 330, 780, 390);
     g.drawLine(780, 390, 840, 390);
     g.drawLine(840, 390, 860, 330);
     g.drawLine(860, 330, 810, 290);
    }
    if(step==8){
        g.drawString("Si nos ponemos creativos podemos rellenar las figuras con lineas quiza con un ciclo FOR", 350, 450);
        for (int i = 400; i < 550; i++) {
     g.setColor(Color.RED);
     g.drawLine(i, 500, i, 650);
        }
    
     }
    if(step==9){
    
    g.setFont(new Font("Bahnschrift",Font.ITALIC,12));
    g.setColor(Color.BLACK);
    g.drawString("Incluso   agregar    un ", 570, 575);
    g.drawString("degradado usando RGB", 570, 595);
     
        for (int i = 720; i < 870; i++) {
     g.setColor(new Color(250,(i-720),(i-720)));
     g.drawLine(i, 500, i, 650);
         
     }  }
    if(step==10){
    g.drawString("Muchas lineas para un simple cuadrado no es asi...", 560, 390);
    
    g.drawString("Bueno Java nos falicita la vida con algunos metodos", 560, 415);
    g.drawString("mas sencillos para realizar todos nuestros dibujos al-", 560, 430);
    g.drawString("gunos para dibujar rectangulos y otros para rellenarlos", 560, 445);
        
    }
    if(step==11){
    g.drawString("Muchas lineas para un simple cuadrado no es asi...", 560, 390);
    
    g.drawString("Bueno Java nos falicita la vida con algunos metodos", 560, 415);
    g.drawString("mas sencillos para realizar todos nuestros dibujos al-", 560, 430);
    g.drawString("gunos para dibujar rectangulos y otros para rellenarlos", 560, 445);
        
    }
    if(step==12){
      
      g.drawString("Algunos ejemplos son...", 145, 85);
      g.setColor(Color.orange);
    g.drawRoundRect(145, 145, 135, 80, 10, 10);
    g.fillRoundRect(125, 145, 135, 80, 10, 10);
      g.setColor(Color.black);
      g.drawString("drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) ", 320, 155);
      g.drawString("Dibuja un rectángulo con esquinas redondeadas.", 320, 170);
      g.drawString("fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) ", 320, 195);
      g.drawString("Rellena un rectángulo con esquinas redondeadas. ", 320, 210);
      g.drawString("Tip: Usa las mismas cordenadas si quieres que tu dibujo no quede descuadrado, puedes copiar la linea de codigo ", 320, 240);
      g.drawString("        del drawRoundRect y solo cambiar la palabra  ''draw'' por ''fill''. ", 320, 255);
      
    
        
    }
    if(step==13){
         g.drawString("Algunos ejemplos son...", 145, 85);
      g.setColor(Color.orange);
    g.drawRoundRect(145, 145, 135, 80, 10, 10);
    g.fillRoundRect(125, 145, 135, 80, 10, 10);
      g.setColor(Color.black);
      g.drawString("drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) ", 320, 155);
      g.drawString("Dibuja un rectángulo con esquinas redondeadas.", 320, 170);
      g.drawString("fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) ", 320, 195);
      g.drawString("Rellena un rectángulo con esquinas redondeadas. ", 320, 210);
      g.drawString("Tip: Usa las mismas cordenadas si quieres que tu dibujo no quede descuadrado, puedes copiar la linea de codigo ", 320, 240);
      g.drawString("        del drawRoundRect y solo cambiar la palabra  ''draw'' por ''fill''. ", 320, 255);
    }
    if(step==14){
         g.drawString("Algunos ejemplos son...", 145, 85);
      g.setColor(Color.orange);
    g.drawRoundRect(145, 145, 135, 80, 10, 10);
    g.fillRoundRect(125, 145, 135, 80, 10, 10);
      g.setColor(Color.black);
      g.drawString("drawRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) ", 320, 155);
      g.drawString("Dibuja un rectángulo con esquinas redondeadas.", 320, 170);
      g.drawString("fillRoundRect(int x, int y, int width, int height, int arcWidth, int arcHeight) ", 320, 195);
      g.drawString("Rellena un rectángulo con esquinas redondeadas. ", 320, 210);
      g.drawString("Tip: Usa las mismas cordenadas si quieres que tu dibujo no quede descuadrado, puedes copiar la linea de codigo ", 320, 240);
      g.drawString("        del drawRoundRect y solo cambiar la palabra  ''draw'' por ''fill''. ", 320, 255);
    }
    if(step==15){
g.setColor(Color.green);
        int[] xPoints = {280, 213, 150,180,250};
        int[] yPoints = {370, 310, 370,430,430};
    g.drawPolygon(xPoints, yPoints, 5);
    g.fillPolygon(xPoints, yPoints, 5);
      g.setColor(Color.green);
      g.setColor(Color.black);
      g.drawString("drawPolygon(int[] xPoints, int[] yPoints, int nPoints)", 320, 330);
      g.drawString("Dibuja un polígono con los puntos especificados.", 320, 345);
      g.drawString("Por ejemplo, tenemos a este pentagono, tenemos que realizar dos arreglos de puntos, uno en x[] y uno en y[]. La cantidad", 320, 370);
      g.drawString("tiene que ser la misma en ambos arreglos y tiene que ser igual a los vertices de la figura, por ultimo 'nPoints' especifica las", 320, 385);
      g.drawString("vertices de la figura asi que tiene que ser igual al numero de datos de los arreglos.", 320, 400);
      g.drawString("Tip: draw = dibuja, fill = rellena, estas dos figuras estan cuadradas perfectamente ya que tienen las mismas coordenadas  ", 320, 425);
      g.drawString("           pero al ser del mismo color no se nota la diferencia entre una y otra asi que no tiene caso usar ambas ", 320, 440);
    
    //hacer esto despues de 10 segundos
    }
    if(step==16){
g.setColor(Color.green);
        int[] xPoints = {280, 213, 150,180,250};
        int[] yPoints = {370, 310, 370,430,430};
    g.drawPolygon(xPoints, yPoints, 5);
    g.fillPolygon(xPoints, yPoints, 5);
      g.setColor(Color.green);
      g.setColor(Color.black);
      g.drawString("drawPolygon(int[] xPoints, int[] yPoints, int nPoints)", 320, 330);
      g.drawString("Dibuja un polígono con los puntos especificados.", 320, 345);
      g.drawString("Por ejemplo, tenemos a este pentagono, tenemos que realizar dos arreglos de puntos, uno en x[] y uno en y[]. La cantidad", 320, 370);
      g.drawString("tiene que ser la misma en ambos arreglos y tiene que ser igual a los vertices de la figura, por ultimo 'nPoints' especifica las", 320, 385);
      g.drawString("vertices de la figura asi que tiene que ser igual al numero de datos de los arreglos.", 320, 400);
      g.drawString("Tip: draw = dibuja, fill = rellena, estas dos figuras estan cuadradas perfectamente ya que tienen las mismas coordenadas  ", 320, 425);
      g.drawString("           pero al ser del mismo color no se nota la diferencia entre una y otra asi que no tiene caso usar ambas ", 320, 440);
    
        
    //hacer esto despues de 10 segundos
    }
    
       if(step==17){
           g.setColor(Color.green);
        int[] xPoints = {280, 213, 150,180,250};
        int[] yPoints = {370, 310, 370,430,430};
    g.drawPolygon(xPoints, yPoints, 5);
    g.fillPolygon(xPoints, yPoints, 5);
      g.setColor(Color.green);
      g.setColor(Color.black);
      g.drawString("drawPolygon(int[] xPoints, int[] yPoints, int nPoints)", 320, 330);
      g.drawString("Dibuja un polígono con los puntos especificados.", 320, 345);
      g.drawString("Por ejemplo, tenemos a este pentagono, tenemos que realizar dos arreglos de puntos, uno en x[] y uno en y[]. La cantidad", 320, 370);
      g.drawString("tiene que ser la misma en ambos arreglos y tiene que ser igual a los vertices de la figura, por ultimo 'nPoints' especifica las", 320, 385);
      g.drawString("vertices de la figura asi que tiene que ser igual al numero de datos de los arreglos.", 320, 400);
      g.drawString("Tip: draw = dibuja, fill = rellena, estas dos figuras estan cuadradas perfectamente ya que tienen las mismas coordenadas  ", 320, 425);
      g.drawString("           pero al ser del mismo color no se nota la diferencia entre una y otra asi que no tiene caso usar ambas ", 320, 440);
}
       if(step==18){
          g.setColor(Color.DARK_GRAY);
    g.drawOval(155, 490, 130, 130);
      g.setColor(Color.MAGENTA);
    g.fillOval(155, 490, 130, 130);
      g.setColor(Color.black);
      g.drawString("(draw/fill)Oval(int x, int y, int width, int height)", 320, 500);
      g.drawString("Se utiliza para dibujar el (contorno/relleno) de un óvalo dentro de un rectángulo delimitador especificado.", 320, 515);
      g.drawString("Aqui se uso el cambio de color correctamente y se diferencia el contorno del relleno", 320, 540);
     }
       if(step==19){
      g.setColor(Color.DARK_GRAY);
    g.drawOval(155, 490, 130, 130);
      g.setColor(Color.MAGENTA);
    g.fillOval(155, 490, 130, 130);
      g.setColor(Color.black);
      g.drawString("(draw/fill)Oval(int x, int y, int width, int height)", 320, 500);
      g.drawString("Se utiliza para dibujar el (contorno/relleno) de un óvalo dentro de un rectángulo delimitador especificado.", 320, 515);
      g.drawString("Aqui se uso el cambio de color correctamente y se diferencia el contorno del relleno", 320, 540);
     }
       if(step==20){
           //0
        int[] x11 = {70, 1025, 1025,70};
        int[] y11 = {58, 58, 645,645};
    g.setColor(new Color(15,15,15));
//    g.setColor(new Color(0,120,255));
    g.fillPolygon(x11, y11, 4);
    //pasto 520
    
   g2d.setStroke(new BasicStroke(1));
         g.drawLine(70, 645, 70, 640);
            int c=640;
            boolean upd= true;
            int d=0;
            boolean cam= true;
    g.setColor(new Color(d,255,d));

        for (int i = 70; i < 1025; i++) {
            if(c==540){
            upd =true;
            }
            if(c==640){
            upd =false;
            }    
            if(d==0){
            cam =true;
            }
            if(d==150){
            cam =false;
            }    
            if (cam==true) {
    g.setColor(new Color(d,255,d));
               d+=1; 
            }else{
    g.setColor(new Color(d,255,d));
                d-=1;
            }
            if (upd==true) {
            g.drawLine(i, 645, i, (c-10));
               c+=10; 
            }else{
            g.drawLine(i, 645, i, (c-10));
                c-=10;
 
            
        }}
        g.setColor(Color.WHITE);
      g.drawString("Usando todos los conocimientos sobre el tema podemos", 560, 295);
      g.drawString("lleagr a realizar esto, o mas cosas, al final todo depende", 560, 310);
      g.drawString("de la creatividad de uno mismo, como diria el cientifico", 560, 325);
      g.drawString("Albert Einstein:", 560, 340);
      g.drawString("''El verdadero signo de la inteligencia no es el conocimiento, sino la imaginación.''", 560, 380);
    g.setColor(Color.BLACK);
   //0
   g2d.setStroke(new BasicStroke(10));
        int[] x = {190, 275, 325,300};
        int[] y = {90, 180, 180,125};
    g.setColor(Color.BLACK);
    g.drawPolygon(x, y, 4);
    g.setColor(new Color(0,120,255));
    g.fillPolygon(x, y, 4);
    //1
        int[] x1 = {310, 333, 460,465};
        int[] y1 = {130, 180, 245,235};
    g.setColor(Color.BLACK);
    g.drawPolygon(x1, y1, 4);
    g.setColor(new Color(245,106,0));
    g.fillPolygon(x1, y1, 4);
    //2
        int[] x2 = {333, 263, 400,515};
        int[] y2 = {190, 190, 340,282};
    g.setColor(Color.BLACK);
    g.drawPolygon(x2, y2, 4);
    g.setColor(new Color(96,0,174));
    g.fillPolygon(x2, y2, 4);
    //3
        int[] x3 = {263, 330, 385};
        int[] y3 = {200, 312, 335};
    g.setColor(Color.BLACK);
    g.drawPolygon(x3, y3, 3);
    g.setColor(new Color(1,115,0));
    g.fillPolygon(x3, y3, 3);
    //4
        int[] x4 = {400, 437, 477,468};
        int[] y4 = {182, 187, 210,228};
    g.setColor(Color.BLACK);
    g.drawPolygon(x4, y4 , 4);
    g.setColor(new Color(0,236,251));
    g.fillPolygon(x4, y4 , 4);
    //5
        int[] x5 = {465, 533, 575};
        int[] y5 = {250, 283, 250};
    g.setColor(Color.BLACK);
    g.drawPolygon(x5, y5 , 3);
    g.setColor(new Color(245,6,6));
    g.fillPolygon(x5, y5 , 3);
    //6
        int[] x6 = {520, 404, 507};
        int[] y6 = {286, 344, 356};
    g.setColor(Color.BLACK);
    g.drawPolygon(x6, y6 , 3);
    g.setColor(new Color(255,0,254));
    g.fillPolygon(x6, y6 , 3);
    //7
        int[] x7= {397, 500, 365};
        int[] y7 = {349, 360, 487};
    g.setColor(Color.BLACK);
    g.drawPolygon(x7, y7 , 3);
    g.setColor(new Color(242,249,0));
    g.fillPolygon(x7, y7 , 3);
    //8
        int[] x8 = {380, 391, 358,340};
        int[] y8 = {340, 347, 491,511};
    g.setColor(Color.BLACK);
    g.drawPolygon(x8, y8 , 4);
    g.setColor(new Color(7,243,26));
    g.fillPolygon(x8, y8 , 4);
    //9
        int[] x9 = {469, 510, 592,600,600,582};
        int[] y9 = {245, 165, 165,190,224,245};
    g.setColor(Color.BLACK);
    g.drawPolygon(x9, y9 , 6);
    g.setColor(new Color(0,31,200));
    g.fillPolygon(x9, y9 , 6);
    //10
        int[] x10 = {606, 606, 800};
        int[] y10 = {200, 216, 208};
    g.setColor(Color.BLACK);
    g.drawPolygon(x10, y10 , 3);
    g.setColor(new Color(188,8,8));
    g.fillPolygon(x10, y10 , 3);
        
       }
    
    }
    
    

    //2D
    if(JT1.getText().equals("SEGUNDO PARCIAL")){
         if(JT2.getText().equals("FIGURA")){
             
             g2d.rotate(Math.toRadians(giro));//para rotar
            g2d.shear(sx, sy); //para el sesgado
if(estado.equals("v")){
       int ccx=x+ancho/2,
               ccy=y+alto/2, 
               cr=Math.min(ancho,alto)/2;
       RadialGradientPaint gradient = new RadialGradientPaint(
                    new Point2D.Double(ccx, ccy),
                    cr,
                    new float[]{0.0f, 1.0f},
                    new Color[]{Color1, Color2});

            g2d.setPaint(gradient);
            g2d.fillOval(x,y,ancho,alto);
       
   }else{
    //degradado
        GradientPaint degradado= new GradientPaint(n1, n2, Color1, n3, n4, Color2,true);
    //color de figura
    g2d.setPaint(degradado);
    //posicionamiento de nuestro parametro
    g2d.translate(x,y);
    //objeto 
    g2d.fillOval(0,0,ancho,alto);
    }
          
         }
         if(JT2.getText().equals("DIBUJO")){
         //degradado
         
         Color cl1 = new Color(250,250,250);
         Color cl2 = new Color(90,255,90);
         GradientPaint degradado= new GradientPaint(0, 800, cl1, 0, 0, cl2,true);
         g2d.setPaint(degradado);
         GradientPaint degradado1= new GradientPaint(0, 80, cl1, 0, 0, cl2,true);
          int[] x11 = {64, 1025, 1025,64};
          int[] y11 = {26, 26, 595,595};
          g2d.fillPolygon(x11, y11, 4);
         g2d.setPaint(degradado1);
          int[] x12 = {480, 400, 640,540};
          int[] y12 = {300, 600, 600,300};
          g2d.fillPolygon(x12, y12, 4);
         }
     
    }
    
    
    //2D DEGRADADO
    if(JT1.getText().equals("TERCER PARCIAL")){
          if(JT2.getText().equals("GRAFICA")){
              grafica();
          }
          if(JT2.getText().equals("FIGURA 3D")){
    
          }
    }
    
    
    //3D
}
public void grafica(){
    int n1=1;
    int n2=2;
    int n3=3;
    int n4=4;
    DefaultCategoryDataset datos = new DefaultCategoryDataset();
    datos.setValue(n1,"mes","1");
    datos.setValue(n2,"ano","2");
    datos.setValue(n3,"dia","3");
    datos.setValue(n4,"hora","4");
    
//   JFreeChart grafico_circular = ChartFactory.createPieChart(
//           "Numeros",                   //nombre del grafico
//           datos,                         //datos
//           true,                            //nombre de las categorias
//           true,                           //herramientas
//           false                          //generacion de url
//   );
   JFreeChart barras = ChartFactory.createBarChart3D("TITULO",             //Nombre del grafico
        "Respuestas",                           //Nombre de las barras o columnas
        "Porcentaje", 
        datos,                                   //Datos del grafico
        PlotOrientation.VERTICAL,          //Orientacion
        true,                                  //barras individuales por color
        true,                                 //Texto emergente
        false                                   //url del grafico
        );
    ChartPanel panel = new ChartPanel(barras); //
    panel.setMouseWheelEnabled(true);                             //para que se pueda mover la rueda del raton
    panel.setPreferredSize(new Dimension (400,300));         //asignamos dimension
    
    jpgrafica.setLayout(new BorderLayout());
    jpgrafica.add(panel, BorderLayout.NORTH);
    pack();
    repaint();
   
}    
    }






//============================================================================================
//                                                     FIN METODOS PROPIOS
//============================================================================================

    public static void main(String args[]) {
        
        

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Proyecto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton B1;
    private javax.swing.JButton B2;
    private javax.swing.JButton B3;
    private javax.swing.JButton B4;
    private javax.swing.JButton BB2;
    private javax.swing.JButton BB3;
    private javax.swing.JButton BB4;
    private javax.swing.JLabel JL1;
    private javax.swing.JPanel JP2;
    private javax.swing.JPanel JPCOLORCHOSER;
    private javax.swing.JLabel JT1;
    private javax.swing.JLabel JT2;
    private javax.swing.JLabel JT3;
    private javax.swing.JButton TB1;
    private javax.swing.JButton TB2;
    private javax.swing.JButton TB3;
    private javax.swing.JButton TB4;
    private javax.swing.JButton TB5;
    private javax.swing.JButton TB6;
    private javax.swing.JButton VJB1;
    private javax.swing.JButton VJB2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jpgrafica;
    private javax.swing.JSpinner jrotate;
    private javax.swing.JSpinner jsesx;
    private javax.swing.JSpinner jsesy;
    // End of variables declaration//GEN-END:variables
}
