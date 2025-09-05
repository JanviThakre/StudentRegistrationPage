package jdbcdemo;

import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;

public class SearchPage extends JFrame implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JFrame frame;
	JLabel rollLabel,nameLabel,addressLabel;
	JTextField rollField,nameField,addressField;
	JButton searchBtn,updateBtn, homeBtn;
	Connection con;
	PreparedStatement pst,pst1;
	ResultSet rs;
	SearchPage(){

        frame = new JFrame("Search Page");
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

        searchBtn = new JButton("Search");
        searchBtn.setBounds(30, 160, 80, 25);
        frame.add(searchBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(120, 160, 80, 25);
        frame.add(updateBtn);

        homeBtn = new JButton("Home");
        homeBtn.setBounds(210, 160, 70, 25);
        frame.add(homeBtn);


        frame.setVisible(true);

        searchBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        homeBtn.addActionListener(this);
        makeConnection();


}
	public void makeConnection() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","Janvi1","Janvi");
			JOptionPane.showMessageDialog(frame, "Database connected");
			pst=con.prepareStatement("Select * from Studentdetails where roll=?");
			pst1=con.prepareStatement("update Studentdetails set name =?,address=? where roll=?");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
    public  void actionPerformed(ActionEvent e){
		 if(e.getSource()==searchBtn)
		        {
					Integer a=Integer.parseInt(rollField.getText());
					String b=nameField.getText();
					String c=addressField.getText();
					if(a>0) {
						try {
							pst.setInt(1,a);
							rs =pst.executeQuery();
							if(rs.next())
							{
								JOptionPane.showMessageDialog(frame, " Search Successfull");
								nameField.setText(""+rs.getString(2));
								addressField.setText(""+rs.getString(3));
							}
							else
							{
								JOptionPane.showMessageDialog(frame, "Either rollno , name or address is incrorrect");
							}

						} catch (SQLException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						
					}
					

		}
		if(e.getSource()==updateBtn){
			   int a=Integer.parseInt(rollField.getText());
		       String b=nameField.getText();
			   String c=addressField.getText();

			try {
				pst1.setString(1, b);
				  pst1.setString(2, c);
				   pst1.setInt(3, a);
				   int res=pst1.executeUpdate();
					if(res>=1)
					{
						JOptionPane.showMessageDialog(frame,res+"  record is updated successfully");
					}
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				JOptionPane.showMessageDialog(frame," Error in  record  updation");

				e1.printStackTrace();
			}
			 

		}
		if(e.getSource()==homeBtn){
			this.setVisible(false);
			new HomePage();
		}
	}

    public static void main(String[] args) {
		new SearchPage();
	}
}
