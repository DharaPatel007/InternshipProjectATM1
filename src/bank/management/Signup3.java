package bank.management;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class Signup3 extends JFrame implements ActionListener{
    JRadioButton r1,r2,r3,r4;
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton b1,b2;
    String formno;
    Signup3(String formno){
        this.formno = formno;
        setLayout(null);
        JLabel l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280,40,400,40);
        add(l1);
        
        
        JLabel type = new JLabel("Account Type");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100,140,200,30);
        add(type);
        
        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 16));
        r1.setBackground(Color.WHITE);
        r1.setBounds(100,180,150,20);
        add(r1);
        
        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway", Font.BOLD, 16));
        r2.setBackground(Color.WHITE);
        r2.setBounds(350,180,250,20);
        add(r2);
        
        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 16));
        r3.setBackground(Color.WHITE);      
        r3.setBounds(100,220,150,20);
        add(r3);
        
        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 16));
        r4.setBackground(Color.WHITE);
        r4.setBounds(350,220,250,20);
        add(r4);
        
        ButtonGroup groupgender = new ButtonGroup();
        groupgender.add(r1);
        groupgender.add(r2);
        groupgender.add(r3);
        groupgender.add(r4);
        
        JLabel card = new JLabel("Card Number:");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100,260,200,30);
        add(card);
        
        JLabel number = new JLabel("XXXX-XXXX-XXXX-2003");
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(330,260,300,30);
        add(number);
        
        JLabel details = new JLabel("Your 16 Digit Card Number");
        details.setFont(new Font("Raleway", Font.BOLD, 12));
        details.setBounds(100,280,300,30);
        add(details);
        
        JLabel pin= new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100,300,200,30);
        add(pin);
        
        JLabel pinno= new JLabel("XXXX");
        pinno.setFont(new Font("Raleway", Font.BOLD, 22));
        pinno.setBounds(330,300,300,30);
        add(pinno);
        
        JLabel pindetails = new JLabel("Your 4 Digit Card PIN");
        pindetails.setFont(new Font("Raleway", Font.BOLD, 12));
        pindetails.setBounds(100,320,300,30);
        add(pindetails);
        
        JLabel services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(100,360,200,30);
        add(services);
        
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBounds(100,400,200,30);
        add(c1);
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBounds(350,400,200,30);
        add(c2);
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBounds(100,450,200,30);
        add(c3);
        c4 = new JCheckBox("EMAIL Alerts");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBounds(350,450,200,30);
        add(c4);
        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBounds(100,500,200,30);
        add(c5);
        c6 = new JCheckBox("E-Statement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBounds(350,500,200,30);
        add(c6);
        c7 = new JCheckBox("I hereby declares that the above entered details correct to th best of my knowledge.",true);
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBounds(100,550,600,20);
        add(c7);
        
        b1 = new JButton("Submit");
        b1.setFont(new Font("Raleway", Font.BOLD, 14));
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(250,620,100,30);
        b1.addActionListener(this);
        add(b1);
        
        b2 = new JButton("Cancel");
        b2.setFont(new Font("Raleway", Font.BOLD, 14));
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(420,620,100,30);
        b2.addActionListener(this);
        add(b2);
        getContentPane().setBackground(Color.WHITE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // ✅ maximize window
        setLocationRelativeTo(null); // Optional: centers the window on screen
        setVisible(true);
        setSize(850,1080);
        setLocation(350,0);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == b1){
            String atype = null;
            if(r1.isSelected()){ 
                atype = "Saving Account";
            }
            else if(r2.isSelected()){ 
                atype = "Fixed Deposit Account";
            }
            else if(r3.isSelected()){ 
                atype = "Current Account";
            }else if(r4.isSelected()){ 
                atype = "Recurring Deposit Account";
            }
            
            Random random = new Random();
            String cardnumber = ""+Math.abs((random.nextLong() % 90000000L) + 5040936000000000L);
        
        
            String pinno = "" + Math.abs((random.nextLong() % 9000L) + 1000L);
        
            String facility = "";
            if(c1.isSelected()){ 
                facility = facility + " ATM Card";
            }else if(c2.isSelected()){ 
                facility = facility + " Internet Banking";
            }else if(c3.isSelected()){ 
                facility = facility + " Mobile Banking";
            }else if(c4.isSelected()){ 
                facility = facility + " EMAIL Alerts";
            }else if(c5.isSelected()){ 
                facility = facility + " Cheque Book";
            }else if(c6.isSelected()){ 
                facility = facility + " E-Statement";
            }
            try{
                if(atype.equals("")){
                    JOptionPane.showMessageDialog(null, "Account Type is required");
                }else{
                    Conn conn = new Conn();
                    String query1 = "insert into signup3 values('"+formno+"', '"+atype+"', '"+cardnumber+"','"+pinno+"','"+facility+"')";
                    String query2 = "insert into login values('"+formno+"', '"+cardnumber+"', '"+pinno+"')";
                    conn.s.executeUpdate(query1);
                    conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null,"Card Number " + cardnumber + "\n Pin: " + pinno);
                    setVisible(false);
                    new Deposit(pinno).setVisible(false);
                }
                
            }catch(Exception e){
                System.out.println(e);
            }
        }else if(ae.getSource() == b2){
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    public static void main(String args[]){
        new Signup3("");
    }
}
