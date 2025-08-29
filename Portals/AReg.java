package Portals;
import java.lang.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import Vwebsite.*;
import Welcome.*;
import Class.*;
import Subjects.*;

public class AReg extends JFrame implements ActionListener
{
	
	JPanel panel;
	JLabel log,pass1,Tlogin,logB,back,pback,iback,id1,aback;
	JButton login;
	JTextField ifield,pfield;
	ImageIcon l,tl,awrite;
	Font myFont,mFont;
	Color sblue,black,white;
	
	public AReg()
	{
		super("Uniersity registration ");
		this.setSize(680,700);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		myFont = new Font("Abadi", Font.PLAIN, 80);
		mFont = new Font("Abadi", Font.PLAIN, 15);
		
		white=new Color(225,255,255);
		sblue=new Color(225,246,255);
		black=new Color(0,0,0);
		
		tl=new ImageIcon("Images/adminpic.png");
		Tlogin = new JLabel(tl);
		Tlogin.setBounds(265,20,150,150);
		panel.add(Tlogin);
		
		l=new ImageIcon("Images/reg.png");
		logB = new JLabel(l);
		logB.setBounds(190,480,300,80);
		panel.add(logB);
		
		awrite=new ImageIcon("Images/adminWrite.png");
		aback = new JLabel(awrite);
		aback.setBounds(261,190,158,70);
		panel.add(aback);
		
		
		iback =new JLabel();
		iback.setBounds(165,280,350,50);
		iback.setBorder(BorderFactory.createLineBorder(black));
		panel.add(iback);
		
		ifield=new JTextField("");
		ifield.setBounds(255,285,285,40);
		ifield.setFont(mFont);
		ifield.setBorder(BorderFactory.createLineBorder(white));
		ifield.setOpaque(false);
		panel.add(ifield);
		
		id1= new JLabel("ID :");
		id1.setBounds(175,285,100,40);
		id1.setFont(mFont);
		id1.setBackground(white);
		id1.setBorder(BorderFactory.createLineBorder(white));
		id1.setOpaque(false);
		panel.add(id1);
		
		pback =new JLabel();
		pback.setBounds(165,380,350,50);
		pback.setBorder(BorderFactory.createLineBorder(black));
		panel.add(pback);
		
		pfield=new JTextField("");
		pfield.setBounds(255,385,285,40);
		pfield.setFont(mFont);
		pfield.setBorder(BorderFactory.createLineBorder(white));
		pfield.setOpaque(false);
		panel.add(pfield);
		
		pass1= new JLabel("pass  :");
		pass1.setBounds(175,385,100,40);
		pass1.setFont(mFont);
		pass1.setBackground(white);
		pass1.setBorder(BorderFactory.createLineBorder(white));
		pass1.setOpaque(false);
		panel.add(pass1);
		
		back=new JLabel();
		back.setBounds(0,0,680,700);
		back.setBackground(white);
		back.setOpaque(true);
		panel.add(back);
		
		login = new JButton();
		login.setBounds(140,480,400,114);
		login.setBorder(BorderFactory.createLineBorder(white));
		login.setBackground(white);
		login.setOpaque(false);
		login.addActionListener(this);
		panel.add(login);
		
		
	    
		
		
		this.add(panel);
		
		
	}
	public void actionPerformed(ActionEvent ae)
	{
		
			if (ae.getSource()==login)
			{
				String name=ifield.getText();
				String pass=pfield.getText();
				
				if(name.isEmpty()||pass.isEmpty())
				{
					JOptionPane.showMessageDialog(null,"fill all");
				}
				
				else{
					Pass account=new Pass(name,pass);
					account.addaccount();
					JOptionPane.showMessageDialog(null,"added");
					
					ifield.setText("");
					pfield.setText("");
					
					
					welcome f2=new welcome();
				    f2.setVisible(true);
				    this.setVisible(false);
				}
			
		}
		
	}

	
	
}