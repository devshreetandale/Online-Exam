// import javax.swing.*;
// import java.awt.event.*;

// public class OnlineExam extends JFrame implements ActionListener {

//     JTextField user;
//     JPasswordField pass;
//     JRadioButton op1, op2, op3, op4;
//     JButton login, submit;
//     int score = 0;

//     OnlineExam() {
//         setTitle("Online Exam");
//         setSize(350,250);
//         setLayout(null);

//         user = new JTextField();
//         pass = new JPasswordField();
//         login = new JButton("Login");

//         add(new JLabel("User")).setBounds(30,30,80,25);
//         add(user).setBounds(120,30,120,25);
//         add(new JLabel("Pass")).setBounds(30,70,80,25);
//         add(pass).setBounds(120,70,120,25);
//         add(login).setBounds(120,110,100,30);

//         login.addActionListener(this);
//         setVisible(true);
//         setDefaultCloseOperation(EXIT_ON_CLOSE);
//     }

//     public void actionPerformed(ActionEvent e) {

//         if (e.getSource() == login) {
//             if (user.getText().equals("admin") &&
//                 new String(pass.getPassword()).equals("123")) {

//                 getContentPane().removeAll();

//                 add(new JLabel("Java is a ?")).setBounds(20,20,200,25);
//                 op1 = new JRadioButton("Programming Language");
//                 op2 = new JRadioButton("Database");
//                 op3 = new JRadioButton("Browser");
//                 op4 = new JRadioButton("OS");

//                 ButtonGroup bg = new ButtonGroup();
//                 bg.add(op1); bg.add(op2); bg.add(op3); bg.add(op4);

//                 op1.setBounds(20,50,250,25);
//                 op2.setBounds(20,80,250,25);
//                 op3.setBounds(20,110,250,25);
//                 op4.setBounds(20,140,250,25);

//                 submit = new JButton("Submit");
//                 submit.setBounds(120,170,100,30);

//                 add(op1); add(op2); add(op3); add(op4); add(submit);
//                 submit.addActionListener(this);

//                 revalidate();
//                 repaint();
//             } else {
//                 JOptionPane.showMessageDialog(this,"Invalid Login");
//             }
//         }

//         else if (e.getSource() == submit) {
//             score = op1.isSelected() ? 1 : 0;
//             JOptionPane.showMessageDialog(this,"Score : " + score);
//             System.exit(0);
//         }
//     }

//     public static void main(String[] args) {
//         new OnlineExam();
//     }
// }

import javax.swing.*;
import java.awt.event.*;

public class OnlineExam extends JFrame implements ActionListener {

    JTextField user;
    JPasswordField pass;
    JButton login, submit;

    JRadioButton op1, op2, op3, op4;
    ButtonGroup bg;

    JLabel timeLabel;
    Timer timer;
    int time = 30;
    int score = 0;

    OnlineExam() {
        setTitle("Online Exam");
        setSize(400, 300);
        setLayout(null);

        add(new JLabel("Username")).setBounds(30, 30, 80, 25);
        user = new JTextField();
        add(user).setBounds(120, 30, 120, 25);

        add(new JLabel("Password")).setBounds(30, 70, 80, 25);
        pass = new JPasswordField();
        add(pass).setBounds(120, 70, 120, 25);

        login = new JButton("Login");
        login.setBounds(120, 110, 100, 30);
        add(login);

        login.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        // LOGIN BUTTON
        if (e.getSource() == login) {

            if (user.getText().equals("admin") &&
                new String(pass.getPassword()).equals("123")) {

                getContentPane().removeAll();

                JLabel q = new JLabel("Q1: Java is a ?");
                q.setBounds(20, 20, 300, 25);
                add(q);

                op1 = new JRadioButton("Programming Language");
                op2 = new JRadioButton("Database");
                op3 = new JRadioButton("Browser");
                op4 = new JRadioButton("Operating System");

                bg = new ButtonGroup();
                bg.add(op1); bg.add(op2); bg.add(op3); bg.add(op4);

                op1.setBounds(20, 50, 250, 25);
                op2.setBounds(20, 80, 250, 25);
                op3.setBounds(20, 110, 250, 25);
                op4.setBounds(20, 140, 250, 25);

                add(op1); add(op2); add(op3); add(op4);

                submit = new JButton("Submit");
                submit.setBounds(120, 180, 100, 30);
                add(submit);
                submit.addActionListener(this);

                // TIMER LABEL
                timeLabel = new JLabel("Time: 30");
                timeLabel.setBounds(300, 10, 80, 25);
                add(timeLabel);

                // TIMER
                timer = new Timer(1000, new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        time--;
                        timeLabel.setText("Time: " + time);

                        if (time == 0) {
                            timer.stop();
                            submitExam();
                        }
                    }
                });
                timer.start();

                revalidate();
                repaint();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        }

        // SUBMIT BUTTON
        else if (e.getSource() == submit) {
            timer.stop();
            submitExam();
        }
    }

    void submitExam() {
        score = op1.isSelected() ? 1 : 0;
        JOptionPane.showMessageDialog(this, "Exam Submitted\nScore: " + score);
        System.exit(0);
    }

    public static void main(String[] args) {
        new OnlineExam();
    }
}

