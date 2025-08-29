    package Subjects;
	import java.lang.*;
	import java.awt.*;
	import javax.swing.*;
	import javax.swing.border.*;
	import java.awt.event.*;
	import Class.*;
import Vwebsite.*;
import Portals.*;
import Welcome.*;

	public class Math3 extends JFrame implements MouseListener, ActionListener
	{	
	
		JPanel panel;
		JButton s1,s2,s3,s4,s5;
		ImageIcon alogo,aback,ppic,spic,call,vcall;
		JLabel vName,vlogo,vback,Hpic,sback,callBack,vcBack;
		JLabel a1,b1,b2,b3,b4;
		JLabel cBack,deb1,deb2,deb3,deb4;
		JLabel name,routine,t2,t1,time,cType,c1,c2,rNO,r1,r2,courses;	
		Font myFont,mFont,aiub,button;
		Color gray,white,sblue,color1,blue,sgray,black,purple;
		
		
		
		public Math3()
		{
			super("AIUB");
			this.setSize(1920,1080);
					
			panel=new JPanel();
			panel.setLayout(null);
			
			myFont = new Font("Abadi", Font.PLAIN, 30);
			mFont=new Font("Abadi", Font.PLAIN, 23);
			aiub =new Font("Times New Roman",Font.PLAIN,150);
			
			black = new Color(0, 0, 0);
			gray = new Color(105, 105, 105);
			white = new Color(255, 255, 255);
			sblue =new Color(225,246,255);
			color1=new Color(204,255,255);
			blue=new Color(234,235,240);
			sgray=new Color(192,193,196);
			purple=new Color(52,102, 102);
			
			alogo = new ImageIcon("Images/AIUB.png");
			vlogo = new JLabel(alogo);
			vlogo.setBounds(75,75,150,150);
			panel.add(vlogo);
			
			a1 = new JLabel("");
			a1.setBounds(300,100,4,100);
			a1.setBackground(gray);
			a1.setOpaque(true);
			panel.add(a1);
			
			vName = new JLabel("AIUB");
			vName.setBounds(350,75,400,150);
			vName.setFont(aiub);
			vName.setForeground(white);
			panel.add(vName);
			
			ppic = new ImageIcon("Images/pPic.jpg");
			Hpic = new JLabel(ppic);
			Hpic.setBounds(50,450,225,225);
			panel.add(Hpic);
			
			b2 = new JLabel("COMPLEX VARIABLE,LAPLACE & Z-TRANSFORMATION");
			b2.setBounds(75,300,800,100);
			b2.setFont(myFont);
			panel.add(b2);
			
			callBack = new JLabel("");
			callBack.setBounds(1000,325,50,50);
			callBack.setBackground(gray);
			callBack.setOpaque(true);
			panel.add(callBack);
			
			vcBack = new JLabel("");
			vcBack.setBounds(1075,325,50,50);
			vcBack.setBackground(gray);
			vcBack.setOpaque(true);
			panel.add(vcBack);
			
			b3 = new JLabel("");
			b3.setBounds(0,300,1200,100);
			b3.setBackground(sgray);
			b3.setOpaque(true);
			panel.add(b3);
			
			
			name = new JLabel("DR.DILRUBA YASMIN");
			name.setBounds(13,675,325,75);
			name.setFont(myFont);
			name.setForeground(white);
			panel.add(name);
			
			b4 = new JLabel("");
			b4.setBounds(0,400,350,350);
			b4.setBackground(purple);
			b4.setOpaque(true);
			panel.add(b4);
			
			routine = new JLabel("Class Routine");
			routine.setBounds(650,425,500,50);
			routine.setFont(myFont);
			panel.add(routine);
			
			time = new JLabel("Time");
			time.setBounds(380,500,500,50);
			time.setFont(myFont);
			panel.add(time);
			
			t1 = new JLabel("Tue 12:30 PM - Tue 2:00 PM");
			t1.setBounds(380,575,500,50);
			t1.setFont(mFont);
			panel.add(t1);
			
			t2 = new JLabel("Sun 12:30 PM - Sun 2:00 PM");
			t2.setBounds(380,625,500,50);
			t2.setFont(mFont);
			panel.add(t2);
			
			cType = new JLabel("Class Type");
			cType.setBounds(700,500,500,50);
			cType.setFont(myFont);
			panel.add(cType);
			
			c1 = new JLabel("Theory");
			c1.setBounds(700,575,500,50);
			c1.setFont(mFont);
			panel.add(c1);
			
			c2 = new JLabel("Theory");
			c2.setBounds(700,625,500,50);
			c2.setFont(mFont);
			panel.add(c2);
			
			rNO = new JLabel("Room No");
			rNO.setBounds(950,500,500,50);
			rNO.setFont(myFont);
			panel.add(rNO);
			
			r1 = new JLabel("2111");
			r1.setBounds(950,575,500,50);
			r1.setFont(mFont);
			panel.add(r1);
			
			r2 = new JLabel("2111");
			r2.setBounds(950,625,500,50);
			r2.setFont(mFont);
			panel.add(r2);
			
			deb1= new JLabel("");
			deb1.setBounds(1300,528,540,4);
			deb1.setBackground(sgray);
			deb1.setOpaque(true);
			panel.add(deb1);
			
			deb2= new JLabel("");
			deb2.setBounds(1300,608,540,4);
			deb2.setBackground(sgray);
			deb2.setOpaque(true);
			panel.add(deb2);
			
			deb3= new JLabel("");
			deb3.setBounds(1300,688,540,4);
			deb3.setBackground(sgray);
			deb3.setOpaque(true);
			panel.add(deb3);
			
			deb4= new JLabel("");
			deb4.setBounds(1300,768,540,4);
			deb4.setBackground(sgray);
			deb4.setOpaque(true);
			panel.add(deb4);
			
			courses = new JLabel("Lectures");
			courses.setBounds(1525,370,200,80);
			courses.setBackground(purple);
			courses.setForeground(white);
			courses.setFont(mFont);
			courses.setOpaque(true);
			panel.add(courses);
			
			s1 =new JButton("BOX Zip");
			s1.setBounds(1225,450,670,80);
			s1.setBackground(purple);
			s1.setForeground(white);
			s1.setBorder(BorderFactory.createLineBorder(purple));
			s1.setOpaque(false);
			s1.setFont(mFont);
			s1.addMouseListener(this);
			s1.addActionListener(this);
			panel.add(s1);
			
			s2 =new JButton("Lecture 1.1");
			s2.setBounds(1225,530,670,80);
			s2.setBackground(purple);
			s2.setForeground(white);
			s2.setBorder(BorderFactory.createLineBorder(purple));
			s2.setOpaque(false);
			s2.setFont(mFont);
			s2.addMouseListener(this);
			s2.addActionListener(this);
			panel.add(s2);
			
			s3 =new JButton("Lecture 1.2");
			s3.setBounds(1225,610,670,80);
			s3.setBackground(purple);
			s3.setForeground(white);
			s3.setBorder(BorderFactory.createLineBorder(purple));
			s3.setOpaque(false);
			s3.setFont(mFont);
			s3.addMouseListener(this);
			s3.addActionListener(this);
			panel.add(s3);
			
			
			s4 =new JButton("Lecture 1.3");
			s4.setBounds(1225,690,670,80);
			s4.setBackground(purple);
			s4.setForeground(white);
			s4.setBorder(BorderFactory.createLineBorder(purple));
			s4.setOpaque(false);
			s4.setFont(mFont);
			s4.addMouseListener(this);
			s4.addActionListener(this);
			panel.add(s4);
			
			s5 =new JButton("Lecture 1.4");
			s5.setBounds(1225,770,670,80);
			s5.setBackground(purple);
			s5.setForeground(white);
			s5.setBorder(BorderFactory.createLineBorder(purple));
			s5.setOpaque(false);
			s5.setFont(mFont);
			s5.addMouseListener(this);
			s5.addActionListener(this);
			panel.add(s5);
	
			
			cBack = new JLabel("");
			cBack.setBounds(1200,300,720,780);
			cBack.setBackground(purple);
			cBack.setOpaque(true);
			panel.add(cBack);
			
			b1 = new JLabel("");
			b1.setBounds(0,300,1200,450);
			b1.setBackground(sblue);
			b1.setOpaque(true);
			panel.add(b1);
			
			aback = new ImageIcon("Images/DAiub.jpg");
			vback = new JLabel(aback);
			vback.setBounds(0,0,1920,300);
			panel.add(vback);
			
			this.add(panel);
		}
		
		public void mouseClicked(MouseEvent me){}
		public void mousePressed(MouseEvent me){}
		public void mouseReleased(MouseEvent me){}
		public void mouseEntered(MouseEvent me)
		{
			if(me.getSource() == s1)
			{
				s1.setBackground(purple);
				s1.setForeground(Color.BLUE);
			}
			else if(me.getSource() == s2)
			{
				s2.setBackground(purple);
				s2.setForeground(Color.BLUE);
			}
			else if(me.getSource() == s3)
			{
				s3.setBackground(purple);
				s3.setForeground(Color.BLUE);
			}
			else if(me.getSource() == s4)
			{
				s4.setBackground(purple);
				s4.setForeground(Color.BLUE);
			}
			else if(me.getSource() == s5)
			{
				s5.setBackground(purple);
				s5.setForeground(Color.BLUE);
			}
			else
			{
				
			}
		}
		public void mouseExited(MouseEvent me)
		{
			if(me.getSource() == s1)
			{
				s1.setBackground(purple);
				s1.setForeground(white);
			}
			else if(me.getSource() == s2)
			{
				s2.setBackground(purple);
				s2.setForeground(white);
			}
			else if(me.getSource() == s3)
			{
				s3.setBackground(purple);
				s3.setForeground(white);
			}
			else if(me.getSource() == s4)
			{
				s4.setBackground(purple);
				s4.setForeground(white);
			}
			else if(me.getSource() == s5)
			{
				s5.setBackground(purple);
				s5.setForeground(white);
			}
			else
			{
				
			}
		}
		public void actionPerformed(ActionEvent ae)
		{
			String command = ae.getActionCommand();
			
		    if(s1.getText().equals(command))
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
			
			}
			else if(s2.getText().equals(command))
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
			
			}
			else if(s3.getText().equals(command))
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
			
			}
			else if(s4.getText().equals(command))
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
			
			}
			else if(s5.getText().equals(command))
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Downloading slide not available as it is developer stage ");
			
			}
			else
			{
				
			}
		}
		
		
		
	}