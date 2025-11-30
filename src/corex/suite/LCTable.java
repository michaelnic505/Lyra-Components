package corex.suite;

import corex.utils.LCTableModel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.HashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * @author Michael F. Sánchez
 * @since 2024
 * @project Lyra Core+ ERP
 * @company SimpleCore Systems
 * @country Republic of Nicaragua
 ** Table version 1.0 2025
 */
public class LCTable extends JTable {

    /**
     * @return the NonEditableCellColor2
     */
    public Color getNonEditableCellColor2() {
        return NonEditableCellColor2;
    }

    /**
     * @param NonEditableCellColor2 the NonEditableCellColor2 to set
     */
    public void setNonEditableCellColor2(Color NonEditableCellColor2) {
        this.NonEditableCellColor2 = NonEditableCellColor2;
    }

    /**
     * @return the cellColor2
     */
    public Color getCellColor2() {
        return cellColor2;
    }

    /**
     * @param cellColor2 the cellColor2 to set
     */
    public void setCellColor2(Color cellColor2) {
        this.cellColor2 = cellColor2;
    }

    /*Variables del Header*/
    private Color headerBackground = new Color(0, 102, 160); //si
    private Color headerForeground = new Color(248, 248, 248); //si
    private Font headerFont = new Font("Roboto Light", Font.PLAIN, 12); //si
    private Color headerHasFocus = new Color(0, 131, 206);//si
    private Color headerForegroundHasFocus = new Color(51, 51, 51);//si
    /*Variables de celdas*/
    private Color cellOneColor = new Color(172, 226, 255);
    private Color cellOneColorOnSelection = new Color(255, 242, 156);
    private Color cellNonEditableOneCell = new Color(151,198,224);
    private Color cellNonEditableOneCellSelection = new Color(117,210,221);
    
    private Color cellColor = new Color(235, 248, 250);
    private Color cellColor2 = new Color(230,242,244);
    private Color cellColorOnSelection = new Color(255, 200, 43);
    private Color fontColorOnSelection = new Color(56, 56, 56);
    private Color NonEditableCellColorOnSelection = new Color(221, 174, 37);
    private Color NonEditableCellColor = new Color(235, 235, 235);
    private Color NonEditableCellColor2 = new Color(223,235,237);
    
    public LCTable() {

        this.getTableHeader().setDefaultRenderer(new Headers());
        this.setDefaultRenderer(Object.class, new Cells());
        setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        this.getTableHeader().setReorderingAllowed(false);

        LCTableModel mod = new LCTableModel(4, new String[]{"Column 0", "Column 1", "Column 2", "Column 3"});
        setModel(mod);
        SwingUtilities.invokeLater(() -> synchronizeHeaderBackground());

    }

    
    private void synchronizeHeaderBackground() {
        this.getTableHeader().setBackground(this.getBackground());
    }

    /**
     * @return the headerBackground
     */
    public Color getHeaderBackground() {
        return headerBackground;
    }

    /**
     * @param headerBackground the headerBackground to set
     */
    public void setHeaderBackground(Color headerBackground) {
        this.headerBackground = headerBackground;
    }

    /**
     * @return the headerForeground
     */
    public Color getHeaderForeground() {
        return headerForeground;
    }

    /**
     * @param headerForeground the headerForeground to set
     */
    public void setHeaderForeground(Color headerForeground) {
        this.headerForeground = headerForeground;
    }

    /**
     * @return the headerFont
     */
    public Font getHeaderFont() {
        return headerFont;
    }

    /**
     * @param headerFont the headerFont to set
     */
    public void setHeaderFont(Font headerFont) {
        this.headerFont = headerFont;
    }

    /**
     * @return the headerHasFocus
     */
    public Color getHeaderHasFocus() {
        return headerHasFocus;
    }

    /**
     * @param headerHasFocus the headerHasFocus to set
     */
    public void setHeaderHasFocus(Color headerHasFocus) {
        this.headerHasFocus = headerHasFocus;
    }

    /**
     * @return the headerForegroundHasFocus
     */
    public Color getHeaderForegroundHasFocus() {
        return headerForegroundHasFocus;
    }

    /**
     * @param headerForegroundHasFocus the headerForegroundHasFocus to set
     */
    public void setHeaderForegroundHasFocus(Color headerForegroundHasFocus) {
        this.headerForegroundHasFocus = headerForegroundHasFocus;
    }

    /**
     * @return the cellOneColor
     */
    public Color getCellOneColor() {
        return cellOneColor;
    }

    /**
     * @param cellOneColor the cellOneColor to set
     */
    public void setCellOneColor(Color cellOneColor) {
        this.cellOneColor = cellOneColor;
    }

    /**
     * @return the cellOneColorOnSelection
     */
    public Color getCellOneColorOnSelection() {
        return cellOneColorOnSelection;
    }

