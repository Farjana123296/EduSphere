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

public class school extends JFrame implements ActionListener /*MouseListener*/
{
	
	JPanel panel;
	ImageIcon cov;
	ImageIcon AIUBpic;
	JLabel head1,head2,head3,head4,head5,Background2;
	JLabel cover,aPIC;
	JLabel ab,a,a1,a2,a3;/*variables for AIUB*/
	JLabel db,d,d1,d2,d3;/*variables for Dhaka University*/
	JLabel b,bb,b1,b2,b3;/*variables for BUET*/
	JLabel s,sb,s1,s2,s3;/*variables for SUST*/
	JLabel n,nb,n1,n2,n3;/*variables for NSU*/
	JButton AIUB,DU,BUET,SUST,NSU;
	Font myFont,mFont;
	Color myColor,myColor2;
	Border border;
	
	public school()
	{
		super("school");
		this.setSize(1920,1080);
				
		panel=new JPanel();
	    panel.setLayout(null);
		
		myColor = new Color(220, 223, 222);
		myColor2 = new Color(248, 240, 227);
		myFont = new Font("Abadi", Font.PLAIN, 28);
		mFont = new Font("Abadi", Font.PLAIN, 20);
		
		
		
		
		/*Starting of heading*/
		head1=new JLabel("  #");
		head1.setBounds(420,200,100,50);
		head1.setFont(mFont);
		panel.add(head1);
		
		head2=new JLabel("School Name");
		head2.setBounds(650,200,500,50);
		head2.setFont(mFont);
		panel.add(head2);
		
		head3=new JLabel("Country");
		head3.setBounds(980,200,100,50);
		head3.setFont(mFont);
		panel.add(head3);
		
		head4=new JLabel("District");
		head4.setBounds(1410,200,100,50);
		head4.setFont(mFont);
		panel.add(head4);
		
		
		
		
		/*Details of AIUB  Starts */
		/*serial no */
		a=new JLabel("1");
		a.setBounds(420,260,30,150);
		a.setFont(mFont);
		panel.add(a);
		
		AIUBpic = new ImageIcon("AIUB.png");
		aPIC = new JLabel(AIUBpic);
		aPIC.setBounds(450, 285, 150, 100);
		panel.add(aPIC);
		
		/* University name */
		a1=new JLabel("MGHS");
		a1.setBounds(650,260,400,150);
		a1.setFont(mFont);
		panel.add(a1);
		
		/*Country */
		a2=new JLabel("Bangladesh");
		a2.setBounds(980,260,200,150);
		a2.setFont(mFont);
		panel.add(a2);
		
		/*University rank in Bangladesh */
		a3=new JLabel("Dhaka");
		a3.setBounds(1410,260,100,150);
		a3.setFont(mFont);
		panel.add(a3);
		
		/*background */
		ab=new JLabel("");
		ab.setBounds(400,260,1120,150);
		ab.setBackground(myColor2);
		ab.setOpaque(true);
		panel.add(ab);
		
		/*Button of AIUB  */
		AIUB=new JButton("");
		AIUB.setBounds(400,260,1120,150);
		AIUB.setOpaque(false);
		/*AIUB.setBorder(BorderFactory.createLineBorder(myColor2));*/
		AIUB.addActionListener(this);
		panel.add(AIUB);
		/*Details of AIUB end*/
		
		
		/*Details of Dhaka University  starts */
		/*serial no */
		d=new JLabel("2");
		d.setBounds(420,410,30,150);
		d.setFont(mFont);
		panel.add(d);
		
		/* University name */
		d1=new JLabel("FGPHS");
		d1.setBounds(650,410,400,150);
		d1.setFont(mFont);
		panel.add(d1);
		
		/*Country */
		d2=new JLabel("Bangladesh");
		d2.setBounds(980,410,200,150);
		d2.setFont(mFont);
		panel.add(d2);
		
		/*University rank in Bangladesh*/
		d3=new JLabel("Feni");
		d3.setBounds(1410,410,100,150);
		d3.setFont(mFont);
		panel.add(d3);
		
		/*background */
		db=new JLabel("");
		db.setBounds(400,410,1120,150);
		db.setBackground(myColor);
		db.setOpaque(true);
		panel.add(db);
		
		/*Button of Dhaka University  */
		DU=new JButton("");
		DU.setBounds(400,410,1120,150);
		DU.setOpaque(false);
		DU.setBorder(BorderFactory.createLineBorder(myColor));
		DU.addActionListener(this);
		panel.add(DU);
		/*Details of Dhaka University end*/
		
		
		/*Details of BUET starts */
		/*serial no */
		b=new JLabel("3");
		b.setBounds(420,560,30,150);
		b.setFont(mFont);
		panel.add(b);
		
		/*University name */
		b1=new JLabel("BAFSC");
		b1.setBounds(650,560,500,150);
		b1.setFont(mFont);
		panel.add(b1);
		
		/*Country */
		b2=new JLabel("Bangladesh");
		b2.setBounds(980,560,200,150);
		b2.setFont(mFont);
		panel.add(b2);
		
		/*University rank in Bangladesh */
		b3=new JLabel("Dhaka");
		b3.setBounds(1410,560,100,150);
		b3.setFont(mFont);
		panel.add(b3);
		
		/* background */
		bb=new JLabel("");
		bb.setBounds(400,560,1120,150);
		bb.setBackground(myColor2);
		bb.setOpaque(true);
		panel.add(bb);
		
		/*Button of BUET*/
		BUET=new JButton("");
		BUET.setBounds(400,560,1120,150);
		BUET.setOpaque(false);
		BUET.setBorder(BorderFactory.createLineBorder(myColor2));
		BUET.addActionListener(this);
		panel.add(BUET);
		/*Details of BUET end*/
		
		
		/*Details of SUST starts */
		/*serial no */
		s=new JLabel("4");
		s.setBounds(420,710,30,150);
		s.setFont(mFont);
		panel.add(s);
		
		/*University name */
		s1=new JLabel("ASC");
		s1.setBounds(650,710,500,150);
		s1.setFont(mFont);
        panel.add(s1);
		
		/*Country */
		s2=new JLabel("Bangladesh");
		s2.setBounds(980,710,200,150);
		s2.setFont(mFont);
		panel.add(s2);
		
		/*University rank in Bangladesh */
		s3=new JLabel("Dhaka");
		s3.setBounds(1410,710,100,150);
		s3.setFont(mFont);
		panel.add(s3);
		
		/* background */
		bb=new JLabel("");
		bb.setBounds(400,710,1120,150);
		bb.setBackground(myColor);
		bb.setOpaque(true);
		panel.add(bb);
		
		/*Button of SUST*/
		SUST=new JButton("");
		SUST.setBounds(400,710,1120,150);
		SUST.setOpaque(false);
		SUST.setBorder(BorderFactory.createLineBorder(myColor));
		SUST.addActionListener(this);
		panel.add(SUST);
		/*Details of SUST end*/
		
		
		
		Background2=new JLabel("");
		Background2.setBounds(380,200,1160,880);
		Background2.setBackground(myColor);
		Background2.setOpaque(true);
		panel.add(Background2);
		
		cov = new ImageIcon("cover.jpg");
		cover = new JLabel(cov);
		cover.setBounds(0, 0, 1920, 300);
		panel.add(cover);
		
		
		this.add(panel);
		
		
	}
	
	
	public void actionPerformed(ActionEvent ae)
	{
		String command = ae.getActionCommand();
		
		if(AIUB.getText().equals(command))
		{
			AIUB.setBackground(myColor2);
			
		}
		else if(DU.getText().equals(command))
		{
			DU.setBackground(myColor);
			
		}
		else if(BUET.getText().equals(command))
		{
			BUET.setBackground(myColor2);
			
		}
		else if(SUST.getText().equals(command))
		{
			SUST.setBackground(myColor);
			
		}
		else
		{
			
		}
	}
	
	/*public void mouseClicked(MouseEvent me){}
	public void mousePressed(MouseEvent me){}
	public void mouseReleased(MouseEvent me){}
	public void mouseEntered(MouseEvent me)
	{
		if(me.getSource() == a1)
		{
			a1.setBackground(Color.BLUE);
			a1.setForeground(Color.WHITE);
		}
		else if(me.getSource() == a2)
		{
			a2.setBackground(Color.BLUE);
			a2.setForeground(Color.WHITE);
		}
		else
		{
			
		}
	}
	public void mouseExited(MouseEvent me)
	{
		if(me.getSource() == a1)
		{
			a1.setBackground(Color.GREEN);
			a1.setForeground(Color.BLACK);
		}
		else if(me.getSource() == a2)
		{
			a2.setBackground(Color.RED);
			a2.setForeground(Color.BLACK);
		}
		else
		{
			
		}
	}
	*/
	

	
}