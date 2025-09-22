package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

public class Signup2 extends JFrame implements ActionListener {
    JRadioButton r1 , r2 ,r3 ,r4;
    JButton next;
    JComboBox combobox , combobox2 , combobox3 , combobox4 , combobox5; // for religion dropdown , occupation,category and many
    JTextField textpan, textadhaar;
    String formNo;
    Signup2(String formNo){

        super("APPLICATION FORM");

        ImageIcon bank = new ImageIcon(ClassLoader.getSystemResource("Icons/bank.png"));
        Image i2= bank.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(150,5,100,100);
        add(image); // added bank photo at the left top

        this.formNo = formNo;

        JLabel page2 = new JLabel("PAGE 2 :");
        page2.setFont(new Font("Raleway",Font.BOLD,22));
        page2.setBounds(300,30,600,40);
        add(page2);

        JLabel additional = new JLabel("ADDITIONAL DETAILS :");
        additional.setFont(new Font("Raleway",Font.BOLD,22));
        additional.setBounds(300,60,600,40);
        add(additional);

        JLabel religion = new JLabel("RELIGION :");
        religion.setFont(new Font("Raleway",Font.BOLD,18));
        religion.setBounds(100,120,100,30);
        add(religion);

        String rel[] = {"HINDU", "MUSLIM", "CHRISTIAN", "SIKH", "JAIN", "BUDDHIST", "OTHERS"}; // making a string array for dropdown user will select directly
        combobox = new JComboBox(rel);
        combobox.setBackground(new Color(76,231,252));
        combobox.setFont(new Font("Raleway",Font.BOLD,14));
        combobox.setBounds(350,120,320,30);
        add(combobox); // done adding the dropdown for religion section.

        JLabel category = new JLabel("CATEGORY :");
        category.setFont(new Font("Raleway",Font.BOLD,18));
        category.setBounds(100,160,200,30);
        add(category);

        String cate[]= {"GENERAL", "SC", "ST", "OBC", "OTHER"};
        combobox2 = new JComboBox(cate);
        combobox2.setBackground(new Color(76,231,252));
        combobox2.setFont(new Font("Raleway",Font.BOLD,14));
        combobox2.setBounds(350,160,320,30);
        add(combobox2); // added category same as religion using combobox dropdown.

        JLabel income = new JLabel("INCOME :");
        income.setFont(new Font("Raleway",Font.BOLD,18));
        income.setBounds(100,200,200,30);
        add(income);

        String inco[]= {"Less than 100000", "100000 - 500000", "Above 500000"};
        combobox3 = new JComboBox(inco);
        combobox3.setBackground(new Color(76,231,252));
        combobox3.setFont(new Font("Raleway",Font.BOLD,14));
        combobox3.setBounds(350,200,320,30);
        add(combobox3); // added income same as religion using combobox dropdown.

        JLabel education = new JLabel("EDUCATION :");
        education.setFont(new Font("Raleway",Font.BOLD,18));
        education.setBounds(100,240,200,30);
        add(education);

        String edu[]= {"ILLITERATE", "NON-GRADUATE", "DOCTRATE", "GRADUATED", "OTHERS"};
        combobox4 = new JComboBox(edu);
        combobox4.setBackground(new Color(76,231,252));
        combobox4.setFont(new Font("Raleway",Font.BOLD,14));
        combobox4.setBounds(350,240,320,30);
        add(combobox4); // added education same as religion using combobox dropdown.

        JLabel occupation = new JLabel("OCCUPATION :");
        occupation.setFont(new Font("Raleway",Font.BOLD,18));
        occupation.setBounds(100,280,200,30);
        add(occupation);

        String occu[]= {"SALARIED", "BUSINESS", "STUDENT", "HOUSEWIFE", "SELF-EMPLOYED", "UNEMPLOYED", "OTHERS"};
        combobox5 = new JComboBox(occu);
        combobox5.setBackground(new Color(76,231,252));
        combobox5.setFont(new Font("Raleway",Font.BOLD,14));
        combobox5.setBounds(350,280,320,30);
        add(combobox5); // added occupation same as religion using combobox dropdown.

        JLabel pan = new JLabel("PAN NUMBER :");
        pan.setFont(new Font("Raleway",Font.BOLD,18));
        pan.setBounds(100,320,200,30);
        add(pan);

        textpan = new JTextField();
        textpan.setFont(new Font("Raleway",Font.BOLD,18));
        textpan.setBounds(350,320,200,30);
        add(textpan); //added pan number using textfields

        JLabel adhaar = new JLabel("AADHAR NUMBER :");
        adhaar.setFont(new Font("Raleway",Font.BOLD,18));
        adhaar.setBounds(100,360,200,30);
        add(adhaar);

        textadhaar = new JTextField();
        textadhaar.setFont(new Font("Raleway",Font.BOLD,18));
        textadhaar.setBounds(350,360,200,30);
        add(textadhaar); //added aadhar number using textfields

        JLabel citizen = new JLabel("SENIOR CITIZEN :");
        citizen.setFont(new Font("Raleway",Font.BOLD,18));
        citizen.setBounds(100,400,200,30);
        add(citizen);

        r1 = new JRadioButton("YES");
        r1.setFont(new Font("Raleway",Font.BOLD,14));
        r1.setBackground(new Color(76,231,252));
        r1.setBounds(350,400,80,30);
        add(r1); // added radio buttons for senior citizen.

        r2 = new JRadioButton("NO");
        r2.setFont(new Font("Raleway",Font.BOLD,14));
        r2.setBackground(new Color(76,231,252));
        r2.setBounds(450,400,80,30);
        add(r2); // added radio buttons for senior citizen.

        ButtonGroup group = new ButtonGroup();
        group.add(r1);
        group.add(r2); // we grouped both as if one selected then other is automatically unselected.

        JLabel account = new JLabel("EXISTING ACCOUNT :");
        account.setFont(new Font("Raleway",Font.BOLD,18));
        account.setBounds(100,440,400,30);
        add(account);

        r3 = new JRadioButton("YES");
        r3.setFont(new Font("Raleway",Font.BOLD,14));
        r3.setBackground(new Color(76,231,252));
        r3.setBounds(350,440,80,30);
        add(r3);

        r4 = new JRadioButton("NO");
        r4.setFont(new Font("Raleway",Font.BOLD,14));
        r4.setBackground(new Color(76,231,252));
        r4.setBounds(450,440,80,30);
        add(r4); // added buttons for account existing or not

        ButtonGroup group2 = new ButtonGroup();
        group2.add(r3);
        group2.add(r4); // we grouped both as if one selected then other is automatically unselected.

        JLabel formno2 = new JLabel("FORM NO :");
        formno2.setFont(new Font("Raleway",Font.BOLD,18));
        formno2.setBounds(600,10,150,30);
        add(formno2);

        JLabel formno3 = new JLabel(formNo);
        formno3.setFont(new Font("Raleway",Font.BOLD,18));
        formno3.setBounds(700,10,150,30);
        add(formno3);

        next = new JButton("Next");
        next.setFont(new Font("Raleway",Font.BOLD,18));
        next.setBackground(Color.white);
        next.setForeground(Color.BLACK);
        next.addActionListener(this);
        next.setBounds(570,640,100,30);
        add(next);


        setLayout(null);
        setSize(850,750);
        setLocation(450,80);
        getContentPane().setBackground(new Color(76, 231, 252));
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // from here we get the user input data and store in a string and then add it to the table in database.
        String rel =(String) combobox.getSelectedItem();
        String cate =(String) combobox2.getSelectedItem();
        String inco =(String) combobox3.getSelectedItem();
        String edu =(String) combobox4.getSelectedItem();
        String occu =(String) combobox5.getSelectedItem();
        String pan = textpan.getText();
        String aadhar = textadhaar.getText();
        String snr_cit = null;
        if (r1.isSelected()){
            snr_cit="YES";
        } else if (r2.isSelected()) {
            snr_cit="No";

        }
        String exist_acc = null;
        if (r3.isSelected()){
            exist_acc="Yes";

        } else if (r4.isSelected()) {
            exist_acc="No";

        }
        try {
            if (textpan.getText().equals("") || textadhaar.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Please fill all the fields !");
            }else {
                connect c1=new connect();
                String q = "insert into signuptwo values ('"+formNo+"', '"+rel+"', '"+cate+"', '"+inco+"', '"+edu+"', '"+occu+"', '"+pan+"', '"+aadhar+"', '"+snr_cit+"', '"+exist_acc+"' )";
                c1.statement.executeUpdate(q);
                new Signup3(formNo); // to send the formno to signup 3 page..
                setVisible(false);
            }


        } catch (Exception E) {
            E.printStackTrace();
        }

    }

    public static void main(String[] args) {

        new Signup2("");
    }
}

