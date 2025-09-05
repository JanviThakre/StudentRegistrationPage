package jdbcdemo;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;

public class DeletePage extends JFrame implements ActionListener{
	JFrame frame;
	JLabel rollLabel;
	JTextField rollField;
	JButton deleteBtn,homeBtn;
	Connection con;
	PreparedStatement pst;
	ResultSet rs;
	DeletePage(){

        frame = new JFrame("Delete Page");
        frame.setSize(300, 200);
        frame.setLayout(null);

        rollLabel = new JLabel("Roll:");
        rollLabel.setBounds(30, 40, 80, 25);
        frame.add(rollLabel);

        rollField = new JTextField();
        rollField.setBounds(100, 40, 150, 25);
        frame.add(rollField);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(60, 100, 80, 25);
        frame.add(deleteBtn);

        homeBtn = new JButton("Home");
        homeBtn.setBounds(160, 100, 80, 25);
        frame.add(homeBtn);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    
        deleteBtn.addActionListener(this);
        homeBtn.addActionListener(this);
       makeConnection();
        
	}
	public void makeConnection() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","Janvi1","Janvi");
			JOptionPane.showMessageDialog(frame, "Database connected");
			pst=con.prepareStatement("Delete From StudentDetails where roll=?");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==homeBtn) {
			this.setVisible(false);
			new HomePage();
		}
		if(e.getSource()==deleteBtn) {
			int z=Integer.parseInt(rollField.getText());
			try {
				pst.setInt(1, z);
				rs=pst.executeQuery();
				if(rs.next()) {
					JOptionPane.showMessageDialog(frame, " Delete Successfull");
				}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
		}
	}
	 public static void main(String[] args) {
			new DeletePage();
		}
	
	
    
}
