package principal;


import com.sun.j3d.utils.behaviors.mouse.MouseRotate;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.geometry.ColorCube;
import javax.media.j3d.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.vecmath.Point3d;

public class Prueba extends JPanel {
    private SimpleUniverse universo;
    private JFrame parentFrame;
    
    public Prueba(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        setLayout(new BorderLayout());
        
        // Crear la configuración gráfica de manera más segura
        GraphicsConfiguration config = SimpleUniverse.getPreferredConfiguration();
        if (config == null) {
            System.err.println("No se pudo encontrar una configuración gráfica adecuada.");
            System.exit(1);
        }
        
        Canvas3D canvas = new Canvas3D(config);
        add(canvas, BorderLayout.CENTER);
        
        // Agregar el botón
        Font F= new Font("Segoe UI",Font.BOLD ,16 );
        JButton regresarButton = new JButton("Cerrar");
        regresarButton.setFont(F); 
        regresarButton.setBackground(new Color(255,102,0));
        regresarButton.setForeground(Color.WHITE);
        regresarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Cerrar el frame actual y abrir el frame TERCERP
                 Proyecto segundaVentana = new Proyecto();
        segundaVentana.setVisible(true);
        
            }
        });
        add(regresarButton, BorderLayout.BEFORE_LINE_BEGINS);
        
        universo = new SimpleUniverse(canvas);
        universo.getViewingPlatform().setNominalViewingTransform();
        
        BranchGroup escena = crearGrafoEscena();
        escena.compile();
        
        universo.addBranchGraph(escena);
    }
    
    public BranchGroup crearGrafoEscena() {
        BranchGroup objetoRaiz = new BranchGroup();
        
        TransformGroup mouseGrupo = new TransformGroup();
        mouseGrupo.setCapability(TransformGroup.ALLOW_TRANSFORM_READ);
        mouseGrupo.setCapability(TransformGroup.ALLOW_TRANSFORM_WRITE);
        
        objetoRaiz.addChild(mouseGrupo);
        
        ColorCube cubo = new ColorCube(0.3f);
        mouseGrupo.addChild(cubo);
        
        MouseRotate mr = new MouseRotate();
        mr.setTransformGroup(mouseGrupo);
        mr.setSchedulingBounds(new BoundingSphere(new Point3d(), 1000.0));
        objetoRaiz.addChild(mr);
        
        return objetoRaiz;
    }
    
    public static void main(String[] args) {
        // Establecer propiedad para mejorar el renderizado
        System.setProperty("sun.awt.noerasebackground", "true");
        
        JFrame ventana = new JFrame("Figura 3D");
        Prueba panel = new Prueba(ventana);
        
        ventana.add(panel);
        ventana.setSize(600, 600);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}