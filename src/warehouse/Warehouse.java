package warehouse;
import java.util.Date;
import java.text.SimpleDateFormat;
/**
 * 仓库类
 */
public class Warehouse {
    private int id;
    private String name;
    private String location;
    private double capacity;
    private double currentStock;
    private Date establishDate;
    private int administratorId;
    public Warehouse(int id, String name, String location, double capacity, 
    		double currentStock, Date establishDate, int administratorId) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.currentStock = currentStock;
        this.establishDate = establishDate;
        this.administratorId = administratorId;
    }
    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public double getCapacity() {
        return capacity;
    }
    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }
    public double getCurrentStock() {
        return currentStock;
    }
    public void setCurrentStock(double currentStock) {
        this.currentStock = currentStock;
    }
    public Date getEstablishDate() {
        return establishDate;
    }
    public void setEstablishDate(Date establishDate) {
        this.establishDate = establishDate;
    }
    public int getAdministratorId() {
        return administratorId;
    }
    public void setAdministratorId(int administratorId) {
        this.administratorId = administratorId;
    }
    // 计算剩余容量
    public double getRemainingCapacity() {
        return capacity - currentStock;
    }
    // 计算使用年限(年)
    public int getUsageYears(Date currentDate) {
        long diffInMillis = currentDate.getTime() - establishDate.getTime();
        return (int) (diffInMillis / (1000L * 60 * 60 * 24 * 365));
    }
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return "仓库ID: "+id+",名称: "+name+",地点: "+location+",容量: "+capacity+",当前库存:"
        		+ " "+currentStock+",剩余容量: "+getRemainingCapacity()+",建立时间: "+sdf.format
        		(establishDate)+",管理员ID: "+administratorId;
    }
}