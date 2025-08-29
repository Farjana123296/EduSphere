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

public class SportalLogin extends JFrame implements ActionListener
{
	
	JPanel panel;
	JButton login;
	ImageIcon bpic;
	JLabel a1,id,pass,loglabel,logB,Log1,pass1,study;
	JTextField txtfield;
	JPasswordField pfield;
	Font myFont,mFont;
	Color mint,white,black,lblack;
	Border border;
	
	public SportalLogin()
	{
		super("Student's portal");
		this.setSize(1920,1080);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		mint = new Color(152,251,152);
		white = new Color(254, 251, 210);
		lblack = new Color(105, 105, 105);
		black = new Color(0, 0, 0);
		
		
		myFont = new Font("Times New Roman", Font.PLAIN, 80);
		mFont = new Font("Abadi", Font.PLAIN, 30);
		
				
		loglabel= new JLabel("Log In");
		loglabel.setBounds(855,180,290,90);
		loglabel.setBackground(mint);
		loglabel.setOpaque(true);
		loglabel.setFont(myFont);
		panel.add(loglabel);
		
		logB = new JLabel("");
		logB.setBounds(770,170,400,120);
		logB.setBorder(BorderFactory.createLineBorder(black));
		logB.setOpaque(false);
		panel.add(logB);
		
		id= new JLabel("Student ID");
		id.setBounds(680,400,250,60);
		id.setFont(mFont);
		panel.add(id);
		
		txtfield=new JTextField("");
		txtfield.setBounds(790,470,440,70);
		txtfield.setFont(mFont);
		txtfield.setBorder(BorderFactory.createLineBorder(white));
		txtfield.setOpaque(false);
		panel.add(txtfield);
		
		Log1= new JLabel(" ID    :");
		Log1.setBounds(680,465,560,80);
		Log1.setFont(mFont);
		Log1.setBackground(white);
		Log1.setBorder(BorderFactory.createLineBorder(lblack));
		Log1.setOpaque(true);
		panel.add(Log1);
		
		pass= new JLabel("Password");
		pass.setBounds(680,555,250,60);
		pass.setFont(mFont);
		panel.add(pass);
		
		pfield=new JPasswordField("");
		pfield.setBounds(790,630,440,70);
		pfield.setFont(mFont);
		pfield.setBorder(BorderFactory.createLineBorder(white));
		pfield.setOpaque(false);
		panel.add(pfield);
		
		pass1= new JLabel(" pass :");
		pass1.setBounds(680,625,560,80);
		pass1.setFont(mFont);
		pass1.setBackground(white);
		pass1.setBorder(BorderFactory.createLineBorder(lblack));
		pass1.setOpaque(true);
		panel.add(pass1);
		
		login =new JButton("Login");
		login.setBounds(875,730,170,60);
		login.setBackground(white);
		login.setFont(mFont);
		login.addActionListener(this);
		panel.add(login);
		
		
		
		a1 = new JLabel("");
		a1.setBounds(640,150,640,690);
		a1.setBackground(mint);
		a1.setOpaque(true);
		panel.add(a1);
		
		bpic = new ImageIcon("Images/study.jpg");
		study = new JLabel(bpic);
		study.setBounds(0,0,1920,1080);
		panel.add(study);
		
		
		
		
		
		this.add(panel);
	}
	
	public void actionPerformed(ActionEvent ae)
	{
			if(ae.getSource()==login)
			{
				String username=txtfield.getText();
				String pass=pfield.getText();
				
				pass2 account=new pass2();

				
			 if(account.getAccount(username,pass))
					
					{
						JOptionPane.showMessageDialog(null,"Sucessfull");
								
						classAIUB e=new classAIUB();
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









