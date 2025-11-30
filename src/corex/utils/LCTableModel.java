package corex.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import javax.swing.table.AbstractTableModel;

/**
 * @author Michael F. Sánchez
 * @since 2024
 * @project Lyra Core+ ERP
 * @company SimpleCore Systems
 * @country Republic of Nicaragua * Table version 1.0 2025
 */
public class LCTableModel extends AbstractTableModel {

    private String[] columnNames; // Almacena los nombres de las columnas | Stores the column names
    private List<Object[]> data = new ArrayList<>(); // Almacena los datos de la tabla | Stores the table data
    private List<boolean[]> editableCells = new ArrayList<>(); // Indica qué celdas son editables | Indicates which cells are editable

    /**
     * Constructor que inicializa el modelo con un número de filas y nombres de
     * columnas.
     *
     * @param rows Número de filas iniciales. | Initial number of rows.
     * @param columnNames Arreglo con los nombres de las columnas. | Array with column names.
     */
    public LCTableModel(int rows, String[] columnNames) {
        this.columnNames = columnNames;
        initializeData(rows, columnNames.length);
        initializeEditableCells(rows, columnNames.length, (row, col) -> true);
    }

    /**
     * Constructor que inicializa el modelo con datos y nombres de columnas.
     *
     * @param matrix Matriz de datos. | Data matrix.
     * @param columnsNames Arreglo con los nombres de las columnas. | Array with
     * column names.
     */
    public LCTableModel(Object[][] matrix, String[] columnsNames) {
        this.columnNames = columnsNames;
        for (Object[] row : matrix) {
            if (row.length != columnsNames.length) {
                throw new IllegalArgumentException("All rows must have the same number of columns as the header.");
            }
            data.add(row);
        }
        initializeEditableCells(matrix.length, columnsNames.length, (row, col) -> false); // Por defecto no editable
    }

    public void setColumnNames(String[] columnNames) {
        this.columnNames = columnNames;
    }

    /**
     * Inicializa los datos de la tabla con cadenas vacías.
     *
     * @param rows Número de filas. | Number of rows.
     * @param columns Número de columnas. | Number of columns.
     */
    private void initializeData(int rows, int columns) {
        for (int i = 0; i < rows; i++) {
            Object[] row = new Object[columns];
            Arrays.fill(row, null); // Llena la fila con cadenas vacías | Fills the row with empty strings
            data.add(row);
        }
    }

    /**
     * Inicializa la condición de editabilidad de las celdas.
     *
     * @param rows Número de filas. | Number of rows.
     * @param columns Número de columnas. | Number of columns.
     * @param editabilityCondition Condición para determinar si una celda es
     * editable. | Condition to determine if a cell is editable.
     */
    private void initializeEditableCells(int rows, int columns, BiPredicate<Integer, Integer> editabilityCondition) {
        editableCells.clear();
        for (int i = 0; i < rows; i++) {
            boolean[] rowEditability = new boolean[columns];
            for (int j = 0; j < columns; j++) {
                rowEditability[j] = editabilityCondition.test(i, j);
            }
            editableCells.add(rowEditability);
        }
    }

    @Override
    public int getRowCount() {
        return data.size(); // Devuelve el número de filas en la tabla | Returns the number of rows in the table
    }

    @Override
    public int getColumnCount() {
        return columnNames.length; // Devuelve el número de columnas en la tabla | Returns the number of columns in the table
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return data.get(rowIndex)[columnIndex]; // Devuelve el valor de una celda específica | Returns the value of a specific cell
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        data.get(rowIndex)[columnIndex] = value; // Asigna un nuevo valor a la celda | Assigns a new value to the cell
        fireTableCellUpdated(rowIndex, columnIndex); // Notifica el cambio | Notifies the change
    }

    @Override
    public String getColumnName(int columnIndex) {
        return columnNames[columnIndex]; // Devuelve el nombre de la columna | Returns the column name
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return editableCells.get(rowIndex)[columnIndex]; // Indica si una celda es editable | Indicates if a cell is editable
    }

    /**
     * Establece la editabilidad de una celda específica.
     *
     * @param row Índice de la fila. | Row index.
     * @param col Índice de la columna. | Column index.
     * @param editable Indica si la celda es editable. | Indicates if the cell is editable.
     */
    public void setCellEditable(int row, int col, boolean editable) {
        editableCells.get(row)[col] = editable;
        fireTableCellUpdated(row, col); // Notifica el cambio | Notifies the change
    }

    /**
     * Establece una condición general de editabilidad para todas las celdas.
     *
     * @param editabilityCondition Condición de editabilidad. | Editability condition.
     */
    public void setEditableCondition(BiPredicate<Integer, Integer> editabilityCondition) {
        initializeEditableCells(data.size(), getColumnCount(), editabilityCondition);
        fireTableDataChanged(); // Notifica que los datos han cambiado | Notifies that the data has changed
    }

    /**
     * Actualiza los datos del modelo con una nueva lista de datos.
     *
     * @param newData Lista con los nuevos datos. | List with the new data.
     */
    public void setData(List<Object[]> newData) {
        if (newData.stream().anyMatch(row -> row.length != getColumnCount())) {
            throw new IllegalArgumentException("All rows must have the same number of columns as the table.");
        }
        this.data = newData;
        initializeEditableCells(newData.size(), getColumnCount(), (row, col) -> false);
        fireTableDataChanged(); // Notifica los cambios | Notifies the changes
    }

    /**
     * Agrega una nueva fila al modelo.
     *
     * @param newRow Arreglo con los valores de la nueva fila. | Array with the values of the new row.
     */
    public void addRow(Object[] newRow) {
        if (newRow.length != getColumnCount()) {
            throw new IllegalArgumentException("New row must have the same number of columns as the table.");
        }
        data.add(newRow);
        boolean[] newEditability = new boolean[getColumnCount()];
        editableCells.add(newEditability);
        fireTableRowsInserted(data.size() - 1, data.size() - 1); // Notifica la inserción | Notifies the insertion
    }

    /**
     * Agrega una fila vacía al modelo.
     */
    public void addRow() {
        Object[] emptyRow = new Object[getColumnCount()];
        Arrays.fill(emptyRow, null); // Llena la fila con cadenas vacías | Fills the row with empty strings
        addRow(emptyRow);
    }

    /**
     * Elimina una fila específica del modelo.
     *
     * @param row Índice de la fila a eliminar. | Index of the row to remove.
     */
    public void removeRow(int row) {
        if (row < 0 || row >= getRowCount()) {
            throw new IndexOutOfBoundsException("Row index " + row + " is out of bounds. Valid range: 0 to " + (getRowCount() - 1));
        }
        data.remove(row);
        editableCells.remove(row);
        fireTableRowsDeleted(row, row); // Notifica la eliminación | Notifies the deletion
    }

    /**
     * Limpia el contenido de la tabla, estableciendo todas las celdas como
     * null, pero manteniendo la cantidad de filas.
     */
    public void clearTable() {
        for (int i = 0; i < data.size(); i++) {
            Arrays.fill(data.get(i), null); // Establece todas las celdas como null | Sets all cells to null
        }
        fireTableDataChanged(); // Notifica los cambios en la tabla | Notifies changes in the table
    }
}