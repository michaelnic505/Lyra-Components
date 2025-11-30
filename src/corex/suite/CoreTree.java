package corex.suite;

/**
 * @author Michael F. Sánchez
 * @since 2024
 * @project Lyra Core+ ERP
 * @company SimpleCore Systems
 * @country Republic of Nicaragua   
 * 
 */
import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class CoreTree extends JTree implements Serializable {

    private Color baseColor = new Color(238,244,251); // Editable base color (Color base editable)
    private static final float ATTENUATION_FACTOR = 0.92f; // Lightening factor for smooth transition (Factor de aclarado para suavizar la transición)
    private Color borderColor = new Color(158,179,197); // Border color (Color del borde)
    private int borderThickness = 1; // Border thickness (Grosor del borde)

    // Constructor without arguments for visual editors (Constructor sin argumentos para uso en editores visuales)
    public CoreTree() {
        this(new DefaultTreeModel(new DefaultMutableTreeNode("Root"))); // Default model (Modelo predeterminado)
    }

    public CoreTree(TreeModel model) {
        super(model);
        setOpaque(false); // Prevents the white background from covering colors (Evita que el fondo blanco cubra los colores)
        setCellRenderer(new CustomTreeCellRenderer()); // Sets a custom renderer (Establece un renderizador personalizado)
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();

        // Paint the entire background with the base color (Pintar el fondo completo con el color base)
        g2d.setColor(baseColor);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Paint node backgrounds and determine group borders (Pintar los fondos de los nodos y calcular los bordes de los grupos)
        int rowCount = getRowCount();
        Rectangle groupBounds = null; // Area covering a group of expanded nodes (Área que abarca un grupo de nodos desplegados)
        int lastDepth = -1; // Depth of the last processed node (Profundidad del último nodo procesado)

        for (int row = 0; row < rowCount; row++) {
            TreePath path = getPathForRow(row);
            if (path != null) {
                int depth = path.getPathCount() - 1; // Current node depth (Profundidad del nodo actual)

                // If depth changes, draw the previous group border (Si cambia la profundidad, dibujar el borde del grupo anterior)
                if (depth != lastDepth && groupBounds != null) {
                    drawGroupBorder(g2d, groupBounds); // Draw group border (Dibujar borde del grupo)
                    groupBounds = null; // Reset the group area (Reiniciar el área del grupo)
                }

                // Paint the background of the current node (Pintar el fondo del nodo actual)
                g2d.setColor(getColorForLevel(depth)); // Color based on depth level (Color según el nivel de profundidad)
                Rectangle rowBounds = getRowBounds(row);
                if (rowBounds != null) {
                    g2d.fillRect(0, rowBounds.y, getWidth(), rowBounds.height);

                    // Update the current group area (Actualizar el área del grupo actual)
                    if (groupBounds == null) {
                        groupBounds = new Rectangle(0, rowBounds.y, getWidth(), rowBounds.height);
                    } else {
                        groupBounds.add(new Rectangle(0, rowBounds.y, getWidth(), rowBounds.height));
                    }
                }
                lastDepth = depth; // Update last processed node depth (Actualizar la profundidad del último nodo procesado)
            }
        }

        // Draw the last group border if it exists (Dibujar el borde del último grupo si existe)
        if (groupBounds != null) {
            drawGroupBorder(g2d, groupBounds);
        }

        g2d.dispose();
        super.paintComponent(g); // Paint nodes and text (Pintar los nodos y el texto)
    }

    private void drawGroupBorder(Graphics2D g2d, Rectangle groupBounds) {
        g2d.setColor(borderColor);
        g2d.setStroke(new BasicStroke(borderThickness)); // Set border thickness (Establecer grosor del borde)
        g2d.drawRect(
            0, // The border starts from the left edge of the JTree (El borde comienza desde el borde izquierdo del JTree)
            groupBounds.y - borderThickness, // Adjust Y position to include border thickness (Ajustar la posición Y para incluir el grosor del borde)
            getWidth(), // The border covers the entire JTree width (El borde ocupa todo el ancho del JTree)
            groupBounds.height + 2 * borderThickness // Adjust height to include border thickness (Ajustar la altura para incluir el grosor del borde)
        );
    }

    private Color getColorForLevel(int level) {
        float factor = (float) Math.pow(1 / ATTENUATION_FACTOR, level); // Invert attenuation factor (Invertir el factor de atenuación)
        int r = Math.min((int) (baseColor.getRed() * factor), 255); // Limit brightness to max 255 (Limitar el aclarado al valor máximo de 255)
        int g = Math.min((int) (baseColor.getGreen() * factor), 255); // Limit brightness to max 255 (Limitar el aclarado al valor máximo de 255)
        int b = Math.min((int) (baseColor.getBlue() * factor), 255); // Limit brightness to max 255 (Limitar el aclarado al valor máximo de 255)
        return new Color(r, g, b);
    }

    public Color getBaseColor() {
        return baseColor;
    }

    public void setBaseColor(Color baseColor) {
        this.baseColor = baseColor;
        repaint(); // Repaint component when base color changes (Vuelve a pintar el componente cuando se cambia el color base)
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint(); // Repaint component when border color changes (Vuelve a pintar el componente cuando se cambia el color del borde)
    }

    public int getBorderThickness() {
        return borderThickness;
    }

    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
        repaint(); // Repaint component when border thickness changes (Vuelve a pintar el componente cuando se cambia el grosor del borde)
    }

    private static class CustomTreeCellRenderer extends DefaultTreeCellRenderer {

        @Override
        public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {
            super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
            setOpaque(false); // Make the renderer's background transparent (Hace que el fondo del renderizador sea transparente)
            return this;
        }
    }
    @Override
    public void paint(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        Map<RenderingHints.Key, Object> Hints = new HashMap();
        Hints.put(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Hints.put(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        Hints.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        Hints.put(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        Hints.put(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);

        RenderingHints rh = new RenderingHints(Hints);
        g2.setRenderingHints(rh);

        super.paint(g);
    }

}
