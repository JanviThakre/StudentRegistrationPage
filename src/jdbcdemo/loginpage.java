package jdbcdemo;
import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;

public class loginpage extends JFrame implements ActionListener{

 /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
JLabel userLabel,passLabel;
JFrame frame;
  JTextField userField;
  JPasswordField passField ;
JButton loginBtn, exitBtn;
Connection con;
PreparedStatement pst;
ResultSet rs;


    loginpage() {
    	frame = new JFrame("login Page");
        frame.setSize(300, 200);
        frame.setLayout(null);

        userLabel = new JLabel("User ID:");
        userLabel.setBounds(30, 30, 80, 25);
        frame.add(userLabel);

        userField = new JTextField();
        userField.setBounds(100, 30, 150, 25);
        frame.add(userField);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 80, 25);
        frame.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(100, 70, 150, 25);
        frame.add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 120, 80, 25);
        frame.add(loginBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(150, 120, 80, 25);
        frame.add(exitBtn);

        loginBtn.addActionListener(this);
        exitBtn.addActionListener(this);
        makeConnection();
        frame.setVisible(true);
    }
public void makeConnection() {
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","Janvi1","Janvi");
		JOptionPane.showMessageDialog(frame, "Database connected");
		pst=con.prepareStatement("Select * from  UserDetail where username=? and password=?");
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	

}
    public void actionPerformed(ActionEvent e) {
    	if(e.getSource()==loginBtn) {
    		String c1=userField.getText();
    		String c2=passField.getText();
    		try {
				pst.setString(1, c1);
				pst.setString(2, c2);
				rs=pst.executeQuery();
				if(rs.next())
				{
					JOptionPane.showMessageDialog(frame, " Login Successfull");  
					this.setVisible(false);
					new HomePage();
				
				
				}
				else
				{
					JOptionPane.showMessageDialog(frame, "Either user name or password in incrorrect");
				}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				JOptionPane.showMessageDialog(frame,"Error is database connection");
				e1.printStackTrace();
			}
		}

    	
    	if(e.getSource()==exitBtn) {
    		this.setVisible(false);
    	}
    }
    
    
    public static void main(String[] args) {
		new loginpage();
	}
}
