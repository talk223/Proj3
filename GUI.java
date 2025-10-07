import java.awt.Color;
import javax.swing.*;
import java.io.FileInputStream;
import java.util.Properties;
import java.sql.*;

import com.mysql.cj.jdbc.MysqlDataSource;

public class GUI {
    public GUI(){
        JFrame frame = new JFrame("SQL CLIENT APPLICATION - (MJL - CNT 4714 - FALL 2025 - PROJECT 3)");
        JPanel topPanel = new JPanel();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 900);
        topPanel.setLayout(null);

        topPanel.setBackground(Color.GRAY);
        topPanel.setBounds(0, 0, 1200, 700);

       

    

        // URL properties dropdown -------------------------------------------------------------------------
        JLabel urlProperties = new JLabel("DB URL Properties");
        urlProperties.setForeground(Color.YELLOW);
        urlProperties.setBounds(10, 50, 162, 20);
        topPanel.add(urlProperties);

        String[] dbOptions = {"bikedb.properties", "project3.properties"};
        JComboBox<String> urlPropertiesDropdown = new JComboBox<>(dbOptions);
        urlPropertiesDropdown.setBounds(180, 50, 340, 25);
        topPanel.add(urlPropertiesDropdown);


        // User properties dropdown -------------------------------------------------------------------------
        JLabel userProperties = new JLabel("User Properties");
        userProperties.setForeground(Color.YELLOW);
        userProperties.setBounds(10, 100, 162, 20);
        topPanel.add(userProperties);

        String[] userOptions = {"root.properties", "client1.properties", "client2.properties"};
        JComboBox<String> userPropertiesDropdown = new JComboBox<>(userOptions);
        userPropertiesDropdown.setBounds(180, 100, 340, 25);
        topPanel.add(userPropertiesDropdown);


        //Username-------------------------------------------------------------------------------------------------------
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(Color.RED);
        usernameLabel.setBounds(10, 150, 165, 20);
        topPanel.add(usernameLabel);

        JTextField usernameField = new JTextField(20);
        usernameField.setBounds(120, 150, 400, 20);
        
        topPanel.add(usernameField);


        //Password-------------------------------------------------------------------------------------------------------------------------------------------------
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(Color.CYAN);
        passwordLabel.setBounds(10, 200, 175, 20);
        topPanel.add(passwordLabel);

        JTextField passwordField = new JTextField(20);
        passwordField.setBounds(120, 200, 400, 20);
        topPanel.add(passwordField);


        //SQL Command Field--------------------------------------------------------------------------------------------------------------------------------
        JLabel sqlCommandLabel = new JLabel("Enter an SQL Command");
        sqlCommandLabel.setForeground(Color.BLUE);
        sqlCommandLabel.setBounds(630, 20, 175, 20);
        topPanel.add(sqlCommandLabel);

        JTextArea sqlCommandArea = new JTextArea(5, 20); 
        sqlCommandArea.setBounds(630, 50, 450, 180);
        sqlCommandArea.setLineWrap(true);  
        sqlCommandArea.setWrapStyleWord(true);
        topPanel.add(sqlCommandArea);

        //Connection Buttons--------------------------------------------------------------------------------------------------------------------------------
        JButton connectionButton = new JButton("Connect to Database");
        connectionButton.setBounds(10, 250, 200, 30);
        topPanel.add(connectionButton);

        JButton disconnectButton = new JButton("Disconnect from Database");
        disconnectButton.setBounds(220, 250, 200, 30);
        topPanel.add(disconnectButton);

        connectionButton.addActionListener(e -> {
            String DBURL = urlPropertiesDropdown.getSelectedItem().toString();
            String user = usernameField.getText();
            String password = passwordField.getText();
            Properties properties = new Properties();
            
            FileInputStream in = null;
            MysqlDataSource dataSource = new MysqlDataSource(); 

            try {
                in = new FileInputStream("properties/" + DBURL);
                properties.load(in);
                dataSource.setURL(properties.getProperty("MYSQL_DB_URL"));
                dataSource.setUser(user);
                dataSource.setPassword(password);
                Connection connection = dataSource.getConnection();

                JLabel successLabel = new JLabel("Connected to " + dataSource.getURL());
                successLabel.setForeground(Color.GREEN); 
                successLabel.setBounds(10, 290, 300, 20);
                topPanel.add(successLabel);
                topPanel.revalidate(); 
                topPanel.repaint();    

            } catch (Exception s) {
                JOptionPane.showMessageDialog(frame, "Failed to connect to the database: " + s.getMessage());
                s.printStackTrace();
            }
        });


        //SQL Buttons--------------------------------------------------------------------------------------------------------------------------------
        JButton clearSQLButton = new JButton("Clear SQL Command");
        clearSQLButton.setBounds(630, 250, 200, 30);
        topPanel.add(clearSQLButton);

        JButton executeSQLButton = new JButton("Execute SQL Command");
        executeSQLButton.setBounds(880, 250, 200, 30);
        topPanel.add(executeSQLButton);

        executeSQLButton.addActionListener(e -> {
            String sqlCommand = sqlCommandArea.getText().trim();
            if (sqlCommand.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter an SQL command.");
                return;
            }
            
            JOptionPane.showMessageDialog(frame, "Executing SQL Command:\n" + sqlCommand);
        });


        //SQL execution result window--------------------------------------------------------------------------------------------------------------------------------
        JLabel sqlResultLabel = new JLabel("SQL Execution Result Window");
        sqlResultLabel.setForeground(Color.BLUE);
        sqlResultLabel.setBounds(10, 320, 200, 20);
        topPanel.add(sqlResultLabel);

        JTextArea sqlResultArea = new JTextArea(20, 50);
        sqlResultArea.setBounds(10, 350, 1070, 300);
        topPanel.add(sqlResultArea);
        sqlResultArea.setLineWrap(true);


        frame.setVisible(true);
        frame.add(topPanel);
        frame.setLayout(null);
    }
}
