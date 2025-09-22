package CarGoDrive;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class CarCardPN extends JPanel {

      public CarCardPN(String type) {
        // JPanel สำหรับใส่การ์ดรถยนต์
        JPanel cardListPanel = new JPanel();
        cardListPanel.setLayout(new GridLayout(0, 3, 20, 20)); // จัดเรียงเป็นตาราง 3 คอลัมน์
        cardListPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        cardListPanel.setBackground(Color.WHITE);

        // สร้างการ์ดตามประเภทที่กำหนด
        if (type.equals("cars")) {
            addCarCards(cardListPanel);
        } else if (type.equals("motorcycles")) {
            addMotorcycleCards(cardListPanel);
        }

        // ใช้ BorderLayout สำหรับ CarCardPN เพื่อเพิ่มพื้นที่ด้านบนสำหรับหัวข้อ
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        
        // JScrollPane ทำให้ cardListPanel เลื่อนได้
        JScrollPane scrollPane = new JScrollPane(cardListPanel);
        scrollPane.setBorder(null); // ลบเส้นขอบของ JScrollPane

        add(scrollPane, BorderLayout.CENTER);
    }
    
    // สร้างการ์ดรถยนต์
    private void addCarCards(JPanel panel) {
        panel.add(createCard("MITSUBISHI", "PAJERO SPORT", "899.- / Day"));
        panel.add(createCard("TOYOTA", "YARIS", "599.- / Day"));
        panel.add(createCard("FORD", "RAPTOR", "799.- / Day"));
        panel.add(createCard("TOYOTA", "ALPHARD", "1,199.- / Day"));
        panel.add(createCard("HONDA", "CIVIC", "699.- / Day"));
        panel.add(createCard("HONDA", "CIVIC", "699.- / Day"));
    }
    
    // สร้างการ์ดมอเตอร์ไซค์
    private void addMotorcycleCards(JPanel panel) {
        panel.add(createCard("HONDA", "WAVE125I", "299.- / Day"));
        panel.add(createCard("YAMAHA", "AEROX", "350.- / Day"));
        panel.add(createCard("HONDA", "FORZA 350", "599.- / Day"));
        panel.add(createCard("HONDA", "WAVE125I", "299.- / Day"));
        panel.add(createCard("YAMAHA", "AEROX", "350.- / Day"));
        panel.add(createCard("HONDA", "FORZA 350", "599.- / Day"));
       
    }

    private JPanel createCard(String brand, String model, String price) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        
        JPanel imagePlaceholder = new JPanel();
        imagePlaceholder.setPreferredSize(new Dimension(100, 160));
        imagePlaceholder.setBackground(Color.GRAY);
        card.add(imagePlaceholder, BorderLayout.CENTER);

        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setBackground(new Color(245, 245, 245));
        detailsPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JLabel brandLabel = new JLabel(brand);
        brandLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel modelLabel = new JLabel(model);
        modelLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priceLabel.setForeground(new Color(60, 179, 113));

        detailsPanel.add(brandLabel);
        detailsPanel.add(modelLabel);
        detailsPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        detailsPanel.add(priceLabel);

        card.add(detailsPanel, BorderLayout.SOUTH);

        return card;
    }
}