package com.form;



import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextArea;
import java.awt.TextComponent;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.awt.event.AdjustmentEvent;
import java.awt.event.AdjustmentListener;
import java.awt.Scrollbar;




public class myform extends Frame implements ActionListener,AdjustmentListener{
	
	     String URL = "jdbc:mysql://localhost:3306/studentdb";
	     String USER = "root";
	     String PASS = "M@dhuri725";

	    Connection conn = null;
	    PreparedStatement preparedStatement = null;
	     
	    
	        // TEXTFIELDS
	        TextField tfFirst, tfMiddle, tfLast, tfEmail, tfMobile;

	        // LABELS
	        Label lFirst, lMiddle, lLast, lEmail, lMobile, lGender, lAddress, lSlan, lAge, lAgeValue;

	        TextArea area;

	        Checkbox r1, r2;
	        Checkbox c1, c2, c3, c4;

	        Button submit, clear;

	        // AGE SCROLLBAR
	        Scrollbar ageBar;
	        int age = 18; // default age

	        public myform() {
	            super("My Admission Form");

	            setSize(500, 950);
	            setLayout(null);

	            CheckboxGroup cbg = new CheckboxGroup();

	            // ===== Buttons =====
	            submit = new Button("Submit");
	            clear = new Button("Clear");

	            // ===== Labels =====
	            lFirst = new Label("First Name");
	            lMiddle = new Label("Middle Name");
	            lLast = new Label("Last Name");
	            lEmail = new Label("Email");
	            lMobile = new Label("Mobile No");
	            lGender = new Label("Gender");
	            lAddress = new Label("Address");
	            lSlan = new Label("Select Programming Language");
	            lAge = new Label("Age");
	            lAgeValue = new Label("Selected Age: 18");

	            // ===== TextFields =====
	            tfFirst = new TextField();
	            tfMiddle = new TextField();
	            tfLast = new TextField();
	            tfEmail = new TextField();
	            tfMobile = new TextField();

	            area = new TextArea();

	            // ===== Radio Buttons =====
	            r1 = new Checkbox("Male", cbg, false);
	            r2 = new Checkbox("Female", cbg, false);

	            // ===== Checkboxes =====
	            c1 = new Checkbox("Java");
	            c2 = new Checkbox("Python");
	            c3 = new Checkbox("C");
	            c4 = new Checkbox("C++");

	            // ===== AGE SCROLLBAR =====
	            ageBar = new Scrollbar(Scrollbar.HORIZONTAL, age, 1, 6, 101);  
	            ageBar.addAdjustmentListener(this);

	            // ===== Set Bounds =====
	            lFirst.setBounds(30, 50, 100, 20);
	            tfFirst.setBounds(140, 50, 250, 25);

	            lMiddle.setBounds(30, 90, 100, 20);
	            tfMiddle.setBounds(140, 90, 250, 25);

	            lLast.setBounds(30, 130, 100, 20);
	            tfLast.setBounds(140, 130, 250, 25);

	            lEmail.setBounds(30, 170, 100, 20);
	            tfEmail.setBounds(140, 170, 250, 25);

	            lMobile.setBounds(30, 210, 100, 20);
	            tfMobile.setBounds(140, 210, 250, 25);

	            // ===== AGE =====
	            lAge.setBounds(30, 250, 100, 20);
	            ageBar.setBounds(140, 250, 250, 25);
	            lAgeValue.setBounds(140, 280, 200, 20);

	            lGender.setBounds(30, 320, 100, 20);
	            r1.setBounds(140, 320, 80, 25);
	            r2.setBounds(240, 320, 100, 25);

	            lAddress.setBounds(30, 360, 100, 20);
	            area.setBounds(140, 360, 250, 120);

	            lSlan.setBounds(30, 500, 200, 20);
	            c1.setBounds(30, 530, 80, 20);
	            c2.setBounds(130, 530, 80, 20);
	            c3.setBounds(230, 530, 80, 20);
	            c4.setBounds(330, 530, 80, 20);

	            submit.setBounds(150, 600, 80, 30);
	            clear.setBounds(250, 600, 80, 30);

	            // ===== Add Components =====
	            add(lFirst); add(tfFirst);
	            add(lMiddle); add(tfMiddle);
	            add(lLast); add(tfLast);
	            add(lEmail); add(tfEmail);
	            add(lMobile); add(tfMobile);

	            add(lAge); 
	            add(ageBar);
	            add(lAgeValue);

	            add(lGender); add(r1); add(r2);
	            add(lAddress); add(area);
	            add(lSlan); add(c1); add(c2); add(c3); add(c4);

	            add(submit);
	            add(clear);

	            submit.addActionListener(this);
	            clear.addActionListener(this);

	            addWindowListener(new WindowAdapter() {
	                public void windowClosing(WindowEvent e) {
	                    dispose();
	                    System.exit(0);
	                }
	            });

	            setVisible(true);
	        }

	        public static void main(String[] args) {
	            new myform();
	        }

	        @Override
	        public void actionPerformed(ActionEvent e) {
	            Button btn = (Button) e.getSource();

	            // CLEAR BUTTON
	            if (btn == clear) {
	                tfFirst.setText("");
	                tfMiddle.setText("");
	                tfLast.setText("");
	                tfEmail.setText("");
	                tfMobile.setText("");
	                area.setText("");

	                ageBar.setValue(18);
	                lAgeValue.setText("Selected Age: 18");

	                r1.setState(true);
	                r2.setState(false);

	                c1.setState(false);
	                c2.setState(false);
	                c3.setState(false);
	                c4.setState(false);

	                System.out.println("Form cleared!");
	                return;
	            }

	            // SUBMIT BUTTON
	            try {
	                Class.forName("com.mysql.cj.jdbc.Driver");
	                conn = DriverManager.getConnection(URL, USER, PASS);

	                String langs = "";
	                if (c1.getState()) langs += "Java ";
	                if (c2.getState()) langs += "Python ";
	                if (c3.getState()) langs += "C ";
	                if (c4.getState()) langs += "C++ ";

	                String sql = "INSERT INTO myform (first_name, middle_name, last_name, email, mobile, age, gender, address, language) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	                preparedStatement = conn.prepareStatement(sql);

	                preparedStatement.setString(1, tfFirst.getText());
	                preparedStatement.setString(2, tfMiddle.getText());
	                preparedStatement.setString(3, tfLast.getText());
	                preparedStatement.setString(4, tfEmail.getText());
	                preparedStatement.setString(5, tfMobile.getText());
	                preparedStatement.setInt(6, age);
	                preparedStatement.setString(7, (r1.getState() ? "Male" : "Female"));
	                preparedStatement.setString(8, area.getText());
	                preparedStatement.setString(9, langs);

	                int rows = preparedStatement.executeUpdate();
	                System.out.println(rows > 0 ? "Record Inserted!" : "Insert Failed.");

	            } catch (Exception ex) {
	                System.err.println(ex);
	            } finally {
	                try {
	                    if (preparedStatement != null) preparedStatement.close();
	                    if (conn != null) conn.close();
	                } catch (Exception ex) {
	                    System.err.println(ex);
	                }
	            }
	        }

	        // ===== SCROLLBAR AGE LISTENER =====
	        @Override
	        public void adjustmentValueChanged(AdjustmentEvent e) {
	            if (e.getSource() == ageBar) {
	                age = ageBar.getValue();
	                lAgeValue.setText("Selected Age: " + age);
	            }
	        }
	    }