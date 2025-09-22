package bank.management.system;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JRadioButton r1 , r2 , r3 , r4 , r5; // for adding gender male / female buttons , and marital status
    JButton next;
    JTextField textname , textfathername , textemail ,  textaddress , textcity ,textpincode , textstate ;
    JDateChooser dateChooser;
    Random r = new Random(); // adding random as the number of application we want to generate randomly of 4 digits.

    long first4 = (r.nextLong() % 9000L) + 1000L;
    String first = " " + Math.abs(first4); // done with adding random

    Signup(){
        super("APPLICATION FORM");

        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("Icons/bank.png"));
        Image i2= bank.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25,10,100,100);
        add(image); // added bank photo at the left top

        JLabel L1 = new JLabel("APPLICATION FORM NO : " + first); // + first added with it so after app no it shows random number every time
        L1.setBounds(160,20,600,40);
        L1.setFont(new Font("Raleway",Font.BOLD,36));
        add(L1);

        JLabel L2 = new JLabel("Page 1");
        L2.setBounds(350,70,600,30);
        L2.setFont(new Font("Raleway",Font.BOLD,22));
        add(L2);

        JLabel L3 = new JLabel("Personal Details");
        L3.setBounds(290,100,600,30);
        L3.setFont(new Font("Raleway",Font.BOLD,22));
        add(L3);

        JLabel labelname = new JLabel("NAME :");
        labelname.setFont(new Font("Raleway",Font.BOLD,20));
        labelname.setBounds(100,190,100,30);
        add(labelname); // adding personal details from here..


        textname = new JTextField();
        textname.setFont(new Font("Raleway",Font.BOLD,18));
        textname.setBounds(300,190,400,30);
        add(textname);

        JLabel labelfathername = new JLabel("FATHER'S NAME :");
        labelfathername.setFont(new Font("Raleway",Font.BOLD,20));
        labelfathername.setBounds(100,230,200,30);
        add(labelfathername);

        textfathername = new JTextField();
        textfathername.setFont(new Font("Raleway",Font.BOLD,18));
        textfathername.setBounds(300,230,400,30);
        add(textfathername);

        JLabel DOB = new JLabel("DATE OF BIRTH :");
        DOB.setBounds(100,270,200,30);
        DOB.setFont(new Font("Raleway",Font.BOLD,20));
        add(DOB);

        dateChooser = new JDateChooser();
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,270,400,30);
        add(dateChooser); //Jdate chooser added from there added calendar

        JLabel gender = new JLabel("GENDER :");
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        gender.setBounds(100,310,200,30);
        add(gender);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Raleway",Font.BOLD,20));
        r1.setBackground(new Color(222,255,228));
        r1.setBounds(300,310,80,30);
        add(r1); // selected 2 buttons for male and female.

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Raleway",Font.BOLD,20));
        r2.setBackground(new Color(222,255,228));
        r2.setBounds(450,310,100,30);
        add(r2);

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2); // we grouped both as if one selected then other is automatically unselected.

        JLabel email = new JLabel("EMAIL ADDRESS :");
        email.setFont(new Font("Raleway",Font.BOLD,20));
        email.setBounds(100,350,200,30);
        add(email);

        textemail = new JTextField();
        textemail.setFont(new Font("Raleway",Font.BOLD,18));
        textemail.setBounds(300,350,400,30);
        add(textemail); //added email address

        JLabel marital = new JLabel("MARITAL STATUS :");
        marital.setFont(new Font("Raleway",Font.BOLD,20));
        marital.setBounds(100,390,200,30);
        add(marital);

        r3 = new JRadioButton("Married");
        r3.setFont(new Font("Raleway",Font.BOLD,20));
        r3.setBackground(new Color(222,255,228));
        r3.setBounds(500,390,200,30);
        add(r3);

        r4 = new JRadioButton("Single");
        r4.setFont(new Font("Raleway",Font.BOLD,20));
        r4.setBackground(new Color(222,255,228));
        r4.setBounds(300,390,200,30);
        add(r4);

        r5 = new JRadioButton("Other");
        r5.setFont(new Font("Raleway",Font.BOLD,20));
        r5.setBackground(new Color(222,255,228));
        r5.setBounds(700,390,200,30);
        add(r5); // used buttons for marital status , now will group them same as did for gender

        ButtonGroup group2 = new ButtonGroup();
        group2.add(r3);
        group2.add(r4);
        group2.add(r5); // done grouping

        /*textmarital = new JTextField();
        textmarital.setFont(new Font("Raleway",Font.BOLD,18));
        textmarital.setBounds(300,390,400,30);
        add(textmarital); // added marital status */

        JLabel address = new JLabel("ADDRESS :");
        address.setFont(new Font("Raleway",Font.BOLD,20));
        address.setBounds(100,430,200,30);
        add(address); // this is for adding left address

        textaddress = new JTextField();
        textaddress.setFont(new Font("Raleway",Font.BOLD,18));
        textaddress.setBounds(300,430,400,30);
        add(textaddress); //textfield used where user will input address

        JLabel city = new JLabel("CITY :");
        city.setFont(new Font("Raleway",Font.BOLD,20));
        city.setBounds(100,470,200,30);
        add(city);

        textcity = new JTextField();
        textcity.setFont(new Font("Raleway",Font.BOLD,18));
        textcity.setBounds(300,470,400,30);
        add(textcity); //added city

        JLabel pincode = new JLabel("PINCODE :");
        pincode.setFont(new Font("Raleway",Font.BOLD,20));
        pincode.setBounds(100,510,200,30);
        add(pincode);

        textpincode = new JTextField();
        textpincode.setFont(new Font("Raleway",Font.BOLD,18));
        textpincode.setBounds(300,510,400,30);
        add(textpincode); // added pincode

        JLabel state = new JLabel("STATE :");
        state.setFont(new Font("Raleway",Font.BOLD,20));
        state.setBounds(100,550,200,30);
        add(state);

        textstate = new JTextField();
        textstate.setFont(new Font("Raleway",Font.BOLD,18));
        textstate.setBounds(300,550,400,30);
        add(textstate); //added state , could have used libraries like the calendar to directly select , will use in future.

        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,20));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.white);
        next.addActionListener(this);
        next.setBounds(600,700,90,30);
        add(next);


        getContentPane().setBackground(new Color(222,255,228));
        setLayout(null);
        setSize(850,800);
        setLocation(360,40);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

        String formNo = first; // getting user input data and storing in the database.
        String name = textname.getText();
        String fathername = textfathername.getText();
        String dob = ((JTextField)dateChooser.getDateEditor().getUiComponent()).getText(); //because we used library for it.

        String gender = null; // becuase we used radiobuttons so it depends on what user clicks so next if else statemnts.
        if (r1.isSelected()){
            gender = "Male";
        } else if (r2.isSelected()){
            gender = "Female";
        }
        String email = textemail.getText();

        String marital = null; // same as gender we used radio buttons.
        if (r3.isSelected()){
            marital = "Married";
        } else if (r4.isSelected()) {
            marital = "Single";
        } else if (r5.isSelected()) {
            marital = "Other";
        }
        String address = textaddress.getText();
        String city = textcity.getText();
        String state = textstate.getText();
        String pincode = textpincode.getText();
        try {
            if (textname.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields !");
            }else {
                connect con1 = new connect();
                String q = "insert into signup values('"+formNo+"', '"+name+"', '"+fathername+"', '"+dob+"', '"+gender+"', '"+email+"', '"+marital+"', '"+address+"', '"+city+"', '"+state+"', '"+pincode+"' )";
                con1.statement.executeUpdate(q);
                new Signup2(formNo);
                setVisible(false);
            }
        } catch (Exception E) {
            E.printStackTrace();

        }

    }

    public static void main(String[] args) {
        new Signup ();

    }
}

