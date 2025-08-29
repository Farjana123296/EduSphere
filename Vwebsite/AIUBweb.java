package Vwebsite;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import Welcome.*;
import Class.*;
import Portals.*;
import Subjects.*;


public class AIUBweb extends JFrame implements MouseListener, ActionListener
{
	
	JPanel panel;
	JLabel a,a1,moto,m1,m2,m3,m4,m5,m6,m7,UButton;
	JLabel d1,d2,d3,d4,d5,d6,d7,bb1,vName;
	ImageIcon bpic,bback,alogo;
	Font myFont,mFont,MFont,MyFont,vFont;
	JButton about,onCampus,clubs,facilities,login,faculties;
	Color mint,white,black,lblack,blue;
	
	public AIUBweb()
	{
		super("AIUB");
		this.setSize(1920,1080);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		myFont = new Font("Times New Roman", Font.PLAIN, 70);
		mFont = new Font("Times New Roman", Font.PLAIN, 20);
		MFont = new Font("Times New Roman", Font.PLAIN, 30);
		MyFont = new Font("Abadi", Font.PLAIN, 30);
		vFont = new Font("Times New Roman", Font.PLAIN, 120);
		
		
		mint = new Color(152,251,152);
		white = new Color(255, 255, 255);
		lblack = new Color(105, 105, 105);
		black = new Color(0, 0, 0);
		blue = new Color(48,25, 52);
		
		vName = new JLabel("AIUB");
		vName.setBounds(200,30,500,150);
		vName.setFont(vFont);
		vName.setForeground(white);
		vName.setBackground(blue);
		vName.setOpaque(true);
		panel.add(vName);
		
		
		d2 = new JLabel("");
		d2.setBounds(765,204,2,42);
		d2.setBackground(lblack);
		d2.setOpaque(true);
		panel.add(d2);
		
		d3 = new JLabel("");
		d3.setBounds(981,204,2,42);
		d3.setBackground(lblack);
		d3.setOpaque(true);
		panel.add(d3);
		
		d4 = new JLabel("");
		d4.setBounds(1196,204,2,42);
		d4.setBackground(lblack);
		d4.setOpaque(true);
		panel.add(d4);
		
		d5 = new JLabel("");
		d5.setBounds(1411,204,2,42);
		d5.setBackground(lblack);
		d5.setOpaque(true);
		panel.add(d5);
		
		d6 = new JLabel("");
		d6.setBounds(1626,204,2,42);
		d6.setBackground(lblack);
		d6.setOpaque(true);
		panel.add(d6);
		
		about = new JButton("About");
		about.setBounds(552,190,216,70);
		about.setFont(MyFont);
		about.setBorder(BorderFactory.createLineBorder(white));
		about.setBackground(white);
		about.setOpaque(false);
		about.addActionListener(this);
		panel.add(about);
		
		
		onCampus = new JButton("On Campus");
		onCampus.setBounds(768,190,216,70);
		onCampus.setFont(MyFont);
		onCampus.setBorder(BorderFactory.createLineBorder(white));
		onCampus.setBackground(white);
		onCampus.setOpaque(false);
		onCampus.addActionListener(this);
		panel.add(onCampus);
		
		faculties = new JButton("Faculties");
		faculties.setBounds(984,190,216,70);
		faculties.setBorder(BorderFactory.createLineBorder(white));
		faculties.setFont(MyFont);
		faculties.setBackground(white);
		faculties.setOpaque(false);
		faculties.addActionListener(this);
		panel.add(faculties);
		
		clubs = new JButton("Clubes");
		clubs.setBounds(1200,190,216,70);
		clubs.setFont(MyFont);
		clubs.setBorder(BorderFactory.createLineBorder(white));
		clubs.setBackground(white);
		clubs.setOpaque(false);
		clubs.addActionListener(this);
		panel.add(clubs);
		
		facilities = new JButton("facilities");
		facilities.setBounds(1416,190,216,70);
		facilities.setFont(MyFont);
		facilities.setBorder(BorderFactory.createLineBorder(white));
		facilities.setBackground(white);
		facilities.setOpaque(false);
		facilities.addMouseListener(this);
		facilities.addActionListener(this);
		panel.add(facilities);
		
		login = new JButton("Login");
		login.setBounds(1632,190,216,70);
		login.setFont(MyFont);
		login.setBorder(BorderFactory.createLineBorder(white));
		login.setBackground(white);
		login.setOpaque(false);
		login.addMouseListener(this);
		login.addActionListener(this);
		panel.add(login);
		
		UButton = new JLabel("");
		UButton.setBounds(550,190,1300,70);
		UButton.setBackground(white);
		UButton.setOpaque(true);
		panel.add(UButton);
		
		
		m1 = new JLabel("Welcome to AIUB");
		m1.setBounds(280,430,680,30);
		m1.setFont(mFont);
		m1.setBackground(white);
		m1.setOpaque(true);
		panel.add(m1);
		
		m2 = new JLabel("Where, leaders are");
		m2.setBounds(280,460,680,85);
		m2.setFont(myFont);
		m2.setBackground(white);
		m2.setOpaque(true);
		panel.add(m2);
		
		m3 = new JLabel("created.");
		m3.setBounds(280,545,680,85);
		m3.setFont(myFont);
		m3.setBackground(white);
		m3.setOpaque(true);
		panel.add(m3);
		
		d1 = new JLabel("");
		d1.setBounds(280,630,650,5);
		d1.setBackground(black);
		d1.setOpaque(true);
		panel.add(d1);
		
		m5 = new JLabel("The primordial goal of the program is,to produce future");
		m5.setBounds(280,680,680,40);
		m5.setFont(MFont);
		m5.setBackground(white);
		m5.setOpaque(true);
		panel.add(m5);
		
		m6 = new JLabel("leaders of competent economists ready to respond to");
		m6.setBounds(280,730,680,40);
		m6.setFont(MFont);
		m6.setBackground(white);
		m6.setOpaque(true);
		panel.add(m6);
		
		m7 = new JLabel("the increasing demand of the economic sector.");
		m7.setBounds(280,780,680,30);
		m7.setFont(MFont);
		m7.setBackground(white);
		m7.setOpaque(true);
		panel.add(m7);
		
		
		moto = new JLabel("");
		moto.setBounds(240,350,740,600);
		moto.setBackground(white);
		moto.setOpaque(true);
		panel.add(moto);
		
		alogo = new ImageIcon("Images/AIUB.png");
		m4 = new JLabel(alogo);
		m4.setBounds(30,30,150,150);
		panel.add(m4);
		
		bpic = new ImageIcon("Images/aiubINT.jpg");
		a = new JLabel(bpic);
		a.setBounds(740,280,1252,745);
		panel.add(a);
		
		bback = new ImageIcon("Images/aiub1.jpg");
		bb1= new JLabel(bback);
		bb1.setBounds(0,220,1920,860);
		panel.add(bb1);
		
		
		d7 = new JLabel("");
		d7.setBounds(0,0,1920,220);
		d7.setBackground(blue);
		d7.setOpaque(true);
		panel.add(d7);
		
		this.add(panel);
	}
	
