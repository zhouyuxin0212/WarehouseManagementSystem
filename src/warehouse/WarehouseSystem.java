package warehouse;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.Scanner;

/**
 * 仓库管理系统
 */
 
public class WarehouseSystem {
	private Scanner scanner = new Scanner(System.in);
    private Connection connection;
    private static final String DB_URL = "jdbc:mysql://localhost:3306/warehouse_management";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "zhouyuxin"; 

    public WarehouseSystem() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/warehouse_management?useSSL=false";
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("数据库连接成功!");
        } catch (ClassNotFoundException e) {
            System.err.println("找不到MySQL JDBC驱动!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("数据库连接失败!");
            e.printStackTrace();
        }
    }
    /**
     * 添加仓库
     */
    public void addWarehouse() {
        try {
            System.out.println("\n--- 添加新仓库 ---");
            System.out.print("输入仓库名称: ");
            String name = scanner.nextLine();
            System.out.print("输入仓库位置: ");
            String location = scanner.nextLine();
            System.out.print("输入仓库容量: ");
            int capacity = Integer.parseInt(scanner.nextLine());
            
            String sql = "INSERT INTO warehouses (name, location, capacity) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, name);
                pstmt.setString(2, location);
                pstmt.setInt(3, capacity);
                int affectedRows = pstmt.executeUpdate();
                if (affectedRows > 0) {
                    System.out.println("仓库添加成功!");
                } else {
                    System.out.println("仓库添加失败!");
                }
            }
        } catch (SQLException e) {
            System.err.println("数据库操作出错: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("输入格式错误: 请输入有效的数字");
        }
    }

    /**
     * 添加入库记录
     */
    public void addStockInRecord() {
        try {
            System.out.println("\n--- 添加入库记录 ---");
            System.out.print("输入商品ID: ");
            int productId = Integer.parseInt(scanner.nextLine());
            System.out.print("输入入库数量: ");
            int quantity = Integer.parseInt(scanner.nextLine());
            System.out.print("输入操作员: ");
  String operator = scanner.nextLine();
            
            String sql = "INSERT INTO stock_in (product_id, quantity, in_time, operator) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setInt(1, productId);
                pstmt.setInt(2, quantity);
                pstmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
                pstmt.setString(4, operator);
                pstmt.executeUpdate();
                
                // 更新库存
                updateInventory(productId, quantity);
                System.out.println("入库记录添加成功!");
            }
        } catch (SQLException e) {
            System.err.println("数据库操作出错: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("输入格式错误: 请输入有效的数字");
        }
    }

    /**
     * 添加出库记录
     */
    public void addStockOutRecord() {
        try {
        	 System.out.println("\n--- 添加出库记录 ---");
             System.out.print("输入商品ID: ");
             int productId = Integer.parseInt(scanner.nextLine());
             System.out.print("输入出库数量: ");
             int quantity = Integer.parseInt(scanner.nextLine());
             System.out.print("输入操作员: ");
             String operator = scanner.nextLine();
             // 检查库存是否充足
             if (!checkInventory(productId, quantity)) {
                 System.out.println("库存不足，出库失败!");
                 return;
             }
             String sql = "INSERT INTO stock_out (product_id, quantity, out_time, operator) VALUES (?, ?, ?, ?)";
             try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                 pstmt.setInt(1, productId);
                 pstmt.setInt(2, -quantity);
                 pstmt.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
                 pstmt.setString(4, operator);
                 pstmt.executeUpdate();
                 updateInventory(productId, -quantity);
                 System.out.println("出库记录添加成功!");
             }
        } catch (SQLException e) {
            System.err.println("数据库操作出错: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("输入格式错误: 请输入有效的数字");
        }
    }

    /**
     * 更新库存
     */
    private void updateInventory(int productId, int quantity) throws SQLException {
        String sql = "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, quantity);
            pstmt.setInt(2, productId);
            pstmt.executeUpdate();
        }
    }

    /**
     * 检查库存是否充足
     */
    private boolean checkInventory(int productId, int required) throws SQLException {
        String sql = "SELECT stock_quantity FROM products WHERE product_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, productId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {  
                return rs.getInt("stock_quantity") >= required;
            }
            return false;
        }
    }

    /**
     * 查询库存
     */
    public void queryInventory() {
        try {
            System.out.println("\n--- 当前库存清单---");
            String sql = "SELECT p.product_id, p.product_name, p.stock_quantity, w.name AS warehouse_name " + 
                        "FROM products p JOIN warehouses w ON p.warehouse_id = w.id";
            
            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                
                // 修复格式化输出
                System.out.printf("%-8s %-20s %-12s %-15s%n", 
                    "商品ID", "商品名称", "库存数量", "所在仓库");
                System.out.println("--------------------------------------------------");
                
                while (rs.next()) {
                    System.out.printf("%-8d %-20s %-12d %-15s%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getInt("stock_quantity"),
                        rs.getString("warehouse_name"));
                }
            }
        } catch (SQLException e) {
            System.err.println("数据库查询出错：" + e.getMessage());
        }
    }

    /**
     * 显示主菜单
     */
    public void showMenu() {
        while (true) {
            System.out.println("\n===== 仓库管理系统 =====");
            System.out.println("1. 添加新仓库");
            System.out.println("2. 添加入库记录");
            System.out.println("3. 添加出库记录");
            System.out.println("4. 查询库存");
            System.out.println("5. 退出系统");
            System.out.print("请选择操作: ");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    addWarehouse();
                    break;
                case "2":
                    addStockInRecord();
                    break;
                case "3":   
                    addStockOutRecord();
                    break;
                case "4":
                    queryInventory();
                    break;
                case "5":
                    System.out.println("感谢使用仓库管理系统，再见!");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入!");
            }
        }
    }

    // 关闭数据库连接
    public void close() {
        try {
            if (connection != null) {
                connection.close();
                System.out.println("数据库连接已关闭");
            }
        } catch (SQLException e) {
            System.err.println("关闭连接时出错: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        WarehouseSystem system = new WarehouseSystem();
        Runtime.getRuntime().addShutdownHook(new Thread(system::close));
        system.showMenu();
    }
}
        