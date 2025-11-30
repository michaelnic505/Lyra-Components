package corex.suite;

import corex.utils.LCTableModel;
import corex.utils.RowActionListener;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * @author Michael F. Sánchez
 * @since 2024
 * @project Lyra Core+ ERP
 * @company SimpleCore Systems
 * @country Republic of Nicaragua   
 * Table version 1.0 2025
 */
public class RowButtons extends JTable{
    
    
    public RowButtons() {
        this.getTableHeader().setDefaultRenderer(new Headers());
        this.setDefaultRenderer(Object.class, new Cells());
        this.getTableHeader().setReorderingAllowed(false);
        this.setModel(new LCTableModel(4,new String[]{" "}));
    }

    public void setModel(LCTableModel dataModel) {
        super.setModel(dataModel); 
    }
    
    public void setRowCount(int rows){
        LCTableModel model  = new LCTableModel(rows,new String[]{" "});
        this.setModel(model);
    }

    private Color headerBackground = new Color(0, 102, 160); //si
    private Color headerHasFocus = new Color(0, 131, 206);//si
    private class Headers extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            Component comp = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            comp.setBackground(getHeaderBackground());
            if (hasFocus) {
                comp.setBackground(getHeaderHasFocus());
            }
            return comp;
        }
    }

    private ArrayList<Integer> selectedRows;
    private Color colorButtonSelected = new Color(146, 191, 236);
    private Color colorButton = new Color(255, 255, 255);

    public void setSelectedRowsList(ArrayList<Integer> selectedRows) {
        this.selectedRows = selectedRows;
    }

    private class Cells extends DefaultTableCellRenderer {
        RowButton button;
        public Cells() {
            button = new RowButton();
            button.setBackground(getColorButton());
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                boolean hasFocus, int row, int column) {

            if (column == 0) {  // Si es la columna con el botón
                  // Crear el botón para esa fila
                  button.setSize(new Dimension(button.getWidth(),button.getHeight()-2));
                  
                if (selectedRows != null && !selectedRows.isEmpty()) {
                    if (selectedRows.contains(row)) {
                        button.setBackground(getColorButtonSelected());
                    } else {
                        button.setBackground(getColorButton());
                    }
                }else{
                    button.setBackground(getColorButton());
                }
                
                return button;  // Devolver el botón como componente de la celda
            }
            return super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        }

    }

    private RowActionListener rowActionListener;  // Para guardar el listener personalizado
    // Método para agregar el listener
    public void addRowActionListener(RowActionListener rowButtonListener) {
        this.rowActionListener = rowButtonListener;
        getColumnModel().getColumn(0).setCellEditor(new CellEditor());
    }

    /**
     * @return the colorButtonSelected
     */
    public Color getColorButtonSelected() {
        return colorButtonSelected;
    }

    /**
     * @param colorButtonSelected the colorButtonSelected to set
     */
    public void setColorButtonSelected(Color colorButtonSelected) {
        this.colorButtonSelected = colorButtonSelected;
    }

    /**
     * @return the colorButton
     */
    public Color getColorButton() {
        return colorButton;
    }

    /**
     * @param colorButton the colorButton to set
     */
    public void setColorButton(Color colorButton) {
        this.colorButton = colorButton;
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

    private class CellEditor extends DefaultCellEditor {

        private RowButton rowButton;

        public CellEditor() {
            super(new JCheckBox());
            rowButton = new RowButton();  // Crear el botón
            // Asignar el ActionListener personalizado
            rowButton.addActionListener(e -> {
                if (rowActionListener != null) {
                    // Aquí pasamos solo el índice de fila al listener
                    int row = rowButton.getRow();  // Obtener la fila del RowButton
                    rowActionListener.onRowButtonClicked(row);  // Llamar al método del listener
                    stopCellEditing();
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            rowButton.setRow(row);  // Establecer el número de fila en el botón
            return rowButton;  // Devuelve el RowButton como el componente del editor
        }
    }


    // Clase para el botón (hereda de JButton)
    private class RowButton extends JButton {

        private int row;

        public RowButton() {
            super("");
            setPreferredSize(new java.awt.Dimension(25, 25));  // Tamaño 25x25
        }

        // Establecer el número de fila
        public void setRow(int row) {
            this.row = row;
        }

        // Obtener el número de fila
        public int getRow() {
            return row;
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
