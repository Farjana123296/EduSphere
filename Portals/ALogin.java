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



public class ALogin extends JFrame implements ActionListener
{
	
	JPanel panel;
	JLabel log,pass1,Tlogin,logB,back,pback,iback,id1,aback;
	JButton login;
	JTextField ifield;
	JPasswordField pfield;
	ImageIcon l,tl,awrite;
	Font myFont,mFont;
	Color sblue,black,white;
	
	public ALogin()
	{
		super("Admin Login ");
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
		
		l=new ImageIcon("Images/logBtn.png");
		logB = new JLabel(l);
		logB.setBounds(140,480,400,114);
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
		ifield.setBounds(235,285,285,40);
		ifield.setFont(mFont);
		ifield.setBorder(BorderFactory.createLineBorder(white));
		ifield.setOpaque(false);
		panel.add(ifield);
		
		id1= new JLabel(" ID :");
		id1.setBounds(175,285,60,40);
		id1.setFont(mFont);
		id1.setBackground(white);
		id1.setBorder(BorderFactory.createLineBorder(white));
		id1.setOpaque(false);
		panel.add(id1);
		
		pback =new JLabel();
		pback.setBounds(165,380,350,50);
		pback.setBorder(BorderFactory.createLineBorder(black));
		panel.add(pback);
		
		pfield=new JPasswordField("");
		pfield.setBounds(235,385,285,40);
		pfield.setFont(mFont);
		pfield.setBorder(BorderFactory.createLineBorder(white));
		pfield.setOpaque(false);
		panel.add(pfield);
		
		pass1= new JLabel(" pass :");
		pass1.setBounds(175,385,60,40);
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
			if(ae.getSource()==login)
			{
				String username=ifield.getText();
				String pass=pfield.getText();
				
				pass3 account=new pass3();

				
			 if(account.getAccount(username,pass))
					
					{
						JOptionPane.showMessageDialog(null,"Sucessfull");
								
						AReg e=new AReg();
				        e.setVisible(true);
				        this.setVisible(false);
						
					}
				
				else
				{
					JOptionPane.showMessageDialog(null,"Check Again");
			
				}
				
			}
	}

	
	
}