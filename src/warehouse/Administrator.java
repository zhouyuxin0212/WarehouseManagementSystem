package warehouse;
import java.util.Date;
/**
 * 管理员类，继承自Person
 */
public class Administrator extends Person {
    private int id;
    private int warehouseId;
    public Administrator(int id, String name, String gender, String hometown, Date birthDate, int warehouseId) {
        super(name, gender, hometown, birthDate);
        this.id = id;
        this.warehouseId = warehouseId;
    }
    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getWarehouseId() {
        return warehouseId;
    }
    public void setWarehouseId(int warehouseId) {
        this.warehouseId = warehouseId;
    }
    @Override
    public String toString() {
        return super.toString() + ", 仓库ID: " + warehouseId + ", ID: " + id;
    }
}