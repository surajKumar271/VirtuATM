
package VirtuATM;
import javax.swing.*;  
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    
    JButton login,signup,clear;
    JTextField cardTextField;
    JPasswordField pinTextField;
    
    Login(){
        setTitle("AUTOMATED TELLER MACHINE");
        setLayout(null); //now it will pick custom layout
        //adding image logo.jpg as imageIcon
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        //set size of the image by converting into image
        Image i2=i1.getImage().getScaledInstance(100, 100,Image.SCALE_DEFAULT);
        //converted i2 into i3 imageicon
        ImageIcon i3= new ImageIcon(i2);
        //then passed i3 into label
        JLabel label=new JLabel(i3);
        label.setBounds(70,10,100,100);   //(left,top,width,height)
        //added Label into frame
        add(label);
        
        //write text on frame
        JLabel text=new JLabel("Welcome To ATM");
        text.setFont(new Font("Osward",Font.BOLD,38));
        text.setBounds(200,40,400,40);
        add(text);
        
        //write cardno on frame
        JLabel cardno=new JLabel("Card NO:");
        cardno.setFont(new Font("Raleway",Font.BOLD,28));
        cardno.setBounds(120,150,150,30);
        add(cardno);
        
        //text field for cardno
        cardTextField=new JTextField();
        cardTextField.setBounds(300,150,230,30);
        cardTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(cardTextField);
        
        //write pin on frame
        JLabel pin=new JLabel("Pin:");
        pin.setFont(new Font("Realeway",Font.BOLD,28));
        pin.setBounds(120,220,250,30);
        add(pin);
        
        //text field for pin no
        pinTextField=new JPasswordField();
        pinTextField.setBounds(300,220,230,30);
        pinTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(pinTextField);
        
        //login button
        login=new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        //clear button
        clear=new JButton("Clear");
        clear.setBounds(430,300,100,30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        //sign button
        signup=new JButton("SIGN UP");
        signup.setBounds(300,350,230,30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);
        
        getContentPane().setBackground(Color.white); //will pick whole frame and change bg color
        
        //created frame
        setSize(800, 480);
        //made frame visible
        setVisible(true);
        //dimenssions of frame
        setLocation(350,200);
        
    }
    
    //action reader and action performer
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== clear){
            cardTextField.setText("");//clears card  and pin field after clicking clear button
            pinTextField.setText("");
        }else if(ae.getSource()==login){
            Conn conn=new Conn();
            String cardnumber=cardTextField.getText();
            String pinnumber=pinTextField.getText();
            String query="select * from login where Cardnumber ='"+cardnumber+"' and PIN ='"+pinnumber+"'";
            
            try{
                ResultSet rs= conn.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transaction(pinnumber).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card Number or Pin");
                }
            }catch(Exception e){
                System.out.println(e);
            }
            
        }else if(ae.getSource()==signup){
            setVisible(false);
            new SignupOne().setVisible(true);
        }
    }
    
    public static void main(String args[]){
        new Login();
    }
    
}
