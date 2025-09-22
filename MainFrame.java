import CarGoDrive.CarCardPN; // สมมติว่าคลาสนี้มีอยู่และถูกต้อง
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

// ทำให้ MainFrame เป็น JFrame โดยตรงด้วยการ extends
public class MainFrame extends JFrame {

    // ย้ายตัวแปรที่ต้องใช้ร่วมกันในหลายเมธอดมาเป็น instance variables
    private Container cp;
    private JPanel dynamicPanel;
    private CarCardPN carPanel;
    private CarCardPN motorcyclePanel;
    private JComboBox<String> typeComboBox;

    public MainFrame() {
        // Constructor เรียกใช้เมธอดต่างๆ ตามลำดับ
        initial();      // 1. ตั้งค่าพื้นฐานของ Frame และ Layout หลัก
        setComponent(); // 2. สร้างและเพิ่ม Component ทั้งหมด
        Finally();      // 3. กำหนดค่าสุดท้ายและแสดงผล Frame
    }

    /**
     * เมธอดสำหรับตั้งค่าเริ่มต้นของ Frame และ Layout หลัก
     */
    public void initial() {
        // ตั้งชื่อ Frame ผ่าน super() ของ JFrame
        super.setTitle("GoDrive");

        // ดึง Content Pane และกำหนด Layout และสีพื้นหลัง
        cp = this.getContentPane();
        cp.setLayout(new BorderLayout(10, 10));
        cp.setBackground(new Color(235, 243, 250));
    }

    /**
     * เมธอดสำหรับสร้างและจัดวาง Components ทั้งหมด
     */
    public void setComponent() {
        // ======== 1. สร้าง Menu Panel (ด้านซ้าย) ========
        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(new Color(235, 243, 250));
        menu.setBorder(new EmptyBorder(25, 25, 25, 25));
        menu.setPreferredSize(new Dimension(200, 0));

        JLabel l1 = new JLabel("GoDrive");
        l1.setFont(new Font("Arial", Font.BOLD, 29));
        JLabel l2 = new JLabel("Home");
        l2.setFont(new Font("Arial", Font.BOLD, 18));
        JLabel l3 = new JLabel("Rent");
        l3.setFont(new Font("Arial", Font.BOLD, 18));

        menu.add(l1);
        menu.add(Box.createRigidArea(new Dimension(0, 40)));
        menu.add(l2);
        menu.add(Box.createRigidArea(new Dimension(0, 15)));
        menu.add(l3);

        // ======== 2. สร้าง Main Panel (ตรงกลาง) ========
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // -------- 2.1 Top Panel (ส่วนหัวสีน้ำเงิน) --------
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(0, 150));
        topPanel.setBackground(new Color(23, 56, 114));

        JPanel textpn = new JPanel();
        textpn.setOpaque(false);
        textpn.setLayout(new BoxLayout(textpn, BoxLayout.Y_AXIS));
        textpn.setBorder(new EmptyBorder(30, 20, 0, 20));
        topPanel.add(textpn, BorderLayout.EAST);

        // -------- 2.2 Center Content Panel (ส่วนกลางที่มี filter และ card) --------
        JPanel centerContentPanel = new JPanel(new BorderLayout());
        centerContentPanel.setBackground(Color.WHITE);
        
        // ------------ 2.2.1 Filter Panel (ส่วนเลือกประเภทรถ) ------------
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        filterPanel.setBackground(Color.WHITE);
        
        JLabel carTypeLabel = new JLabel("CarType");
        carTypeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        
        String[] vehicleTypes = {"Cars", "Motorcycles"};
        typeComboBox = new JComboBox<>(vehicleTypes);
        typeComboBox.setFont(new Font("Arial", Font.PLAIN, 16));

        filterPanel.add(carTypeLabel);
        filterPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        filterPanel.add(typeComboBox);

        // ------------ 2.2.2 Dynamic Panel (ส่วนที่แสดง Card สลับไปมา) ------------
        dynamicPanel = new JPanel(new CardLayout());
        carPanel = new CarCardPN("cars");
        motorcyclePanel = new CarCardPN("motorcycles");

        dynamicPanel.add(carPanel, "Cars");
        dynamicPanel.add(motorcyclePanel, "Motorcycles");

        // ======== 3. ประกอบ Panel ทั้งหมดเข้าด้วยกัน ========
        centerContentPanel.add(filterPanel, BorderLayout.NORTH);
        centerContentPanel.add(dynamicPanel, BorderLayout.CENTER);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerContentPanel, BorderLayout.CENTER);

        cp.add(menu, BorderLayout.WEST);
        cp.add(mainPanel, BorderLayout.CENTER);

        // ======== 4. เพิ่ม ActionListener ให้กับ ComboBox ========
        typeComboBox.addActionListener(e -> {
            CardLayout cl = (CardLayout)(dynamicPanel.getLayout());
            String selectedItem = (String) typeComboBox.getSelectedItem();
            cl.show(dynamicPanel, selectedItem); // โค้ดสั้นลงและทำงานเหมือนเดิม
        });
    }

    /**
     * เมธอดสำหรับตั้งค่าสุดท้ายของ Frame และทำให้มองเห็นได้
     */
    public void Finally() {
        this.setSize(900, 700);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

        // Popup 
        Popup popup = new Popup(this); 
        popup.setVisible(true);
    }
}