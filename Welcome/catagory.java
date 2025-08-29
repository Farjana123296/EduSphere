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

public class catagory extends JFrame implements ActionListener
{	JPanel panel;
	ImageIcon img;
	JLabel setting,inst,insBack;
	JButton combo,collegebtn,versitybtn,cancel,settings;
	Font myFont,mFont;
	Color purple,white;
	ImageIcon ins;
	
	public catagory()
	{
		super("institute catagory");
		this.setSize(680,700);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		myFont = new Font("Abadi", Font.BOLD, 33);
		mFont = new Font("FZShuTi", Font.BOLD, 70);
		
		purple=new Color(52,102, 102);
		white=new Color(255,255, 255);
		
		img = new ImageIcon("Images/st.jpg");
		setting = new JLabel(img);
		setting.setBounds(65,30,70,60);
		panel.add(setting);
		
		settings=new JButton("");
		settings.setBounds(65,30,70,60);
		settings.setOpaque(false);
		settings.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		settings.addActionListener(this);
		panel.add(settings);
		
		ins = new ImageIcon("Images/inst2.png");
		insBack = new JLabel(ins);
		insBack.setBounds(265,0,150,150);
		panel.add(insBack);
		
		inst = new JLabel("INSTiTuTiON");
		inst.setBounds(115,150,500,60);
		inst.setFont(mFont);
		panel.add(inst);

		
		
		combo = new JButton("Schools");
		combo.setBounds(65,300,550,80);
		combo.setFont(myFont);
		combo.setBackground(purple);
		combo.setForeground(white);
		combo.setBorder(BorderFactory.createLineBorder(purple));
		combo.setOpaque(true);
		combo.addActionListener(this);
		panel.add(combo);
		
		collegebtn =new JButton("Colleges");
		collegebtn.setBounds(65,400,550,80);
		collegebtn.setFont(myFont);
		collegebtn.setBackground(purple);
		collegebtn.setForeground(white);
		collegebtn.setBorder(BorderFactory.createLineBorder(purple));
		collegebtn.setOpaque(true);
		collegebtn.addActionListener(this);
		panel.add(collegebtn);
		
		versitybtn =new JButton("Universities");
		versitybtn.setBounds(65,500,550,80);
		versitybtn.setFont(myFont);
		versitybtn.setBackground(purple);
		versitybtn.setForeground(white);
		versitybtn.setBorder(BorderFactory.createLineBorder(purple));
		versitybtn.setOpaque(true);
		versitybtn.addActionListener(this);
		panel.add(versitybtn);
		
		
		this.add(panel);
		
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		
		{
		  if(ae.getSource()==versitybtn)
		  {
			  Institute p=new Institute();
			  p.setVisible(true);
			  this.setVisible(false);
		  }

		  if(ae.getSource()==collegebtn)
		  {
			  COLLEGE p=new COLLEGE();
			  p.setVisible(true);
			  this.setVisible(false);
		  }	
		  
		  if(ae.getSource()==combo)
		  {
			  school p=new school();
			  p.setVisible(true);
			  this.setVisible(false);
		  }

		  if(ae.getSource()==settings)
		  {
			  Settings p=new Settings();
			  p.setVisible(true);
			  this.setVisible(false);
		  }	
		  

		  else 
		  {
			  
		  }
		  
		}
		
	
		
			
			
		
	}

	
	
}