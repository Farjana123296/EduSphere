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

public class about1 extends JFrame implements  ActionListener
{
	
	JPanel panel;
	JButton back;
	JLabel mBack,aus,meet,ffour;
	JLabel ani,aniId;
	JLabel avi,aviId;
	JLabel nasif,nasifId;
	JLabel farjana,farjanaId;
	ImageIcon logo;
	Font myFont,mFont,f,f1,font;
	Color sblue,black,white,purple;
	
	public about1()
	{
		super("About Us ");
		this.setSize(900,900);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		font = new Font("Abadi", Font.BOLD, 33);
		myFont = new Font("Goudy Stout", Font.PLAIN, 40);
		mFont = new Font("Dutch801 XBd BT", Font.PLAIN, 50);
		f=new Font("Dutch801 XBd BT", Font.PLAIN, 40);
		f1=new Font("Dutch801 XBd BT", Font.PLAIN, 30);
		
		white=new Color(225,255,255);
		sblue=new Color(225,246,255);
		black=new Color(0,0,0);
		purple=new Color(52,102, 102);
		
		aus=new JLabel("ABOUT US");
		aus.setBounds(300,60,300,50);
		aus.setFont(mFont);
		aus.setForeground(black);
		panel.add(aus);
		
		meet=new JLabel("Meet");
		meet.setBounds(375,150,100,50);
		meet.setFont(f);
		meet.setForeground(black);
		panel.add(meet);
		
		ffour=new JLabel("Fourmulaic Four");
		ffour.setBounds(50,200,800,80);
		ffour.setFont(myFont);
		ffour.setForeground(black);
		panel.add(ffour);
		
		ani=new JLabel("(1)Name : Anirudda Nath Bishnu");
		ani.setBounds(200,320,700,50);
		ani.setFont(f1);
		ani.setForeground(black);
		panel.add(ani);
		
		aniId =new JLabel("ID : 22-46115-1");
		aniId.setBounds(280,370,700,50);
		aniId.setFont(f1);
		aniId.setForeground(black);
		panel.add(aniId);
		
		avi=new JLabel("(2)Name : Avirupa Das");
		avi.setBounds(200,420,700,50);
		avi.setFont(f1);
		avi.setForeground(black);
		panel.add(avi);
		
		aviId =new JLabel("ID : 22-46080-1");
		aviId.setBounds(280,470,700,50);
		aviId.setFont(f1);
		aviId.setForeground(black);
		panel.add(aviId);
		
		nasif=new JLabel("(3)Name : MD Nasif Sadnan Chowdhury");
		nasif.setBounds(200,520,700,50);
		nasif.setFont(f1);
		nasif.setForeground(black);
		panel.add(nasif);
		
		nasifId =new JLabel("ID : 22-46118-1");
		nasifId.setBounds(280,570,700,50);
		nasifId.setFont(f1);
		nasifId.setForeground(black);
		panel.add(nasifId);
		
		farjana=new JLabel("(4)Name : Mahfuza Farjana");
		farjana.setBounds(200,620,700,50);
		farjana.setFont(f1);
		farjana.setForeground(black);
		panel.add(farjana);
		
		farjanaId =new JLabel("ID : 22-46080-1");
		farjanaId.setBounds(280,670,700,50);
		farjanaId.setFont(f1);
		farjanaId.setForeground(black);
		panel.add(farjanaId);
		
		back = new JButton("back");
		back.setBounds(250,760,400,50);
		back.setFont(font);
		back.setBackground(purple);
		back.setForeground(white);
		back.setBorder(BorderFactory.createLineBorder(purple));
		back.addActionListener(this);
		back.setOpaque(true);
		
		panel.add(back);
		
		
		mBack = new JLabel();
		mBack.setBounds(0,0,900,900);
		mBack.setBackground(sblue);
		mBack.setOpaque(true);
		panel.add(mBack);
		this.add(panel);
		
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==back)
		  {
			  catagory p=new catagory();
			  p.setVisible(true);
			  this.setVisible(false);
		  }
	
}
	
}