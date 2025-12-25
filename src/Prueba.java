import com.sun.j3d.utils.behaviors.mouse.MouseRotate;
import com.sun.j3d.utils.universe.SimpleUniverse;
import com.sun.j3d.utils.geometry.ColorCube;
import javax.media.j3d.*;
import javax.swing.*;
import java.awt.*;
import javax.vecmath.Point3d;

public class Prueba extends JPanel {
    SimpleUniverse universo;
    
    public Prueba() {
        setLayout(new BorderLayout());
        
        GraphicsConfiguration config = SimpleUniverse.getPreferredConfiguration();
        Canvas3D canvas = new Canvas3D(config);
        
        add(canvas, BorderLayout.CENTER);
        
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
        
        ColorCube cubo = new ColorCube(0.4f);
        mouseGrupo.addChild(cubo);
        
        MouseRotate mr = new MouseRotate();
        mr.setTransformGroup(mouseGrupo);
        mr.setSchedulingBounds(new BoundingSphere(new Point3d(), 1000.0));
        objetoRaiz.addChild(mr);
        
        return objetoRaiz;
    }
    
    public static void main(String[] args) {
        System.setProperty("sun.awt.noerasebackground", "true");
        JFrame ventana = new JFrame("Figura 3D");
        Prueba panel = new Prueba();
        
        ventana.add(panel);
        ventana.setSize(700, 700);
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}