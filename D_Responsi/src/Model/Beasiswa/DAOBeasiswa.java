package Model.Beasiswa;

import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOBeasiswa implements InterfaceDAOBeasiswa{

    @Override
    public void insert(ModelBeasiswa m) {      
        try {
           String query = "INSERT INTO pendaftar"
                   + "(nama, jalur, nilai_ipk, nilai_portofolio, nilai_wawancara, nilai_akhir, status) "
                   + "VALUES (?,?,?,?,?,?,?)"; 
           PreparedStatement statement;
           statement = Connector.Connect().prepareStatement(query);
           statement.setString(1,m.getNama());
           statement.setString(2,m.getJalur());
           statement.setDouble(3,m.getNilai_ipk());
           statement.setDouble(4,m.getNilai_portofolio());
           statement.setDouble(5,m.getNilai_wawancara());
           statement.setDouble(6,m.getNilai_akhir());
           statement.setString(7,m.getStatus());
           statement.executeUpdate();
           statement.close();
        } catch (SQLException e) {
            System.out.println("Gagal Insert : " + e.getMessage());
        }
    }

    @Override
    public void update(ModelBeasiswa m) {
        try {
           String query = "Update pendaftar SET "
                   + "nama = ?, jalur = ?, nilai_ipk = ?, nilai_portofolio = ?, nilai_wawancara = ?, nilai_akhir = ?, status = ? "
                   + "WHERE id=?";
           PreparedStatement statement;
           statement = Connector.Connect().prepareStatement(query);
           statement.setString(1,m.getNama());
           statement.setString(2,m.getJalur());
           statement.setDouble(3,m.getNilai_ipk());
           statement.setDouble(4,m.getNilai_portofolio());
           statement.setDouble(5,m.getNilai_wawancara());
           statement.setDouble(6,m.getNilai_akhir());
           statement.setString(7,m.getStatus());
           statement.setInt(8, m.getId());
           statement.executeUpdate();
           statement.close();
        } catch (SQLException e) {
            System.out.println("Gagal Update : " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        try {
            String query = "DELETE FROM pendaftar WHERE id = ?;";
            PreparedStatement statement;
            statement = Connector.Connect().prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
            statement.close();
        } catch (SQLException e) {
            System.out.println("Gagal Delete : " + e.getMessage());
        }
    }

    @Override
    public List<ModelBeasiswa> getAll() {
        List<ModelBeasiswa> listBeasiswa = null;
        try {
            listBeasiswa = new ArrayList<>();
            Statement statement = Connector.Connect().createStatement();
            String query = "SELECT * FROM pendaftar;";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()) {
                ModelBeasiswa m = new ModelBeasiswa();
                m.setId(resultSet.getInt("id"));
                m.setNama(resultSet.getString("nama"));
                m.setJalur(resultSet.getString("jalur"));
                m.setNilai_ipk(resultSet.getDouble("nilai_ipk"));
                m.setNilai_portofolio(resultSet.getDouble("nilai_portofolio"));
                m.setNilai_wawancara(resultSet.getDouble("nilai_wawancara"));
                listBeasiswa.add(m); 
            }
        }catch(SQLException e) {
            System.out.println("Gagal Mengambil Data : " + e.getMessage());
        }
        return listBeasiswa;
    }
    
}
