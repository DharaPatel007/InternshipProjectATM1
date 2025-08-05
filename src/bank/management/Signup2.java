package bank.management;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
//import java.sql.*;


public class Signup2 extends JFrame implements ActionListener{
    JTextField  pan, adhar;
    JButton next;
    JRadioButton yes,no,eyes,eno;
    JComboBox religion, category, eduqu, incomecategory,occupation;
    String formno;
    Signup2(String formno){
        this.formno = formno;
        setLayout(null);
        setTitle("NEW APPLICATION FORM - PAGE 2");
        
        JLabel addDetails = new JLabel("Page 2: Additional Details" );
        addDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        addDetails.setBounds(290,80,400,30);
        add(addDetails); 
        
        JLabel name = new JLabel("Religion:" );
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100,140,100,30);
        add(name); 
        String valReligion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        
       
        JLabel fname = new JLabel("Category:" );
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100,190,200,30);
        add(fname);
        
        String valcategory[]={"General","OBC","SC","ST","Other"};
        category = new JComboBox(valcategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);
        
        
        JLabel dob = new JLabel("Income:" );
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100,240,200,30);
        add(dob); 
        
        String incomecat[]={"Null","< 2,50,000","< 4,50,000","<8,00,000","Upto 12,00,000"};
        incomecategory = new JComboBox(incomecat);
        incomecategory.setBounds(300,240,400,30);
        incomecategory.setBackground(Color.WHITE);
        add(incomecategory);
        
        JLabel gender = new JLabel("Educational" );
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100,290,200,30);
        add(gender); 
        
        
        
        JLabel email = new JLabel("Qualification:" );
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100,315,200,30);
        add(email); 
        
        String edu[]={"Non-Graduation","Graduate","Post-Graduation","Doctrate","Others"};
        eduqu = new JComboBox(edu);
        eduqu.setBounds(300,315,400,30);
        eduqu.setBackground(Color.WHITE);
        add(eduqu);
        
        
        
        JLabel ms = new JLabel("Occupation:" );
        ms.setFont(new Font("Raleway", Font.BOLD, 20));
        ms.setBounds(100,390,200,30);
        add(ms); 
        
        String occu[]={"Self-Employed","Government","Private","Bussiness","Student","Retired","Other"};
        occupation = new JComboBox(occu);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
       
        
        JLabel panno = new JLabel("PAN Number:" );
        panno.setFont(new Font("Raleway", Font.BOLD, 20));
        panno.setBounds(100,440,200,30);
        add(panno); 
        
        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300, 440, 400, 30);
        add(pan);
        
        JLabel adharno = new JLabel("Aadhar No:" );
        adharno.setFont(new Font("Raleway", Font.BOLD, 20));
        adharno.setBounds(100,490,200,30);
        add(adharno); 
        
        adhar = new JTextField();
        adhar.setFont(new Font("Raleway", Font.BOLD, 14));
        adhar.setBounds(300, 490, 400, 30);
        add(adhar);
       
        JLabel state = new JLabel("Senior Citizen:" );
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100,540,200,30);
        add(state); 
        
        yes = new JRadioButton("Yes");
        yes.setBounds(300, 540, 100, 30);
        yes.setBackground(Color.WHITE);
        add(yes);
        
        no = new JRadioButton("No");
        no.setBounds(450, 540, 100, 30);
        no.setBackground(Color.WHITE);
        add(no);
        ButtonGroup stategroup = new ButtonGroup();
        stategroup.add(yes);
        stategroup.add(no);
        JLabel pc = new JLabel("Existing Account:" );
        pc.setFont(new Font("Raleway", Font.BOLD, 20));
        pc.setBounds(100,590,200,30);
        add(pc); 
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 590, 100, 30);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("No");
        eno.setBounds(450, 590, 100, 30);
        eno.setBackground(Color.WHITE);
        add(eno);
        ButtonGroup estategroup = new ButtonGroup();
        estategroup.add(eyes);
        estategroup.add(eno);
       
        
        next = new JButton("Next");
        next.setBackground(Color.gray);
        next.setForeground(Color.black);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.setBounds(620,660,80,30);
        add(next);
        next.addActionListener(this);
        getContentPane().setBackground(Color.WHITE);
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String sreligion = (String) religion.getSelectedItem();
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) incomecategory.getSelectedItem();
        String seducation = (String) eduqu.getSelectedItem();
        String soccupation = (String) occupation.getSelectedItem();
        String ssenior = null;
        if(yes.isSelected()){ 
            ssenior = "Yes";
        }else if(no.isSelected()){ 
            ssenior = "No";
        }
        String sexistingAc = null;
        if(eyes.isSelected()){ 
            sexistingAc = "Yes";
        }else if(eno.isSelected()){ 
            sexistingAc = "no";
        }
           
        String span = pan.getText();
        String sadhar = adhar.getText();
        
        try{
           
                Conn c = new Conn();
                String query = "insert into signup2 values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+ssenior+"','"+sexistingAc+"','"+span+"','"+sadhar+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                new Signup3(formno).setVisible(true);
            
        }catch(Exception e){
             System.out.println(e);
        }
    }
    public static void main(String args[]){
        new Signup2("");
    }
}