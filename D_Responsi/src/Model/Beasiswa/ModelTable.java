package Model.Beasiswa;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTable extends AbstractTableModel {
    private List<ModelBeasiswa> list;
    private String[] kolom = {"Id", "Nama", "Jalur", "IPK", "Portofolio", "Wawancara", "Nilai Akhir", "Status"};

    public ModelTable(List<ModelBeasiswa> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelBeasiswa m = list.get(rowIndex);
        switch(columnIndex) {
            case 0 : return m.getId();
            case 1 : return m.getNama();
            case 2 : return m.getJalur();
            case 3 : return String.format("%.1f",m.getNilai_ipk());
            case 4 : return String.format("%.1f",m.getNilai_portofolio());
            case 5 : return String.format("%.1f",m.getNilai_wawancara());
            case 6 : return String.format("%.1f",m.getNilai_akhir());
            case 7 : return m.getStatus();
            default : return null;
        }
    }
    public ModelBeasiswa getBeasiswaAt(int rowIndex) {
        return list.get(rowIndex);
    }
    
    
}
