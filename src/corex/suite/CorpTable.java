package corex.suite;

import corex.utils.LCTableModel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.swing.GroupLayout;
import javax.swing.JComponent;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.TableColumn;

/**
 * Represents a corporate table component with a data table and a row button
 * table. Representa un componente de tabla corporativa con una tabla de datos y
 * una tabla de botones de fila.
 */
public class CorpTable extends JComponent {
    
    
    private int buttonColumnWidth = 22;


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
        this.lCTable.setCellColor2(cellColor2);
    }

    /**
     * @return the cellNonEditableOneCell
     */
    public Color getCellNonEditableOneCell() {
        return cellNonEditableOneCell;
    }

    /**
     * @param cellNonEditableOneCell the cellNonEditableOneCell to set
     */
    public void setCellNonEditableOneCell(Color cellNonEditableOneCell) {
        this.cellNonEditableOneCell = cellNonEditableOneCell;
        this.lCTable.setCellNonEditableOneCell(cellNonEditableOneCell);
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
        this.lCTable.setCellNonEditableOneCellSelection(cellNonEditableOneCellSelection);
    }

    /**
     * @return the gridColor
     */
    public Color getGridColor() {
        return gridColor;
    }

    /**
     * @param gridColor the gridColor to set
     */
    public void setGridColor(Color gridColor) {
        this.gridColor = gridColor;
        lCTable.setGridColor(gridColor);
    }

    /**
     * @return the horizontalScrollBarColor
     */
    public Color getHorizontalScrollBarColor() {
        return horizontalScrollBarColor;
    }

    /**
     * @param horizontalScrollBarColor the horizontalScrollBarColor to set
     */
    public void setHorizontalScrollBarColor(Color horizontalScrollBarColor) {
        this.horizontalScrollBarColor = horizontalScrollBarColor;
        this.horizonalScrollBar.setBackground(horizontalScrollBarColor);
    }

    /**
     * @return the verticalScrollBarColor
     */
    public Color getVerticalScrollBarColor() {
        return verticalScrollBarColor;
    }

    /**
     * @param verticalScrollBarColor the verticalScrollBarColor to set
     */
    public void setVerticalScrollBarColor(Color verticalScrollBarColor) {
        this.verticalScrollBarColor = verticalScrollBarColor;
        this.verticalScrollBar.setBackground(verticalScrollBarColor);
    }
    

    /**
     * Constructs the CorpTable and initializes its components. Construye la
     * CorpTable e inicializa sus componentes.
     */
    public CorpTable() {
        initComponents();
        setTableConfig();
        setRowButtonFormat();
        this.horizontalScrollBarColor = horizonalScrollBar.getBackground();
        this.verticalScrollBarColor = verticalScrollBar.getBackground();
    }

    @Override
    public void setBackground(Color bg) {
        lCTable.setBackground(bg);
        lCTable.getTableHeader().setBackground(bg);
        rowButtonTable.setBackground(bg);
        super.setBackground(bg);
    }

    private void setTableConfig() {
        lCTable.setColumnSelectionAllowed(true);
    }

    /**
     * Sets the model for the main table and updates the row button table
     * accordingly. Establece el modelo para la tabla principal y actualiza la
     * tabla de botones de fila en consecuencia.
     *
     * @param model The table model to set. / El modelo de tabla a establecer.
     */
    private LCTableModel model;
    public void setModel(LCTableModel model) {
        lCTable.setModel(model);
        rowButtonTable.setRowCount(model.getRowCount());
        lCTable.setRowHeight(25);
        rowButtonTable.setRowHeight(25);
        this.model = model;
    }
    
    public LCTableModel getModel(){
        return model;
    }
        /**
     * Removes a row from both the main table and the row button table. Elimina
     * una fila tanto de la tabla principal como de la tabla de botones de fila.
     *
     * @param row The index of the row to remove. / El índice de la fila a
     * eliminar.
     */
    public void removeRow(int row){
        LCTableModel model1 = (LCTableModel) lCTable.getModel();
        model1.removeRow(row);
        
        LCTableModel model2 = (LCTableModel) rowButtonTable.getModel();
        model2.removeRow(row);
        
        lCTable.clearSelection();
        selectedRows.clear();
    }
   
    public void addRow() {
        LCTableModel model1 = (LCTableModel) lCTable.getModel();
        model1.addRow();

        LCTableModel model2 = (LCTableModel) rowButtonTable.getModel();
        model2.addRow();
    }

    public void setRowHeight(int height) {
        lCTable.setRowHeight(height);
        rowButtonTable.setRowHeight(height);
    }

    public void setButtonTableWidth(int width) {
        if (rowButtonTable.getColumnCount() > 0) {
            TableColumn column = rowButtonTable.getColumnModel().getColumn(0);
            column.setPreferredWidth(width-3);
            column.setMaxWidth(width-3);
            column.setMinWidth(width-3);

            buttonColumnWidth = width;
            rebuildLayout();  // reconstruye el GroupLayout con el nuevo ancho
        }
    }

    private ArrayList<Integer> selectedRows = new ArrayList<>();

    /**
     * Updates the selected rows list in the row button table. Actualiza la
     * lista de filas seleccionadas en la tabla de botones de fila.
     */
    private void setSeletedRowList() {
        rowButtonTable.setSelectedRowsList(selectedRows);
    }

    /**
     * Adds a row index to the selected rows list if it's not already present.
     * Agrega un índice de fila a la lista de filas seleccionadas si aún no está
     * presente.
     *
     * @param row The row index to add. / El índice de la fila a agregar.
     */
    public void addSelectedRow(int row) {
        if (!selectedRows.contains(row)) {
            selectedRows.add(row);
        }
    }

    /**
     * Removes a row index from the selected rows list if it exists. Elimina un
     * índice de fila de la lista de filas seleccionadas si existe.
     *
     * @param row The row index to remove. / El índice de la fila a eliminar.
     */
    public void removeSelectedRow(int row) {
        if (selectedRows.contains(row)) {
            selectedRows.remove(selectedRows.indexOf(row));
        }
    }

    /**
     * This method selects or deselects a row in a table based on its row index.
     *
     * If the row is not selected, it adds it to the list of selected rows,
     * selects the row in the table, and selects all columns of that row. If the
     * row is already selected, it removes it from the list of selected rows,
     * deselects the row and its corresponding columns in the table. If no rows
     * are selected after deselecting a row, it also deselects all columns.
     *
     * @param row The index of the row to select or deselect.
     */
    public void selectOrDeselectOnCase(int row) {
        
        if (!selectedRows.contains(row)) {
            selectedRows.add(row);  // If not in the list, add it
            lCTable.addRowSelectionInterval(row, row);  // Select the row
            lCTable.addColumnSelectionInterval(0, lCTable.getColumnCount() - 1);  // Select all columns
        } else {
            selectedRows.remove(Integer.valueOf(row));  // If already selected, remove it
            lCTable.removeRowSelectionInterval(row, row);

            if (lCTable.getSelectedRowCount() == 0) {
                lCTable.removeColumnSelectionInterval(0, lCTable.getColumnCount() - 1);
            }
        }
    }

    public void resetSelection() {
        selectedRows.clear();
        rowButtonTable.revalidate();
        rowButtonTable.repaint();
        lCTable.clearSelection();
    }
    
    private void resetListOnClickTable(){
        lCTable.addMouseListener(new MouseAdapter(){
            @Override
            public void mousePressed(MouseEvent e) {
                selectedRows.clear();
                rowButtonTable.revalidate();
                rowButtonTable.repaint();
            }
        });
        lCTable.addFocusListener(new FocusAdapter(){
            @Override
            public void focusLost(FocusEvent e) {
                lCTable.clearSelection();
            }
            
        });
    }

    /**
     * Configures the appearance of the row button table. Configura la
     * apariencia de la tabla de botones de fila.
     */
    private void setRowButtonFormat() {
        rowButtonTable.setHeaderBackground(getHeaderRowBackground());
        rowButtonTable.setHeaderHasFocus(getHeaderRowHasFocus());
        rowButtonTable.setColorButton(getColorRowButton());
        rowButtonTable.setColorButtonSelected(getColorRowButtonSelected());
        rowButtonTable.setBorder(new EmptyBorder(0, 0, 0, 0));
    }

    /**
     * Returns the row button table component. Devuelve el componente de la
     * tabla de botones de fila.
     *
     * @return The row button table. / La tabla de botones de fila.
     */
    public RowButtons RowsButton() {
        return rowButtonTable;
    }

    /**
     * Returns the main data table component. Devuelve el componente de la tabla
     * de datos principal.
     *
     * @return The main data table. / La tabla de datos principal.
     */

    public LCTable TableData() {
        return lCTable;
    }
    
    private void initializeComponents() {
        // ... creas scrollButtons y scrollData

        scrollButtons.setBorder(null);
        scrollButtons.getViewport().setBorder(null);
        scrollButtons.getViewport().setBackground(rowButtonTable.getBackground());

        scrollData.setBorder(null);
        scrollData.getViewport().setBorder(null);
        scrollData.getViewport().setBackground(lCTable.getBackground());
    }

    /**
     * Returns the preferred size of the component. Devuelve el tamaño preferido
     * del componente.
     *
     * @return The preferred dimensions. / Las dimensiones preferidas.
     */

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(400, 300);
    }

    private void initComponents() {
        scrollButtons = new JScrollPane();
        rowButtonTable = new RowButtons();
        
        horizonalScrollBar = new JScrollBar();
        verticalScrollBar = new JScrollBar();
        
        scrollData = new JScrollPane();
        lCTable = new LCTable();

        scrollButtons.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollButtons.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        scrollButtons.setVerticalScrollBar(verticalScrollBar);
        scrollButtons.setViewportView(rowButtonTable);

        horizonalScrollBar.setOrientation(JScrollBar.HORIZONTAL);
        horizonalScrollBar.setToolTipText("");

        scrollData.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollData.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        scrollData.setHorizontalScrollBar(horizonalScrollBar);
        scrollData.setVerticalScrollBar(verticalScrollBar);
        scrollData.setViewportView(lCTable);

        rebuildLayout();
        
        setSeletedRowList();
        resetListOnClickTable();
    }

    private void rebuildLayout() {
        GroupLayout layout = new GroupLayout(this);
        this.setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
                                        .addComponent(horizonalScrollBar, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(scrollButtons, GroupLayout.PREFERRED_SIZE, buttonColumnWidth, GroupLayout.PREFERRED_SIZE)
                                                .addGap(0, 0, 0)
                                                .addComponent(scrollData, GroupLayout.DEFAULT_SIZE, 541, Short.MAX_VALUE)))
                                .addGap(0, 0, 0)
                                .addComponent(verticalScrollBar, GroupLayout.PREFERRED_SIZE, 17, GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(scrollButtons, GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE)
                                        .addComponent(verticalScrollBar, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(scrollData, GroupLayout.DEFAULT_SIZE, 412, Short.MAX_VALUE))
                                .addComponent(horizonalScrollBar, GroupLayout.PREFERRED_SIZE, 17, GroupLayout.PREFERRED_SIZE))
        );
        initializeComponents();
        revalidate();
        repaint();
    }



    private LCTable lCTable;
    private Color horizontalScrollBarColor;
    private Color verticalScrollBarColor;
    private Color gridColor = new Color(0,0,0,0);
    private RowButtons rowButtonTable;
    private JScrollPane scrollButtons;
    private JScrollPane scrollData;
    private JScrollBar horizonalScrollBar;
    private JScrollBar verticalScrollBar;
    
    /*Variables del Header Data Table*/
    private Color headerBackground = new Color(0, 102, 160); //si
    private Color headerForeground = new Color(248, 248, 248); //si
    private Font headerFont = new Font("Roboto Light", Font.PLAIN, 12); //si
    private Color headerHasFocus = new Color(0, 131, 206);//si
    private Color headerForegroundHasFocus = new Color(51, 51, 51);//si
    /*Variables de celdas Data Table*/
    private Color cellOneColor = new Color(172, 226, 255);
    private Color cellOneColorOnSelection = new Color(255, 242, 156);
    private Color cellNonEditableOneCell = new Color(151, 198, 224);
    private Color cellNonEditableOneCellSelection = new Color(117, 210, 221);
    private Color cellColor = new Color(235, 248, 250);
    private Color cellColor2 = new Color(230,242,244);
    private Color cellColorOnSelection = new Color(255, 200, 43);
    private Color fontColorOnSelection = new Color(56, 56, 56);
    private Color NonEditableCellColorOnSelection = new Color(221, 174, 37);
    private Color NonEditableCellColor = new Color(235, 235, 235);

    //RowButtons Colors
    private Color headerRowBackground = new Color(0, 102, 160); //si
    private Color headerRowHasFocus = new Color(0, 131, 206);//si
    private Color colorRowButtonSelected = new Color(146, 191, 236);
    private Color colorRowButton = new Color(255, 255, 255);

    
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
        this.rowButtonTable.setHeaderBackground(this.headerBackground);
        this.lCTable.setHeaderBackground(this.headerBackground);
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
        this.rowButtonTable.setForeground(this.headerForeground);
        this.lCTable.setHeaderForeground(this.headerForeground);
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
        lCTable.setHeaderFont(this.headerFont);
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
        this.rowButtonTable.setHeaderHasFocus(this.headerHasFocus);
        this.lCTable.setHeaderHasFocus(this.headerHasFocus);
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
        lCTable.setHeaderForegroundHasFocus(this.headerForegroundHasFocus);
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
        lCTable.setCellOneColor(cellOneColor);
      // this.cellOneColor = cellOneColor;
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
        lCTable.setCellOneColorOnSelection(this.cellOneColorOnSelection);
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
        lCTable.setCellColor(this.cellColor);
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
        lCTable.setCellColorOnSelection(this.cellColorOnSelection);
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
        lCTable.setFontColorOnSelection(this.fontColorOnSelection);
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
        lCTable.setNonEditableCellColorOnSelection(this.NonEditableCellColorOnSelection);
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
        lCTable.setNonEditableCellColor(this.NonEditableCellColor);
    }

    /**
     * @return the headerRowBackground
     */
    public Color getHeaderRowBackground() {
        return headerRowBackground;
    }

    /**
     * @param headerRowBackground the headerRowBackground to set
     */
    public void setHeaderRowBackground(Color headerRowBackground) {
        this.headerRowBackground = headerRowBackground;
    }

    /**
     * @return the headerRowHasFocus
     */
    public Color getHeaderRowHasFocus() {
        return headerRowHasFocus;
    }

    /**
     * @param headerRowHasFocus the headerRowHasFocus to set
     */
    public void setHeaderRowHasFocus(Color headerRowHasFocus) {
        this.headerRowHasFocus = headerRowHasFocus;
    }

    /**
     * @return the colorRowButtonSelected
     */
    public Color getColorRowButtonSelected() {
        return colorRowButtonSelected;
    }

    /**
     * @param colorRowButtonSelected the colorRowButtonSelected to set
     */
    public void setColorRowButtonSelected(Color colorRowButtonSelected) {
        this.colorRowButtonSelected = colorRowButtonSelected;
    }

    /**
     * @return the colorRowButton
     */
    public Color getColorRowButton() {
        return colorRowButton;
    }

    /**
     * @param colorRowButton the colorRowButton to set
     */
    public void setColorRowButton(Color colorRowButton) {
        this.colorRowButton = colorRowButton;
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
