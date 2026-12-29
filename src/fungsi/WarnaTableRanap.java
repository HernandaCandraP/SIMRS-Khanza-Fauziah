package fungsi;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.plaf.UIResource;
import javax.swing.table.DefaultTableCellRenderer;

public class WarnaTableRanap extends DefaultTableCellRenderer implements UIResource {
    private static final long serialVersionUID = 4L;
    private static final Color PUTIH = new Color(255, 255, 255);
    private static final Color ZEBRA = new Color(245, 250, 245); 

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (row % 2 == 1){
            component.setBackground(new Color(255,244,244));
            component.setForeground(new Color(50,50,50));
            if(table.getValueAt(row,21).toString().toLowerCase().trim().contains("validasi")){
                component.setBackground(new Color(220, 222, 245));
                component.setForeground(new Color(50,50,50));
            }
        }else{
            component.setBackground(new Color(255,255,255));
            component.setForeground(new Color(50,50,50));
            if(table.getValueAt(row,21).toString().toLowerCase().trim().contains("validasi")){
                component.setBackground(new Color(200, 202, 225));
                component.setForeground(new Color(50,50,50));
            }
        } 
        return component;
    }
}