	public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource()==login)
		{
			login.setBackground(Color.RED);
			login.setForeground(Color.BLACK);
		}
		else if(me.getSource()==facilities)
		{
			facilities.setBackground(Color.BLUE);
			facilities.setForeground(Color.BLACK);
		}
		else
		{
			
		}
	}
	
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource()==login)
		{
			login.setBackground(Color.RED);
			login.setForeground(Color.BLACK);
		}
		else if(me.getSource()==facilities)
		{
			facilities.setBackground(Color.ORANGE);
			facilities.setForeground(Color.BLACK);
		}
	}
	
	
	
	public void actionPerformed(ActionEvent ae)
	{
		
		
		{
		  if(ae.getSource()==login)
		  {
			  SportalLogin p=new SportalLogin();
			  p.setVisible(true);
			  this.setVisible(false);
		  }	
		  
		 if(ae.getSource()==facilities)
		  {
			  JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
	
		  }
		  if(ae.getSource()==clubs)
		  {
			  JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
	
		  }
		  if(ae.getSource()==faculties)
		  {
			  JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
	
		  }
		  if(ae.getSource()==onCampus)
		  {
			  JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
	
		  }
		  if(ae.getSource()==about)
		  {
			  JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
	
		  }
		  
		  
		  
		  else 
		  {
			  
		  }
		  
		}
	}
	

	
	
	
}
