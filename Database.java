import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Database extends JFrame {

    JTextField username;
    JPasswordField password;
    JButton login, clear;

    Database() {

        setTitle("Login Form");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        JPanel main = new JPanel(new GridLayout(1, 2));
        main.setBackground(new Color(240, 246, 255));

        // LEFT PANEL
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(new Color(240, 246, 255));

        ImageIcon img = new ImageIcon("image/recruitment.png");
        Image image = img.getImage().getScaledInstance(300, 250, Image.SCALE_SMOOTH);
        JLabel picture = new JLabel(new ImageIcon(image));
        picture.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel headingLine1 = new JLabel("Job Recruitment");
        headingLine1.setFont(new Font("Arial", Font.BOLD, 30));
        headingLine1.setForeground(new Color(10, 40, 110));
        headingLine1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel headingLine2 = new JLabel("Management System");
        headingLine2.setFont(new Font("Arial", Font.BOLD, 30));
        headingLine2.setForeground(new Color(10, 40, 110));
        headingLine2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel tagline = new JLabel("Find  •  Hire  •  Grow");
        tagline.setFont(new Font("Arial", Font.PLAIN, 22));
        tagline.setForeground(new Color(10, 40, 110));
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        left.add(Box.createVerticalGlue());
        left.add(picture);
        left.add(Box.createVerticalStrut(35));
        left.add(headingLine1);
        left.add(Box.createVerticalStrut(5));
        left.add(headingLine2);
        left.add(Box.createVerticalStrut(20));
        left.add(tagline);
        left.add(Box.createVerticalGlue());


        JPanel right = new JPanel();
        right.setLayout(null);
        right.setBackground(new Color(240, 246, 255));


        ImageIcon userImg = new ImageIcon("image/user.png");
        Image userImage = userImg.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH);
        JLabel userIcon = new JLabel(new ImageIcon(userImage));
        userIcon.setBounds(55, 132, 35, 35);

        username = new JTextField("admin");
        username.setFont(new Font("Arial", Font.BOLD, 22));
        username.setBounds(100, 125, 320, 50);


        ImageIcon lockImg = new ImageIcon("image/lock.png");
        Image lockImage = lockImg.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH);
        JLabel passIcon = new JLabel(new ImageIcon(lockImage));
        passIcon.setBounds(55, 207, 35, 35);

        password = new JPasswordField();
        password.setFont(new Font("Arial", Font.BOLD, 22));
        password.setText("1234");
        password.setBounds(100, 200, 320, 50);


        ImageIcon loginImg = new ImageIcon("image/login.png");
        Image loginImage = loginImg.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
        login = new JButton("Login", new ImageIcon(loginImage));
        login.setFont(new Font("Arial", Font.BOLD, 24));
        login.setForeground(Color.WHITE);
        login.setBackground(new Color(15, 75, 170));
        login.setBounds(60, 290, 360, 65);
        login.setIconTextGap(12);
        login.setFocusPainted(false);


        ImageIcon clearImg = new ImageIcon("image/clear.png");
        Image clearImage = clearImg.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
        clear = new JButton("Clear", new ImageIcon(clearImage));
        clear.setFont(new Font("Arial", Font.BOLD, 23));
        clear.setForeground(new Color(10, 35, 100));
        clear.setBackground(new Color(220, 233, 250));
        clear.setBounds(60, 385, 360, 65);
        clear.setIconTextGap(12);
        clear.setFocusPainted(false);


        login.addActionListener(e -> {
            String u = username.getText();
            String p = new String(password.getPassword());

            if (u.isEmpty() || p.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Please enter username and password"
                );
                return;
            }

            try {
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/recruitment_db", "root", "root"
                );
                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM users WHERE username = ? AND password = ?"
                );
                ps.setString(1, u);
                ps.setString(2, p);

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid username or password");
                }
                con.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
            }
        });

        clear.addActionListener(e -> {
            username.setText("");
            password.setText("");
        });

        right.add(userIcon);
        right.add(username);
        right.add(passIcon);
        right.add(password);
        right.add(login);
        right.add(clear);

        main.add(left);
        main.add(right);

        add(main, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Database();
    }
}
