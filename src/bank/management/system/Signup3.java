package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame implements ActionListener {
    JCheckBox c1, c2, c3, c4, c5, c6, c7;  // USING FOR SERVICES AS USER MAY SEEK MULTIPLE SERVICES SO MULTIPLE BOXES MAY GET SELECTED
    JRadioButton but1, but2, but3, but4;
    JButton submit, cancel;
    String formNo;
    Signup3(String formNo){   // for getting the form number from signup 2
        this.formNo = formNo;
        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("Icons/bank.png"));
        Image i2= bank.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image); // added bank photo at the left top

        JLabel page3 = new JLabel("PAGE 3 :");
        page3.setFont(new Font("Raleway",Font.BOLD,22));
        page3.setBounds(300,30,600,40);
        add(page3);

        JLabel details = new JLabel("ACCOUNT DETAILS :");
        details.setFont(new Font("Raleway",Font.BOLD,22));
        details.setBounds(300,60,600,40);
        add(details);

        JLabel type = new JLabel("ACCOUNT TYPE :");
        type.setFont(new Font("Raleway",Font.BOLD,18));
        type.setBounds(100,140,200,40);
        add(type);

        but1 = new JRadioButton("SAVINGS ACCOUNT");
        but1.setFont(new Font("Raleway",Font.BOLD,14));
        but1.setBounds(100,180,200,40);
        but1.setBackground(new Color(252,223,76));
        but1.setForeground(Color.BLACK);
        add(but1);

        but2 = new JRadioButton("CURRENT ACCOUNT");
        but2.setFont(new Font("Raleway",Font.BOLD,14));
        but2.setBounds(100,220,200,40);
        but2.setBackground(new Color(252,223,76));
        but2.setForeground(Color.BLACK);
        add(but2);

        but3 = new JRadioButton("FIXED DEPOSIT ACCOUNT");
        but3.setFont(new Font("Raleway",Font.BOLD,14));
        but3.setBounds(350,180,400,40);
        but3.setBackground(new Color(252,223,76));
        but3.setForeground(Color.BLACK);
        add(but3);

        but4 = new JRadioButton("RECURRING DEPOSIT ACCOUNT");
        but4.setFont(new Font("Raleway",Font.BOLD,14));
        but4.setBounds(350,220,400,40);
        but4.setBackground(new Color(252,223,76));
        but4.setForeground(Color.BLACK);
        add(but4); // ADDED ALL FOUR RADIO BUTTONS FOR SELECTION OF ACC TYPE

        ButtonGroup buttongrp = new ButtonGroup();
        buttongrp.add(but1);
        buttongrp.add(but2);
        buttongrp.add(but3);
        buttongrp.add(but4);

        JLabel cardno = new JLabel("CARD NUMBER :");
        cardno.setFont(new Font("Raleway",Font.BOLD,18));
        cardno.setBounds(100,300,200,30);
        add(cardno);

        JLabel l1 = new JLabel("(Your 16-digits Card number)");
        l1.setFont(new Font("Raleway",Font.BOLD,13));
        l1.setBounds(100,330,200,20);
        add(l1);

        JLabel cardno1 = new JLabel("XXXX-XXXX-XXXX-2025");
        cardno1.setFont(new Font("Raleway",Font.BOLD,18));
        cardno1.setBounds(330,300,250,30);
        add(cardno1);

        JLabel l2 = new JLabel("(It would appear on Atm card/Cheque book and Statements)");
        l2.setFont(new Font("Raleway",Font.BOLD,13));
        l2.setBounds(330,330,500,20);
        add(l2); // added by jlabel only because we will show it

        JLabel pin = new JLabel("PIN :");
        pin.setFont(new Font("Raleway",Font.BOLD,18));
        pin.setBounds(100,370,200,30);
        add(pin);

        JLabel l11 = new JLabel("(4-digits PIN)");
        l11.setFont(new Font("Raleway",Font.BOLD,13));
        l11.setBounds(100,400,200,20);
        add(l11);

        JLabel pinno1 = new JLabel("XXXX");
        pinno1.setFont(new Font("Raleway",Font.BOLD,18));
        pinno1.setBounds(330,370,250,30);
        add(pinno1);

        JLabel services = new JLabel("SERVICE REQUIRED :");
        services.setFont(new Font("Raleway",Font.BOLD,18));
        services.setBounds(100,430,200,30);
        add(services);

        c1 = new JCheckBox("ATM CARD");
        c1.setFont(new Font("Raleway",Font.BOLD,14));
        c1.setBackground(new Color(252,223,76));
        c1.setBounds(100,470,200,30);
        add(c1); //using checkbox as multiple options may get selected.

        c2 = new JCheckBox("NET BANKING");
        c2.setFont(new Font("Raleway",Font.BOLD,14));
        c2.setBackground(new Color(252,223,76));
        c2.setBounds(100,500,200,30);
        add(c2);

        c3 = new JCheckBox("MOBILE BANKING");
        c3.setFont(new Font("Raleway",Font.BOLD,14));
        c3.setBounds(350,470,400,40);
        c3.setBackground(new Color(252,223,76));
        c3.setForeground(Color.BLACK);
        add(c3);

        c4 = new JCheckBox("EMAIL ALERTS");
        c4.setFont(new Font("Raleway",Font.BOLD,14));
        c4.setBackground(new Color(252,223,76));
        c4.setBounds(350,500,200,30);
        add(c4);

        c5 = new JCheckBox("CHEQUE BOOK");
        c5.setFont(new Font("Raleway",Font.BOLD,14));
        c5.setBackground(new Color(252,223,76));
        c5.setBounds(100,530,200,30);
        add(c5);

        c6 = new JCheckBox("E-STATEMENT");
        c6.setFont(new Font("Raleway",Font.BOLD,14));
        c6.setBackground(new Color(252,223,76));
        c6.setBounds(350,530,200,30);
        add(c6); // done adding all the services

        c7 = new JCheckBox("I hereby declare that the information provided above is true and correct to the best of my knowledge and belief." , true); // wrote true as everytime it will be auto tick
        c7.setFont(new Font("Raleway",Font.BOLD,13));
        c7.setBackground(new Color(252,223,76));
        c7.setBounds(100,590,800,30);
        add(c7); // done with declaration

        JLabel formno2 = new JLabel("FORM NO :");
        formno2.setFont(new Font("Raleway",Font.BOLD,18));
        formno2.setBounds(600,10,150,30);
        add(formno2);

        JLabel formno3 = new JLabel(formNo);
        formno3.setFont(new Font("Raleway",Font.BOLD,18));
        formno3.setBounds(700,10,150,30);
        add(formno3); // used same formno size and all so it remains the same in signup all time.

        submit = new JButton("SUBMIT");
        submit.setFont(new Font("Raleway",Font.BOLD,18));
        submit.setBackground(Color.white);
        submit.setForeground(Color.BLACK);
        submit.addActionListener(this);
        submit.setBounds(120,640,200,30);
        add(submit);

        cancel = new JButton("CANCEL");
        cancel.setFont(new Font("Raleway",Font.BOLD,18));
        cancel.setBackground(Color.white);
        cancel.setForeground(Color.BLACK);
        cancel.addActionListener(this);
        cancel.setBounds(500,640,200,30);
        add(cancel);

        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(252, 223, 76));
        setVisible(true); // to make everything visible
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String  acctype = null;
        if(but1.isSelected()){
            acctype = "SAVINGS ACCOUNT";
        } else if (but2.isSelected()) {
            acctype = "CURRENT ACCOUNT";
        } else if (but3.isSelected()) {
            acctype = "FIXED DEPOSIT ACCOUNT";
        } else if (but4.isSelected()) {
            acctype = "RECURRING DEPOSIT ACCOUNT";
        }
        Random ran = new Random();
        long first7 = (ran.nextLong() % 90000000L) + 1409963000000000L; // it will generate random card no.
        String cardno = "" + Math.abs(first7);

        long first3 = (ran.nextLong() % 9000L) + 1000L;
        String pin = "" + Math.abs(first3); //it will generate random pin no.

        String serv = null;
        if (c1.isSelected()){
            serv = serv + "ATM CARD";
        } else if (c2.isSelected()) {
            serv = serv + "NET BANKING";
        } else if (c3.isSelected()) {
            serv = serv + "MOBILE BANKING";
        } else if (c4.isSelected()) {
            serv = serv + "EMAIL ALERTS";
        } else if (c5.isSelected()) {
            serv = serv + "CHEQUE BOOK";
        } else if (c6.isSelected()) {
            serv = serv + "E-STATEMENT";

        }
        try {
            if(e.getSource()== submit){ //if user selects submit then only these values will be sent to database
                if (acctype.equals("")){
                    JOptionPane.showMessageDialog(null, "Please fill all the fields !");
                }else {
                    connect c1 = new connect();
                    String q1 = "insert into signupthree values ( '"+formNo+"', '"+acctype+"', '"+cardno+"', '"+pin+"', '"+serv+"' )";  // this values for signupthree table in database
                    String q2 = "insert into login values ( '"+formNo+"', '"+cardno+"', '"+pin+"')";  //this for login table
                    c1.statement.executeUpdate(q1);
                    c1.statement.executeUpdate(q2);
                    JOptionPane.showMessageDialog(null, "CARD NUMBER :" + cardno + "\n PIN :" + pin);
                    new Deposit(pin);
                    setVisible(false);
                }
            } else if (e.getSource() == cancel) { // if user selects cancel then it will close / exit
                System.exit(0);
            }
        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup3("");

    }
}

