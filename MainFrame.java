import CarGoDrive.CarCardPN;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class MainFrame {

    private JPanel dynamicPanel;
    private CarCardPN carPanel;
    private CarCardPN motorcyclePanel;
    private JComboBox<String> typeComboBox;

    public MainFrame() {

        JFrame f = new JFrame("GoDrive");
        Container cp = f.getContentPane();
        cp.setLayout(new BorderLayout(10, 10));
        cp.setBackground(new Color(235, 243, 250));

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
        menu.add(Box.createRigidArea(new Dimension(0, 30)));
       

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BorderLayout());
        topPanel.setPreferredSize(new Dimension(0, 150));
        topPanel.setBackground(new Color(23, 56, 114));

        JPanel textpn = new JPanel();
        textpn.setOpaque(false);
        textpn.setLayout(new BoxLayout(textpn, BoxLayout.Y_AXIS));
        textpn.setBorder(new EmptyBorder(30, 20, 0, 20));
        
        topPanel.add(textpn, BorderLayout.EAST);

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


        dynamicPanel = new JPanel(new CardLayout());

        carPanel = new CarCardPN("cars");
        motorcyclePanel = new CarCardPN("motorcycles");

        dynamicPanel.add(carPanel, "Cars");
        dynamicPanel.add(motorcyclePanel, "Motorcycles");

        JPanel centerContentPanel = new JPanel(new BorderLayout());
        centerContentPanel.setBackground(Color.WHITE);
        centerContentPanel.add(filterPanel, BorderLayout.NORTH);
        centerContentPanel.add(dynamicPanel, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerContentPanel, BorderLayout.CENTER);

        cp.add(menu, BorderLayout.WEST);
        cp.add(mainPanel, BorderLayout.CENTER);

        typeComboBox.addActionListener(e -> {
            CardLayout cl = (CardLayout)(dynamicPanel.getLayout());
            String selectedItem = (String) typeComboBox.getSelectedItem();
            if ("Cars".equals(selectedItem)) {
                cl.show(dynamicPanel, "Cars");
            } else if ("Motorcycles".equals(selectedItem)) {
                cl.show(dynamicPanel, "Motorcycles");
            }
        });

        f.setSize(900, 700);
        f.setLocationRelativeTo(null);
        f.setResizable(false);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     
        Popup popup = new Popup(f);
        popup.setVisible(true);
    }
}