    /**
     * @param cellOneColorOnSelection the cellOneColorOnSelection to set
     */
    public void setCellOneColorOnSelection(Color cellOneColorOnSelection) {
        this.cellOneColorOnSelection = cellOneColorOnSelection;
    }

    /**
     * @return the cellColor
     */
    public Color getCellColor() {
        return cellColor;
    }

    /**
     * @param cellColor the cellColor to set
     */
    public void setCellColor(Color cellColor) {
        this.cellColor = cellColor;
    }

    /**
     * @return the cellColorOnSelection
     */
    public Color getCellColorOnSelection() {
        return cellColorOnSelection;
    }

    /**
     * @param cellColorOnSelection the cellColorOnSelection to set
     */
    public void setCellColorOnSelection(Color cellColorOnSelection) {
        this.cellColorOnSelection = cellColorOnSelection;
    }

    /**
     * @return the fontColorOnSelection
     */
    public Color getFontColorOnSelection() {
        return fontColorOnSelection;
    }

    /**
     * @param fontColorOnSelection the fontColorOnSelection to set
     */
    public void setFontColorOnSelection(Color fontColorOnSelection) {
        this.fontColorOnSelection = fontColorOnSelection;
    }

    /**
     * @return the NonEditableCellColorOnSelection
     */
    public Color getNonEditableCellColorOnSelection() {
        return NonEditableCellColorOnSelection;
    }

    /**
     * @param NonEditableCellColorOnSelection the NonEditableCellColorOnSelection to set
     */
    public void setNonEditableCellColorOnSelection(Color NonEditableCellColorOnSelection) {
        this.NonEditableCellColorOnSelection = NonEditableCellColorOnSelection;
    }

    /**
     * @return the NonEditableCellColor
     */
    public Color getNonEditableCellColor() {
        return NonEditableCellColor;
    }

    /**
     * @param NonEditableCellColor the NonEditableCellColor to set
     */
    public void setNonEditableCellColor(Color NonEditableCellColor) {
        this.NonEditableCellColor = NonEditableCellColor;
    }

    /**
     * @return the cellEditableOneCell
     */
    public Color getCellNonEditableOneCell() {
        return cellNonEditableOneCell;
    }

    /**
     * @param cellEditableOneCell the cellEditableOneCell to set
     */
    public void setCellNonEditableOneCell(Color cellEditableOneCell) {
        this.cellNonEditableOneCell = cellEditableOneCell;
    }

    /**
     * @return the cellNonEditableOneCellSelection
     */
    public Color getCellNonEditableOneCellSelection() {
        return cellNonEditableOneCellSelection;
    }

    /**
     * @param cellNonEditableOneCellSelection the cellNonEditableOneCellSelection to set
     */
    public void setCellNonEditableOneCellSelection(Color cellNonEditableOneCellSelection) {
        this.cellNonEditableOneCellSelection = cellNonEditableOneCellSelection;
    }

    private class Headers extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

            Component comp = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            comp.setBackground(getHeaderBackground());
            comp.setForeground(getHeaderForeground());
            comp.setFont(getHeaderFont());
            setBorder(BorderFactory.createLineBorder(getHeaderForeground(), 1, true));

            if (hasFocus) {
                comp.setBackground(getHeaderHasFocus());
                comp.setForeground(getHeaderForegroundHasFocus());
            }
            return comp;
        }

    }
    

    private class Cells extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

            Component comp = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            boolean isEditable = table.isCellEditable(row, column);

            // Establecer el color de fondo basado en la fila
            Color bgColor;

            // Verifica si la fila es par o impar
            if (row % 2 == 0) {
                // Si es fila par, usa el color normal
                bgColor = (column == 0) ? (isEditable ? getCellOneColor() : getCellNonEditableOneCell())
                        : (isEditable ? getCellColor() : getNonEditableCellColor());
            } else {
                // Si es fila impar, usa el color alternativo (cellColor2)
                bgColor = (column == 0) ? (isEditable ? getCellOneColor() : getCellNonEditableOneCell())
                        : (isEditable ? getCellColor2() : getNonEditableCellColor2());
            }

            // Establecer el color de primer plano (color del texto)
            Color fgColor = getFontColorOnSelection();  // Siempre el mismo color de texto

            if (isSelected) {
                bgColor = (column == 0) ? (isEditable ? getCellOneColorOnSelection() : getCellNonEditableOneCellSelection())
                        : (isEditable ? getCellColorOnSelection() : getNonEditableCellColorOnSelection());
            }

            // Establecer el fondo y primer plano
            comp.setBackground(bgColor);
            comp.setForeground(fgColor);

            // Añadir borde
            MatteBorder border = new MatteBorder(0, 0, 1, 1, table.getGridColor());
            ((JComponent) comp).setBorder(border);

            return comp;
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
