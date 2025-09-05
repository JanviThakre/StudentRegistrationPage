package jdbcdemo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class HomePage extends JFrame implements ActionListener {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	JFrame frame;
	JButton insertBtn,deleteBtn,searchBtn,displayBtn;


	HomePage(){

        frame = new JFrame("Home Page");
        frame.setSize(300, 250);
        frame.setLayout(null);

        insertBtn = new JButton("Insert");
        insertBtn.setBounds(100, 30, 100, 25);
        frame.add(insertBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(100, 70, 100, 25);
        frame.add(deleteBtn);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(100, 110, 100, 25);
        frame.add(searchBtn);

        displayBtn = new JButton("Display");
        displayBtn.setBounds(100, 150, 100, 25);
        frame.add(displayBtn);

        frame.setVisible(true);
		displayBtn.addActionListener(this);
        insertBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        searchBtn.addActionListener(this);
    }

  public void actionPerformed(ActionEvent e){
 if(e.getSource()==displayBtn)
        {
			this.setVisible(false);
			new loginpage();
		}

if(e.getSource()==insertBtn)
        {
			this.setVisible(false);
			new InsertPage();
		}

		if(e.getSource()==deleteBtn)
		        {
					this.setVisible(false);
					new DeletePage();
		}
		if(e.getSource()==searchBtn)
		        {
					this.setVisible(false);
					new SearchPage();
		}


}

    public static void main(String[] args) {
		new HomePage();
	}
}
