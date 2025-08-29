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


public class welcome extends JFrame implements  ActionListener
{
	
	JPanel panel;
	JLabel back,wPic,sPic,gBack,abus;
	JButton start,aboutus;
	ImageIcon welcome,software,get,aus;
	Font myFont,mFont;
	Color sblue,black,white,bg;
	
	public welcome()
	{
		super("Welcome ");
		this.setSize(680,700);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		myFont = new Font("Abadi", Font.PLAIN, 80);
		mFont = new Font("Abadi", Font.PLAIN, 15);
		
		white=new Color(225,255,255);
		sblue=new Color(225,246,255);
		black=new Color(0,0,0);
		bg=new Color(246,234,190);
		
		get=new ImageIcon("Images/Get.png");
		gBack = new JLabel(get);
		gBack.setBounds(190,505,300,80);
		panel.add(gBack);
		
		welcome=new ImageIcon("Images/unnamed.png");
		wPic = new JLabel(welcome);
		wPic.setBounds(90,30,500,202);
		panel.add(wPic);
		
		software=new ImageIcon("Images/logo.png");
		sPic = new JLabel(software);
		sPic.setBounds(215,230,250,250);
		panel.add(sPic);
		
		software=new ImageIcon("");
		sPic = new JLabel(software);
		sPic.setBounds(0,0,680,700);
		panel.add(sPic);
		
		back = new JLabel();
		back.setBounds(0,0,680,700);
		back.setBackground(bg);
		back.setOpaque(true);
		panel.add(back);
		
		
		start = new JButton();
		start.setBounds(190,505,300,80);
		start.setBorder(BorderFactory.createLineBorder(bg));
		start.setBackground(bg);
		start.setOpaque(false);
		start.addActionListener(this);
		panel.add(start);
		
		aboutus = new JButton();
		aboutus.setBounds(215,230,250,250);
		aboutus.setBorder(BorderFactory.createLineBorder(bg));
		aboutus.setBackground(bg);
		aboutus.setOpaque(false);
		aboutus.addActionListener(this);
		panel.add(aboutus);
		
		
		
		
		this.add(panel);
		
		
	}
	
	
	public void actionPerformed(ActionEvent ae)
	{
		
		
		{
		  if(ae.getSource()==start)
		  {
			  Login p=new Login();
			  p.setVisible(true);
			  this.setVisible(false);
		  }
		  
		 else if(ae.getSource()==aboutus)
		  {
			  about p=new about();
			  p.setVisible(true);
			  this.setVisible(false); 
			  
			  
		  }
		  else 
		  {
			  
		  }
		  
		}
	}
	
	
	

	
	
}