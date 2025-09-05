package jdbcdemo;
import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;



public class InsertPage extends JFrame implements ActionListener {

	/**
	 * 
	 */
	private static final long serialVersionUID = -551336244838409112L;
	JFrame frame;
	JLabel rollLabel,nameLabel,addressLabel;
	JTextField rollField,nameField,addressField;
	JButton insertBtn,clearBtn,homeBtn;
	Connection con;
	PreparedStatement pst;
	InsertPage(){

        frame = new JFrame("Insert Page");
        frame.setSize(300, 300);
        frame.setLayout(null);

        rollLabel = new JLabel("Roll:");
        rollLabel.setBounds(30, 30, 80, 25);
        frame.add(rollLabel);

        rollField = new JTextField();
        rollField.setBounds(100, 30, 150, 25);
        frame.add(rollField);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 70, 80, 25);
        frame.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(100, 70, 150, 25);
        frame.add(nameField);

        addressLabel = new JLabel("Address:");
        addressLabel.setBounds(30, 110, 80, 25);
        frame.add(addressLabel);

        addressField = new JTextField();
        addressField.setBounds(100, 110, 150, 25);
        frame.add(addressField);

        insertBtn = new JButton("Insert");
        insertBtn.setBounds(30, 160, 80, 25);
        frame.add(insertBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(120, 160, 80, 25);
        frame.add(clearBtn);

        homeBtn = new JButton("Home");
        homeBtn.setBounds(210, 160, 70, 25);
        frame.add(homeBtn);
        
        insertBtn.addActionListener(this);
        clearBtn.addActionListener(this);
        homeBtn.addActionListener(this);
        
        makeConnection();

        frame.setVisible(true);
    }
	public void makeConnection() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","Janvi1","Janvi");
			JOptionPane.showMessageDialog(frame, "Database connected");
			pst=con.prepareStatement("Insert into StudentDetails values(?,?,?)");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
	
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==insertBtn) {
			
			try {
				
				String b1=nameField.getText();
				int b2 = Integer.parseInt(rollField.getText());
				String b3=addressField.getText();
				pst.setInt(1, b2);
				pst.setString(2, b1);
				pst.setString(3,b3);
				int res=pst.executeUpdate();
				if(res>=1)
				{
					JOptionPane.showMessageDialog(frame,res+"  record is inserted successfully");

			}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
		}
		if(e.getSource()==clearBtn) {
			rollField.setText("");
			nameField.setText("");
			addressField.setText("");
		}
		if(e.getSource()==homeBtn) {
			this.setVisible(false);
			new HomePage();
			
		}
	}
	 public static void main(String[] args) {
			new InsertPage();
		}
    

	
}
