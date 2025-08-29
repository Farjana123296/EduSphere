package Vwebsite;
	import java.lang.*;
	import java.awt.*;
	import javax.swing.*;
	import javax.swing.border.*;
	import java.awt.event.*;
	import Class.*;
    import Welcome.*;
    import Portals.*;
	import Subjects.*;

	public class classNSU extends JFrame implements MouseListener, ActionListener
	{	
	
		JPanel panel;
		JButton uInfo;
		JButton OOP1,MATH1,PHYSICS1,EC,ENGLISH;
		ImageIcon alogo,aback,ppic,spic;
		JLabel vName,vlogo,vback,Hpic,sback,courses,semester;
		JLabel a1,b1,b2,b3,b4;
		JLabel cBack,deb1,deb2,deb3,deb4;
		JLabel id,gmail,dob,bgroup,programme,results;	
		Font myFont,mFont,aiub,button;
		Color gray,white,sblue,color1,blue,sgray,black,purple;
		
		
		
		public classNSU()
		{
			super("NSU");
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
			
			alogo = new ImageIcon("Images/nsu.png");
			vlogo = new JLabel(alogo);
			vlogo.setBounds(75,75,150,150);
			panel.add(vlogo);
			
			a1 = new JLabel("");
			a1.setBounds(300,100,4,100);
			a1.setBackground(gray);
			a1.setOpaque(true);
			panel.add(a1);
			
			vName = new JLabel("NSU");
			vName.setBounds(350,75,400,150);
			vName.setFont(aiub);
			vName.setForeground(white);
			panel.add(vName);
			
			ppic = new ImageIcon("Images/pPic.jpg");
			Hpic = new JLabel(ppic);
			Hpic.setBounds(50,450,225,225);
			panel.add(Hpic);
			
			b2 = new JLabel("Welcome AVIRUPA DAS");
			b2.setBounds(75,300,800,100);
			b2.setFont(myFont);
			panel.add(b2);
			
			b3 = new JLabel("");
			b3.setBounds(0,300,1200,100);
			b3.setBackground(sgray);
			b3.setOpaque(true);
			panel.add(b3);
			
			
			id = new JLabel("ID : 22-46080-1");
			id.setBounds(60,675,275,75);
			id.setFont(myFont);
			id.setForeground(white);
			panel.add(id);
			
			b4 = new JLabel("");
			b4.setBounds(0,400,350,350);
			b4.setBackground(purple);
			b4.setOpaque(true);
			panel.add(b4);
			
			gmail = new JLabel("Mail : 22-46080-1@student.nsu.edu");
			gmail.setBounds(425,450,500,50);
			gmail.setFont(myFont);
			panel.add(gmail);
			
			programme = new JLabel("Programme : BSc CSE");
			programme.setBounds(425,500,500,50);
			programme.setFont(myFont);
			panel.add(programme);
			
			semester =new JLabel("Semester : 3rd");
			semester.setBounds(915,550,220,50);
			semester.setFont(myFont);
			panel.add(semester);
			
			results =new JLabel("CGPA : 0.000");
			results.setBounds(915,600,220,50);
			results.setFont(myFont);
			panel.add(results);
			
			bgroup = new JLabel("Blood Group : AB+ve");
			bgroup.setBounds(425,550,500,50);
			bgroup.setFont(myFont);
			panel.add(bgroup);
			
			dob = new JLabel("Date of birth: 17 September 2003");
			dob.setBounds(425,600,500,50);
			dob.setFont(myFont);
			panel.add(dob);
					
			uInfo =new JButton("Update Info");
			uInfo.setBounds(625,675,220,50);
			uInfo.setBackground(blue);
			uInfo.setBorder(BorderFactory.createLineBorder(blue));
			uInfo.setFont(myFont);
			uInfo.addActionListener(this);
			panel.add(uInfo);
			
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
			
			courses = new JLabel("Courses");
			courses.setBounds(1525,370,200,80);
			courses.setBackground(purple);
			courses.setForeground(white);
			courses.setFont(mFont);
			courses.setOpaque(true);
			panel.add(courses);
			
			OOP1 =new JButton("OBJECT ORIENTED PROGRAMMING 1 JAVA");
			OOP1.setBounds(1225,450,670,80);
			OOP1.setBackground(purple);
			OOP1.setForeground(white);
			OOP1.setBorder(BorderFactory.createLineBorder(purple));
			OOP1.setOpaque(false);
			OOP1.setFont(mFont);
			OOP1.addMouseListener(this);
			OOP1.addActionListener(this);
			panel.add(OOP1);
			
			
			MATH1 =new JButton("DIFF CALCULUS AND COORDINATE GEOMETRY");
			MATH1.setBounds(1225,530,670,80);
			MATH1.setBackground(purple);
			MATH1.setForeground(white);
			MATH1.setBorder(BorderFactory.createLineBorder(purple));
			MATH1.setOpaque(false);
			MATH1.setFont(mFont);
			MATH1.addMouseListener(this);
			MATH1.addActionListener(this);
			panel.add(MATH1);
			
			PHYSICS1 =new JButton("PHYSICS1");
			PHYSICS1.setBounds(1225,610,670,80);
			PHYSICS1.setBackground(purple);
			PHYSICS1.setForeground(white);
			PHYSICS1.setBorder(BorderFactory.createLineBorder(purple));
			PHYSICS1.setOpaque(false);
			PHYSICS1.setFont(mFont);
			PHYSICS1.addMouseListener(this);
			PHYSICS1.addActionListener(this);
			panel.add(PHYSICS1);
			
			
			EC =new JButton("ELECTRIC CIRCUIT");
			EC.setBounds(1225,690,670,80);
			EC.setBackground(purple);
			EC.setForeground(white);
			EC.setBorder(BorderFactory.createLineBorder(purple));
			EC.setOpaque(false);
			EC.setFont(mFont);
			EC.addMouseListener(this);
			EC.addActionListener(this);
			panel.add(EC);
			
			ENGLISH =new JButton("ENGLISH WRITING SKILLS & COMMUNICATIONS");
			ENGLISH.setBounds(1225,770,670,80);
			ENGLISH.setBackground(purple);
			ENGLISH.setForeground(white);
			ENGLISH.setBorder(BorderFactory.createLineBorder(purple));
			ENGLISH.setOpaque(false);
			ENGLISH.setFont(mFont);
			ENGLISH.addMouseListener(this);
			ENGLISH.addActionListener(this);
			panel.add(ENGLISH);
	
			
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
			
			aback = new ImageIcon("DAiub.jpg");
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
			if(me.getSource() == PHYSICS1)
			{
				PHYSICS1.setBackground(purple);
				PHYSICS1.setForeground(Color.BLUE);
			}
			else if(me.getSource() == EC)
			{
				EC.setBackground(purple);
				EC.setForeground(Color.BLUE);
			}
			else if(me.getSource() == ENGLISH)
			{
				ENGLISH.setBackground(purple);
				ENGLISH.setForeground(Color.BLUE);
			}
			else if(me.getSource() == MATH1)
			{
				MATH1.setBackground(purple);
				MATH1.setForeground(Color.BLUE);
			}
			else if(me.getSource() == OOP1)
			{
				OOP1.setBackground(purple);
				OOP1.setForeground(Color.BLUE);
			}
			else
			{
				
			}
		}
		public void mouseExited(MouseEvent me)
		{
			if(me.getSource() == PHYSICS1)
			{
				PHYSICS1.setBackground(purple);
				PHYSICS1.setForeground(white);
			}
			else if(me.getSource() == EC)
			{
				EC.setBackground(purple);
				EC.setForeground(white);
			}
			else if(me.getSource() == ENGLISH)
			{
				ENGLISH.setBackground(purple);
				ENGLISH.setForeground(white);
			}
			else if(me.getSource() == MATH1)
			{
				MATH1.setBackground(purple);
				MATH1.setForeground(white);
			}
			else if(me.getSource() == OOP1)
			{
				OOP1.setBackground(purple);
				OOP1.setForeground(white);
			}
			else
			{
				
			}
		}
		public void actionPerformed(ActionEvent ae)
		{
			
		
			if(ae.getSource() == PHYSICS1)
			{
				PHYSICS1.setBackground(purple);
				PHYSICS1.setForeground(white);
				PHYSICS1 z=new PHYSICS1();
			  z.setVisible(true);
			  this.setVisible(false);
			
			}
			else if(ae.getSource() == EC)
			{
				EC.setBackground(purple);
				EC.setForeground(white);
				EC z=new EC();
			  z.setVisible(true);
			  this.setVisible(false);
			}
			else if(ae.getSource() == ENGLISH)
			{
				ENGLISH.setBackground(purple);
				ENGLISH.setForeground(white);
				ENGLISH z=new ENGLISH();
			  z.setVisible(true);
			  this.setVisible(false);
			}
			else if(ae.getSource() == MATH1)
			{
				MATH1.setBackground(purple);
				MATH1.setForeground(white);
				MATH1 z=new MATH1();
			  z.setVisible(true);
			  this.setVisible(false);
			}
			else if(ae.getSource() == OOP1)
			{
				OOP1.setBackground(purple);
				OOP1.setForeground(white);
				OOP1 z=new OOP1();
			  z.setVisible(true);
			  this.setVisible(false);
			}
			else if(ae.getSource() == uInfo)
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Update not available as it is developer stage ");
			
			}
			else
			{
			
			}
		}
		
		
	}