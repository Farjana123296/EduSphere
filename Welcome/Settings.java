package Welcome;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import Class.*;
import Vwebsite.*;
import Portals.*;
import Subjects.*;

public class Settings extends JFrame implements ActionListener
{
	
	JPanel panel;
	ImageIcon t1,t2,slogo;
	JLabel set,t,t0,ing,sback;
	JButton back,cancel,setting,teaminfo,contact;
	Font myFont,mFont;
	Color sblue;
	
	public Settings()
	{
		super("settings ");
		this.setSize(680,700);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		myFont = new Font("Abadi", Font.PLAIN, 28);
		mFont = new Font("Abadi", Font.PLAIN, 20);
		
		sblue=new Color(225,246,255);
		
		slogo = new ImageIcon("Images/setPic.png");
		sback = new JLabel(slogo);
		sback.setBounds(315,25,50,50);
		panel.add(sback);
		
	    set=new JLabel("Se");
		set.setBounds(225,150,40,50);
		set.setFont(myFont);
		panel.add(set);
		
		t1 = new ImageIcon("Images/T.png");
		t = new JLabel(t1);
		t.setBounds(255,135,70,72);
		panel.add(t);
		
		t2 = new ImageIcon("Images/T.png");
		t0 = new JLabel(t2);
		t0.setBounds(330,135,70,72);
		panel.add(t0);
		
		ing=new JLabel("ings");
		ing.setBounds(400,150,60,50);
		ing.setFont(myFont);
		panel.add(ing);
		
		setting=new JButton("Settings");
		setting.setBounds(190,250,300,50);
		setting.setFont(myFont);
		setting.setBackground(sblue);
		setting.addActionListener(this);
		setting.setBorder(BorderFactory.createLineBorder(sblue));
		setting.setOpaque(true);
		setting.addActionListener(this);
		panel.add(setting);
		
		teaminfo=new JButton("Team Information");
		teaminfo.setBounds(190,350,300,50);
		teaminfo.setFont(myFont);
		teaminfo.setBackground(sblue);
		teaminfo.setBorder(BorderFactory.createLineBorder(sblue));
		teaminfo.addActionListener(this);
		panel.add(teaminfo);
		
		contact =new JButton("Admin Log In");
		contact.setBounds(190,450,300,50);
		contact.setFont(myFont);
		contact.setBackground(sblue);
		contact.setBorder(BorderFactory.createLineBorder(sblue));
		contact.addActionListener(this);
		panel.add(contact);
		
		back=new JButton("back");
		back.setBounds(190,550,300,50);
		back.setFont(myFont);
		back.setBackground(sblue);
		back.setBorder(BorderFactory.createLineBorder(sblue));
		back.addActionListener(this);
		panel.add(back);
		
		
		
		this.add(panel);
		
		
	}
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==contact)
		  {
			  ALogin p=new ALogin();
			  p.setVisible(true);
			  this.setVisible(false);
		  }	
		  
		  if(ae.getSource()==back)
		  {
			  catagory p=new catagory();
			  p.setVisible(true);
			  this.setVisible(false);
		  }	
		
	    if(ae.getSource()==setting)
		{
			JOptionPane.showMessageDialog(this, "Sorry!!Setting is not available as it is developer version ");
		
		}
		
		if(ae.getSource()==teaminfo)
		{
			 about1 p=new about1();
			  p.setVisible(true);
			  this.setVisible(false); 
		}
		
		else
		{
			
		}
	}
	
	
	
}