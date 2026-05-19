package Model.Beasiswa;
import java.util.List;

public interface InterfaceDAOBeasiswa {
    public void insert(ModelBeasiswa m);
    public void update(ModelBeasiswa m);
    public void delete(int id);
    public List<ModelBeasiswa>getAll();
}
