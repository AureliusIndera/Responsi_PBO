package Controller;

import Model.Beasiswa.*;
import View.Beasiswa.ViewData;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerBeasiswa {
    private ViewData view;
    private InterfaceDAOBeasiswa dao;
    private List<ModelBeasiswa> list;
    
    public ControllerBeasiswa(ViewData view) {
        this.view = view;
        this.dao = new DAOBeasiswa();
    }
    
    public void showAllData(){
        list = dao.getAll();
        ModelTable tableModel = new ModelTable(list);
        view.getTable().setModel(tableModel);
    }
    
    public void insertData() {
        try{
            String nama = view.getInputNama().trim();
            String jalur = view.getSelectedJalur();
            
            if(nama.isEmpty()) throw new Exception("Nama pendaftar tidak boleh kosong");
            
            double nilai_ipk = Double.parseDouble(view.getInputNilai_ipk());
            double nilai_portofolio = Double.parseDouble(view.getInputNilai_portofolio());
            double nilai_wawancara = Double.parseDouble(view.getInputNilai_wawancara());
            
            if(nilai_ipk < 0 || nilai_ipk > 100 || nilai_portofolio < 0 || nilai_portofolio > 100 || nilai_wawancara < 0 || nilai_wawancara > 100) {
                throw new Exception("Nilai harus diantara 0 - 100");
            }
            
            ModelBeasiswa m = new ModelBeasiswa();
            m.setNama(nama);
            m.setJalur(jalur);
            m.setNilai_ipk(nilai_ipk);
            m.setNilai_portofolio(nilai_portofolio);
            m.setNilai_wawancara(nilai_wawancara);
            
            dao.insert(m);
            JOptionPane.showMessageDialog(null, "Data pendaftar berhasil disimpan");
            showAllData();
            ciew.clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input harus berupa angka");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Peringatan : " + e.getMessage());
        }
    }
    
    public void updateData(int id) {
                try{
            String nama = view.getInputNama().trim();
            String jalur = view.getSelectedJalur();
            
            if(nama.isEmpty()) throw new Exception("Nama pendaftar tidak boleh kosong");
            
            double nilai_ipk = Double.parseDouble(view.getInputNilai_ipk());
            double nilai_portofolio = Double.parseDouble(view.getInputNilai_portofolio());
            double nilai_wawancara = Double.parseDouble(view.getInputNilai_wawancara());
            
            if(nilai_ipk < 0 || nilai_ipk > 100 || nilai_portofolio < 0 || nilai_portofolio > 100 || nilai_wawancara < 0 || nilai_wawancara > 100) {
                throw new Exception("Nilai harus diantara 0 - 100");
            }
            
            ModelBeasiswa m = new ModelBeasiswa();
            m.setNama(nama);
            m.setJalur(jalur);
            m.setNilai_ipk(nilai_ipk);
            m.setNilai_portofolio(nilai_portofolio);
            m.setNilai_wawancara(nilai_wawancara);
            
            dao.update(m);
            JOptionPane.showMessageDialog(null, "Data pendaftar berhasil disimpan");
            showAllData();
            ciew.clearForm();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Input harus berupa angka");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Peringatan : " + e.getMessage());
        }
    }
    
    public void deleteData(int id) {
        int confirm = JOptionPane.showConfirmDialog(null, "Apakah Anda yakin ingin menghapus data");
        if (confirm == JOptionPane.YES_OPTION) {
            dao.delete(id);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
            showAllData();
            view.clearForm();
        }
    }  
}
