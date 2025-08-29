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

	public class classAIUB extends JFrame implements MouseListener, ActionListener
	{	
	
		JPanel panel;
		JButton uInfo;
		JButton OOP1,Math3,CHEMISTRY,Accounting,BS;
		ImageIcon alogo,aback,ppic,spic;
		JLabel vName,vlogo,vback,Hpic,sback,courses,semester;
		JLabel a1,b1,b2,b3,b4;
		JLabel cBack,deb1,deb2,deb3,deb4;
		JLabel id,gmail,dob,bgroup,programme,results;	
		Font myFont,mFont,aiub,button;
		Color gray,white,sblue,color1,blue,sgray,black,purple;
		
		
		
		public classAIUB()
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
			
			b2 = new JLabel("Welcome Anirudda Nath Bishnu");
			b2.setBounds(75,300,800,100);
			b2.setFont(myFont);
			panel.add(b2);
			
			b3 = new JLabel("");
			b3.setBounds(0,300,1200,100);
			b3.setBackground(sgray);
			b3.setOpaque(true);
			panel.add(b3);
			
			
			id = new JLabel("ID : 22-46115-1");
			id.setBounds(60,675,275,75);
			id.setFont(myFont);
			id.setForeground(white);
			panel.add(id);
			
			b4 = new JLabel("");
			b4.setBounds(0,400,350,350);
			b4.setBackground(purple);
			b4.setOpaque(true);
			panel.add(b4);
			
			gmail = new JLabel("Mail : 22-46115-1@student.aiub.edu");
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
			
			bgroup = new JLabel("Blood Group : 0+ve");
			bgroup.setBounds(425,550,500,50);
			bgroup.setFont(myFont);
			panel.add(bgroup);
			
			dob = new JLabel("Date of birth: 18 july 2001");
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
			
			
			Math3 =new JButton("COMPLEX VARIABLE,LAPLACE & Z-TRANSFORMATION");
			Math3.setBounds(1225,530,670,80);
			Math3.setBackground(purple);
			Math3.setForeground(white);
			Math3.setBorder(BorderFactory.createLineBorder(purple));
			Math3.setOpaque(false);
			Math3.setFont(mFont);
			Math3.addMouseListener(this);
			Math3.addActionListener(this);
			panel.add(Math3);
			
			CHEMISTRY =new JButton("CHEMISTRY");
			CHEMISTRY.setBounds(1225,610,670,80);
			CHEMISTRY.setBackground(purple);
			CHEMISTRY.setForeground(white);
			CHEMISTRY.setBorder(BorderFactory.createLineBorder(purple));
			CHEMISTRY.setOpaque(false);
			CHEMISTRY.setFont(mFont);
			CHEMISTRY.addMouseListener(this);
			CHEMISTRY.addActionListener(this);
			panel.add(CHEMISTRY);
			
			
			Accounting =new JButton("ACCOUNTING");
			Accounting.setBounds(1225,690,670,80);
			Accounting.setBackground(purple);
			Accounting.setForeground(white);
			Accounting.setBorder(BorderFactory.createLineBorder(purple));
			Accounting.setOpaque(false);
			Accounting.setFont(mFont);
			Accounting.addMouseListener(this);
			Accounting.addActionListener(this);
			panel.add(Accounting);
			
			BS =new JButton("BANGLADESH STUDIES");
			BS.setBounds(1225,770,670,80);
			BS.setBackground(purple);
			BS.setForeground(white);
			BS.setBorder(BorderFactory.createLineBorder(purple));
			BS.setOpaque(false);
			BS.setFont(mFont);
			BS.addMouseListener(this);
			BS.addActionListener(this);
			panel.add(BS);
	
			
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
			if(me.getSource() == CHEMISTRY)
			{
				CHEMISTRY.setBackground(purple);
				CHEMISTRY.setForeground(Color.BLUE);
				
			}
			else if(me.getSource() == Accounting)
			{
				Accounting.setBackground(purple);
				Accounting.setForeground(Color.BLUE);
			}
			else if(me.getSource() == BS)
			{
				BS.setBackground(purple);
				BS.setForeground(Color.BLUE);
			}
			else if(me.getSource() == Math3)
			{
				Math3.setBackground(purple);
				Math3.setForeground(Color.BLUE);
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
			if(me.getSource() == CHEMISTRY)
			{
				CHEMISTRY.setBackground(purple);
				CHEMISTRY.setForeground(white);
			}
			else if(me.getSource() == Accounting)
			{
				Accounting.setBackground(purple);
				Accounting.setForeground(white);
			}
			else if(me.getSource() == BS)
			{
				BS.setBackground(purple);
				BS.setForeground(white);
			}
			else if(me.getSource() == Math3)
			{
				Math3.setBackground(purple);
				Math3.setForeground(white);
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
			
		
			if(ae.getSource() == CHEMISTRY)
			{
				CHEMISTRY.setBackground(purple);
				CHEMISTRY.setForeground(white);
				CHEMISTRY a=new CHEMISTRY();
			  a.setVisible(true);
			  this.setVisible(false);
			
			}
			 if(ae.getSource() == Accounting)
			{
				Accounting.setBackground(purple);
				Accounting.setForeground(white);
				Accounting z=new Accounting();
			  z.setVisible(true);
			  this.setVisible(false);
			}
			 if(ae.getSource() == BS)
			{
				BS.setBackground(purple);
				BS.setForeground(white);
				BS q=new BS();
			  q.setVisible(true);
			  this.setVisible(false);
			}
			 if(ae.getSource() == Math3)
			{
				Math3.setBackground(purple);
				Math3.setForeground(white);
				Math3 p=new Math3();
			  p.setVisible(true);
			  this.setVisible(false);
			}
			 if(ae.getSource() == OOP1)
			{
				OOP1.setBackground(purple);
				OOP1.setForeground(white);
				OOP1 p=new OOP1();
			  p.setVisible(true);
			  this.setVisible(false);
			}
			 if(ae.getSource() == uInfo)
			{
				JOptionPane.showMessageDialog(this, "Sorry!!Update not available as it is developer stage ");
			
			}
			else
			{
			
			}
		}
		
		
		
	}