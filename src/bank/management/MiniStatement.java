
package bank.management;
import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;
public class MiniStatement extends JFrame{
    MiniStatement(String pinno){
        setTitle("Mini Statement");
        setLayout(null);
        JLabel mini = new JLabel();
        add(mini);
        
        JLabel bank = new JLabel("State Bank");
        bank.setBounds(150,20,100,20);
        add(bank);
         
        JLabel card = new JLabel("State Bank");
        card.setBounds(20,80,300,20);
        add(card);
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pinno = '"+pinno+"'");
            while(rs.next()){
                card.setText("Card Number: " + rs.getString("cardnumber").substring(0, 4) + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
            }
        }catch(Exception e){
            System.out.println(e);
        }
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from bank where pinno = '"+pinno+"'");
            while(rs.next()){
                mini.setText(mini.getText() + "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("amount") + "<br><br><br>");
            }
        }catch(Exception e){
            System.out.println(e);
        }
        mini.setBounds(20,140,400,200);
        setSize(400,600);
        setLocation(30,30);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        
    }
    public static void main(String args[]){
        new MiniStatement("");
    }
}
