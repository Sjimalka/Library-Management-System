/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms1;

import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.TableColumnModel;
/**
 *
 * @author Deshan
 */
public class ManageMembers extends javax.swing.JFrame {
     String Quary="select * from students order by m_id asc;";
     String type="";
     String gender="";
     String dept_id="";
     String batch_id="";
     String RegistationNumber="";
     String member_id="";
     String[] regnoSplit;
     String tableselectid;
     
    /**
     * Creates new form ManageMembers
     */
    public ManageMembers() {
        initComponents();
        LoadDataForTable(Quary);
        nametxt.requestFocus();
    }
    connection con =new connection();
    
    void LoadDataForTable(String Query){
            String[] columnNames = {"Member Id", "Reg.no", "Full Name", "Address","No of Borrow",};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
            try {
                
                ResultSet rs=con.s.executeQuery(Query);
                while(rs.next()){
                String[] data = {rs.getString("m_id"),rs.getString("reg_no"),rs.getString("full_name"),rs.getString("address"),rs.getString("no_of_borrow")} ;
                tableModel.addRow(data);
 
            }
            jTable1.setModel(tableModel);
            jTable1.setAutoResizeMode(jTable1.AUTO_RESIZE_NEXT_COLUMN);
            TableColumnModel colModel=jTable1.getColumnModel();
            colModel.getColumn(0).setPreferredWidth(130);    
            colModel.getColumn(1).setPreferredWidth(110);
            colModel.getColumn(2).setPreferredWidth(100);
            colModel.getColumn(3).setPreferredWidth(130);
            } catch (SQLException e) {
            e.printStackTrace();
            }
    }
    public void generate_RegNo(){
        if(dept1.getSelectedItem().toString()=="IT"){
            dept_id ="IT";
        }else if(dept1.getSelectedItem().toString()=="English"){
            dept_id ="EN";
        }else if(dept1.getSelectedItem().toString()=="Acountancy"){
            dept_id ="AC";
        }
        batch_id = batch1.getSelectedItem().toString();
        
        RegistationNumber="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/"+regnotxt.getText();
    }
    public void generate_id(){
        
        if(dept1.getSelectedItem().toString()=="IT"){
            dept_id ="IT";
        }else if(dept1.getSelectedItem().toString()=="English"){
            dept_id ="EN";
        }else if(dept1.getSelectedItem().toString()=="Acountancy"){
            dept_id ="AC";
        }
        batch_id = batch1.getSelectedItem().toString();
        
        RegistationNumber="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/%";
        member_id="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/"+"LIB/";
        try {
                
                
                ResultSet rs=con.s.executeQuery("select trim('"+member_id+"' from m_id) as max_num from students where reg_no like '"+RegistationNumber+"' order by length(max_num) desc,max_num desc limit 1;");
                
                    if(!rs.next()){
                        member_id="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/"+"LIB/1";
                        
                    }else{
                        int member_id_no=Integer.parseInt(rs.getString("max_num"));
                        member_id_no++;
                        
                        member_id="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/"+"LIB/"+Integer.toString(member_id_no);
                    }
                    m_id.setText(member_id);
            
            } catch (SQLException e) {
            e.printStackTrace();
            }
        
    }
    public String searchingFilter(){
    String search_Value="";
    String culumnname="";
    String dept_s="";
    String batch_s="";
    String type_s="";
    String quary2="";

    if(!searchtxt.getText().equals("")){
        if(selecetcolumn.getSelectedItem().toString()=="Member id"){
    culumnname="m_id";
    }
    if(selecetcolumn.getSelectedItem().toString()=="Reg no"){
    culumnname="reg_no";
    }
    if(selecetcolumn.getSelectedItem().toString()=="Name"){
    culumnname="full_name";
    }
    search_Value=searchtxt.getText();
    quary2=" where "+culumnname+" like '"+"%"+search_Value+"%"+"'";
    }
    
    if(!dept2.getSelectedItem().toString().equals("All")){
        
    if(dept2.getSelectedItem().toString().equals("IT")){
    dept_s="/IT/";
    }
    if(dept2.getSelectedItem().toString().equals("Acountancy")){
    dept_s="/AC/";
    }
    if(dept2.getSelectedItem().toString().equals("English")){
    dept_s="/EN/";
    }
    if(quary2.equals("")){
    quary2+=" where reg_no like '"+"%"+dept_s+"%"+"'";
    }else{
    quary2+=" and reg_no like '"+"%"+dept_s+"%"+"'";
    }
    }

    if(!batch2.getSelectedItem().toString().equals("All")){
    batch_s=batch2.getSelectedItem().toString();
    if(quary2.equals("")){
        quary2+=" where reg_no like '"+"%"+"/"+batch_s+"/"+"%"+"'";
    }else{
        quary2+=" and reg_no like '"+"%"+"/"+batch_s+"/"+"%"+"'";
    }
    }

    if(!type2.getSelectedItem().toString().equals("All")){
    if(type2.getSelectedItem().toString().equals("Full Time")){
    type_s="/F/";
    }
    if(type2.getSelectedItem().toString().equals("Part Time")){
    type_s="/P/";
    }
    if(quary2.equals("")){
    quary2+=" where reg_no like '"+"%"+type_s+"%"+"'";
    }else{
    quary2+=" and reg_no like '"+"%"+type_s+"%"+"'";
    }
    }

    Quary="select * from students"+quary2+" order by reg_no asc"+";";
    //System.out.println(Quary);
    return Quary;

    }
    boolean checkFieldsNotEmpty(){
        boolean NotEmpty=true;
        String a="",b="",c="",d="",e="",f="",g="";
        if(m_id.getText().equals("")){NotEmpty=false;a="Id not Generated\n";}
        if(nametxt.getText().equals("")){NotEmpty=false;b="Pleace Fill Name !\n";}
        if(add.getText().equals("")){NotEmpty=false;c="Pleace Fill Address !\n";}
        if(pno.getText().equals("")){NotEmpty=false;d="Pleace Fill Contact No !\n";}
        if(regnotxt.getText().equals("")){NotEmpty=false;e="Pleace Fill Reg.no !\n";}
        if(male.isSelected()==female.isSelected()){NotEmpty=false;f="Pleace Select Gender !\n";}
        if(p_time.isSelected()==f_time.isSelected()){NotEmpty=false;g="Pleace Select Couse type !\n";}
        if(NotEmpty==false){
            String errorM=a+b+c+d+e+f+g;
            JOptionPane.showMessageDialog(null, errorM, "Error", JOptionPane.WARNING_MESSAGE);
        }
        return NotEmpty;
    }
    boolean checkFieldsDataTypes(){
        boolean NotDtype=true;
        String a="",b="",c="";
        if(!nametxt.getText().matches("[a-zA-Z]+")){NotDtype=false;a="Pleace Only Use Latters for Fill Name !\n";}
        if(!pno.getText().matches("[0-9]+")){NotDtype=false;b="Pleace Only Use Numbers for Fill Contact No !\n";}
        else if(pno.getText().charAt(0)=='0'){
            if(!(pno.getText().length()==10)){NotDtype=false;b="Pleace Fill Full Contact No !\n";
            }
        }else if(!(pno.getText().length()==9)){NotDtype=false;b="Pleace Fill Full Contact No !\n";
        }
            
            
        if(!regnotxt.getText().matches("[0-9]+")){NotDtype=false;c="Pleace Only Use Numbers for Fill Reg.no !\n";}
        if(NotDtype==false){
            String errorM=a+b+c;
            JOptionPane.showMessageDialog(null, errorM, "Error", JOptionPane.WARNING_MESSAGE);
        }
        return NotDtype;
    }
    void emptyFields(){
            jTable1.clearSelection();
            m_id.setText("");
            nametxt.setText("");
            add.setText("");
            pno.setText("");
            male.setSelected(false);
            female.setSelected(false);
            p_time.setSelected(false);
            f_time.setSelected(false);
            regnotxt.setText("");
            ADD.setText("Add");
    }
    //boolean CheckDataTypes(){
        //String car=nametxt.getType();
    //}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        dept1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        regnotxt = new javax.swing.JTextField();
        nametxt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        batch1 = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        f_time = new javax.swing.JCheckBox();
        p_time = new javax.swing.JCheckBox();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        male = new javax.swing.JCheckBox();
        female = new javax.swing.JCheckBox();
        ADD = new javax.swing.JButton();
        UPDATE = new javax.swing.JButton();
        DELETE = new javax.swing.JButton();
        searchtxt = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        dept2 = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        batch2 = new javax.swing.JComboBox<>();
        Batchtxt = new javax.swing.JLabel();
        type2 = new javax.swing.JComboBox<>();
        coursetxt = new javax.swing.JLabel();
        selecetcolumn = new javax.swing.JComboBox<>();
        m_id = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        add = new javax.swing.JTextArea();
        pno = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("M Id");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel2.setText("Full Name");

        dept1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "IT", "English", "Acountancy" }));
        dept1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dept1ActionPerformed(evt);
            }
        });
        dept1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                dept1KeyPressed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setText("student Reg.no");

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel5.setText("Year of Batch");

        regnotxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regnotxtActionPerformed(evt);
            }
        });

        nametxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nametxtKeyPressed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel6.setText("Department");

        batch1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2022" }));
        batch1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batch1ActionPerformed(evt);
            }
        });
        batch1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                batch1KeyPressed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel7.setText("Course Type");

        f_time.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        f_time.setText("Full Time");
        f_time.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                f_timeItemStateChanged(evt);
            }
        });
        f_time.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                f_timeStateChanged(evt);
            }
        });
        f_time.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                f_timeActionPerformed(evt);
            }
        });
        f_time.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                f_timeKeyPressed(evt);
            }
        });

        p_time.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        p_time.setText("Part Time");
        p_time.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                p_timeItemStateChanged(evt);
            }
        });
        p_time.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                p_timeStateChanged(evt);
            }
        });
        p_time.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                p_timeActionPerformed(evt);
            }
        });
        p_time.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                p_timeKeyPressed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null}
            },
            new String [] {
                "N.I.C No", "Reg. NO", "Full Name", "No of Borrowed Books"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel8.setText("Gender");

        male.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        male.setText("Male");
        male.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                maleActionPerformed(evt);
            }
        });
        male.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                maleKeyPressed(evt);
            }
        });

        female.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        female.setText("Female");
        female.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femaleActionPerformed(evt);
            }
        });
        female.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                femaleKeyPressed(evt);
            }
        });

        ADD.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        ADD.setText("Add");
        ADD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDActionPerformed(evt);
            }
        });

        UPDATE.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        UPDATE.setText("Update");
        UPDATE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATEActionPerformed(evt);
            }
        });

        DELETE.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        DELETE.setText("Delete");
        DELETE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETEActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton2.setText("Search");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        dept2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "IT", "English", "Acountancy" }));
        dept2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                dept2ItemStateChanged(evt);
            }
        });
        dept2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dept2ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel9.setText("Short By");

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel11.setText("Deprt");

        batch2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "2022" }));
        batch2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                batch2ItemStateChanged(evt);
            }
        });
        batch2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batch2ActionPerformed(evt);
            }
        });

        Batchtxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Batchtxt.setText("Batch");

        type2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Full Time", "Part Time" }));
        type2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                type2ItemStateChanged(evt);
            }
        });
        type2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                type2ActionPerformed(evt);
            }
        });

        coursetxt.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        coursetxt.setText("Cour.Typ");

        selecetcolumn.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Member id", "Reg no", "Name" }));

        m_id.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        m_id.setText("m id");

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel10.setText("Address");

        add.setColumns(20);
        add.setRows(5);
        jScrollPane1.setViewportView(add);

        pno.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                pnoCaretUpdate(evt);
            }
        });
        pno.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pnoKeyPressed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel12.setText("Contact No");

        jButton6.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        jButton6.setText("+");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(ADD, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(UPDATE, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(DELETE, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel12))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(male)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(female))
                                    .addComponent(dept1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(nametxt, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                                    .addComponent(m_id)
                                    .addComponent(pno, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addComponent(batch1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton6))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(f_time)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(p_time))
                                    .addComponent(regnotxt, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(searchtxt, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(selecetcolumn, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(2, 2, 2)
                        .addComponent(dept2, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Batchtxt)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(batch2, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(coursetxt)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(type2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 608, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchtxt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(selecetcolumn, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dept2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(Batchtxt)
                    .addComponent(batch2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(coursetxt)
                    .addComponent(type2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(m_id)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nametxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(male)
                            .addComponent(female))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(0, 24, Short.MAX_VALUE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(pno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(dept1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(batch1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton6))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(f_time)
                            .addComponent(p_time))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(regnotxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ADD, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DELETE, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(UPDATE, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(42, 42, 42))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void regnotxtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regnotxtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_regnotxtActionPerformed

    public void ADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDActionPerformed
        // TODO add your handling code here:
        
        if(ADD.getText().equals("Add")){
            if(checkFieldsNotEmpty()&&checkFieldsDataTypes()){
        
        String RegistationNumber="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/"+regnotxt.getText();//create registation number
        try {
            con.s.executeUpdate("INSERT INTO students VALUES('"+m_id.getText()+"','"+RegistationNumber+"','"+nametxt.getText()+"','"+gender+"','"+add.getText()+"',"+pno.getText()+",'0')");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //Quary="select m_id,reg_no,full_name from students order by reg_no asc";
        LoadDataForTable(Quary);
        //clear text fields
        emptyFields();
            }
        }else if(ADD.getText().equals("New")){
            emptyFields();
        }
        
    }//GEN-LAST:event_ADDActionPerformed

    private void dept2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_dept2ItemStateChanged
        // TODO add your handling code here:
        /*String sd=dept2.getSelectedItem().toString();
        if(sd=="All"){
            batch2.setVisible(false);
            Batchtxt.setVisible(false);
            type2.setVisible(false);
            coursetxt.setVisible(false);
        }else{
            batch2.setVisible(true);
            Batchtxt.setVisible(true);
            type2.setVisible(true);
            coursetxt.setVisible(true);
        }*/
       
    }//GEN-LAST:event_dept2ItemStateChanged

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here
      searchingFilter();
      LoadDataForTable(Quary);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void f_timeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_f_timeItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_f_timeItemStateChanged

    private void p_timeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_p_timeItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_p_timeItemStateChanged

    private void p_timeStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_p_timeStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_p_timeStateChanged

    private void f_timeStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_f_timeStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_f_timeStateChanged

    public void f_timeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_f_timeActionPerformed
        // TODO add your handling code here:
        p_time.setSelected(false);
        type="F";
        System.out.println("full time");
        if(jTable1.getSelectedRow()==-1){
            generate_id();
        }
        
        
    }//GEN-LAST:event_f_timeActionPerformed

    public void p_timeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p_timeActionPerformed
        // TODO add your handling code here:
        f_time.setSelected(false);
        type="P";
        if(jTable1.getSelectedRow()==-1){
            generate_id();
        }
        
    }//GEN-LAST:event_p_timeActionPerformed

    public void maleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_maleActionPerformed
        // TODO add your handling code here:
        female.setSelected(false);
        gender="MALE";
    }//GEN-LAST:event_maleActionPerformed

    public void femaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_femaleActionPerformed
        // TODO add your handling code here:
        male.setSelected(false);
        gender="FEMALE";
    }//GEN-LAST:event_femaleActionPerformed
    
    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        
        int row=jTable1.getSelectedRow();
        tableselectid=jTable1.getValueAt(row,0).toString();
        
        try {
                
                ResultSet rs=con.s.executeQuery("select * from students where m_id='"+tableselectid+"';");
                while(rs.next()){

                m_id.setText(rs.getString("m_id"));
                add.setText(rs.getString("address"));
                pno.setText(rs.getString("contact_no"));
                nametxt.setText(rs.getString("full_name"));
                if(rs.getString("gender").equals("MALE")){
                    male.setSelected(true);
                    female.setSelected(false);
                }
                else{
                    male.setSelected(false);
                    female.setSelected(true);
                }
                regnoSplit =rs.getString("reg_no").split("/");
                if(regnoSplit[1].equals("IT")){
                    dept1.setSelectedItem("IT");
                }else if(regnoSplit[1].equals("AC")){
                    dept1.setSelectedItem("Acountancy");
                }else{
                    dept1.setSelectedItem("English");
                }
                batch1.setSelectedItem(regnoSplit[2]);
                if(regnoSplit[3].equals("F")){
                    p_time.setSelected(false);
                    f_time.setSelected(true);
                }
                else{
                    p_time.setSelected(true);
                    f_time.setSelected(false);
                }
                regnotxt.setText(regnoSplit[4]);
                }
                
                
            } catch (SQLException e) {
            e.printStackTrace();
            }
            ADD.setText("New");
    }//GEN-LAST:event_jTable1MouseClicked

    private void batch2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_batch2ItemStateChanged
        // TODO add your handling code here:
        
    }//GEN-LAST:event_batch2ItemStateChanged

    private void type2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_type2ItemStateChanged
        // TODO add your handling code here:
        
    }//GEN-LAST:event_type2ItemStateChanged

    private void dept2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dept2ActionPerformed
        // TODO add your handling code here:
        searchingFilter();
        LoadDataForTable(Quary);
    }//GEN-LAST:event_dept2ActionPerformed

    private void batch2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batch2ActionPerformed
        // TODO add your handling code here:
        searchingFilter();
        LoadDataForTable(Quary);
    }//GEN-LAST:event_batch2ActionPerformed

    private void type2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_type2ActionPerformed
        // TODO add your handling code here:
        searchingFilter();
        LoadDataForTable(Quary);
    }//GEN-LAST:event_type2ActionPerformed

    private void dept1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dept1ActionPerformed
        // TODO add your handling code here:
        if((jTable1.getSelectedRow()==-1)){
            generate_id();
        }
    }//GEN-LAST:event_dept1ActionPerformed

    private void batch1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batch1ActionPerformed
        // TODO add your handling code here:
        if((jTable1.getSelectedRow()==-1)){
            generate_id();
        }
        
    }//GEN-LAST:event_batch1ActionPerformed

    private void UPDATEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATEActionPerformed
        // TODO add your handling code here:
        
        if((jTable1.getSelectedRow()!=-1)&&(checkFieldsNotEmpty()&&checkFieldsDataTypes())){
            /*if(!(regnoSplit[1].equals(dept1.getSelectedItem().toString()))&&(regnoSplit[2].equals(batch1.getSelectedItem().toString()))&&(regnoSplit[3].equals(type))){
            generate_id();
            }
            member_id=m_id.getText();
            generate_RegNo();*/
            //int row=jTable1.getSelectedRow();
            //String delete_id=jTable1.getValueAt(row,0).toString();
            //String RegistationNumber="ANU"+"/"+dept_id+"/"+batch_id+"/"+type+"/"+regnotxt.getText(
            if(dept1.getSelectedItem().toString()=="IT"){
                dept_id ="IT";
            }else if(dept1.getSelectedItem().toString()=="English"){
                dept_id ="EN";
            }else if(dept1.getSelectedItem().toString()=="Acountancy"){
                dept_id ="AC";
            }
            if(p_time.isSelected()){
                type="P";
            }else if(f_time.isSelected()){
                type="F";
            }
            if(male.isSelected()){
                gender="MALE";
            }else if(female.isSelected()){
                gender="FEMALE";
            }
            member_id=m_id.getText();
            if((!regnoSplit[1].equals(dept_id))||(!regnoSplit[2].equals(batch1.getSelectedItem().toString()))||(!regnoSplit[3].equals(type))){
                
                generate_id();
            }//create table students(m_id varchar(20),reg_no varchar(20),full_name varchar(20),gender varchar(7),no_of_borrow int(2));
            generate_RegNo();//"update students set b_no='"+member_id+"',reg_no='"+RegistationNumber+"',full_name='"+nametxt.getText()+"',gender='"+gender+"' WHERE m_id='"+tableselectid+"';"
            try {
                con.s.executeUpdate("update students set m_id='"+member_id+"',reg_no='"+RegistationNumber+"',full_name='"+nametxt.getText()+"',gender='"+gender+"',address='"+add.getText()+"',contact_no='"+pno.getText()+"' WHERE m_id='"+tableselectid+"';");
            } catch (SQLException e) {
                e.printStackTrace();
            }
            emptyFields();
            LoadDataForTable(Quary);
            
        }else{
            JOptionPane.showMessageDialog(null, "Pleace Select Student !", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_UPDATEActionPerformed

    private void DELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEActionPerformed
        // TODO add your handling code here:
        if((jTable1.getSelectedRow()!=-1)){
            /*try {
                
                
                ResultSet rs=con.s.executeQuery("select * from issue_books where m_id='"+tableselectid+"';");
                    if(rs.next()){
                    //System.out.println(rs.getString("b_no"));
                    String massage="";
                        rs.beforeFirst();
                        while(rs.next()){
                            massage+=rs.getString("b_no")+"\n";
                        }
                    String mg="This Member borrowed this Books:\n"+massage+"After delete member, delete this Books in Database\n"+"Are you sure Delete this menmber?";
   
                    int res = JOptionPane.showConfirmDialog(null, mg, "Are you Delete this menmber",JOptionPane.YES_NO_OPTION);
                    if(res==0){
                        String bno1="";
                        String bno2="";
                        rs.beforeFirst();
                        if(rs.next()){bno1=rs.getString("b_no"); }
                        if(rs.next()){bno2=rs.getString("b_no"); }
                            try {
                                con.s.executeUpdate("delete from books WHERE b_no='"+bno1+"';");
                                con.s.executeUpdate("delete from issue_books WHERE b_no='"+bno1+"';");
                            } catch (SQLException e) {
                            e.printStackTrace();
                            }
                            try {
                                con.s.executeUpdate("delete from books WHERE b_no='"+bno1+"';");
                                con.s.executeUpdate("delete from issue_books WHERE b_no='"+bno1+"';");
                            } catch (SQLException e) {
                            e.printStackTrace();
                            }
                        try {
                            con.s.executeUpdate("delete from students WHERE m_id='"+tableselectid+"';");
                            }catch (SQLException e) {
                            e.printStackTrace();
                            }
                        emptyFields();
                        LoadDataForTable(Quary);
                    }
                    }else{
                    try {
                        con.s.executeUpdate("delete from students WHERE m_id='"+tableselectid+"';");
                        } catch (SQLException e) {
                        e.printStackTrace();
                        }
                        emptyFields();
                        LoadDataForTable(Quary);
                    }
                    
            
            } catch (SQLException e) {
            e.printStackTrace();
            }*/
            try {
                        con.s.executeUpdate("delete from students WHERE m_id='"+tableselectid+"';");
                        } catch (SQLException e) {
                        e.printStackTrace();
                        }
                        emptyFields();
                        LoadDataForTable(Quary);
                    
        }else{
            JOptionPane.showMessageDialog(null, "Pleace Select Student !", "Error", JOptionPane.WARNING_MESSAGE);
        }
        
    }//GEN-LAST:event_DELETEActionPerformed

    private void nametxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nametxtKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        male.requestFocus();
    }//GEN-LAST:event_nametxtKeyPressed

    private void maleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_maleKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        male.setSelected(true);
        female.setSelected(false);
        gender="MALE";
        dept1.requestFocus();
        if(evt.getKeyCode() ==KeyEvent.VK_RIGHT)
        female.requestFocus();
    }//GEN-LAST:event_maleKeyPressed

    private void femaleKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_femaleKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        female.setSelected(true);
        male.setSelected(false);
        gender="FEMALE";
        dept1.requestFocus();
        if(evt.getKeyCode() ==KeyEvent.VK_LEFT)
        male.requestFocus();
    }//GEN-LAST:event_femaleKeyPressed

    private void dept1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_dept1KeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        batch1.requestFocus();
    }//GEN-LAST:event_dept1KeyPressed

    private void batch1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_batch1KeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        f_time.requestFocus();
    }//GEN-LAST:event_batch1KeyPressed

    private void f_timeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_f_timeKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        f_time.setSelected(true);
        p_time.setSelected(false);
        type="F";
        regnotxt.requestFocus();
        if(evt.getKeyCode() ==KeyEvent.VK_RIGHT)
        p_time.requestFocus();
    }//GEN-LAST:event_f_timeKeyPressed

    private void p_timeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_p_timeKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode() ==KeyEvent.VK_ENTER)
        p_time.setSelected(true);
        f_time.setSelected(false);
        type="P";
        regnotxt.requestFocus();
        if(evt.getKeyCode() ==KeyEvent.VK_LEFT)
        f_time.requestFocus();
    }//GEN-LAST:event_p_timeKeyPressed

    private void pnoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pnoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_pnoKeyPressed

    private void pnoCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_pnoCaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_pnoCaretUpdate

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        Object[] options1 = { "ADD", "Cancel",};

        JPanel panel = new JPanel();
        
        JLabel Name=new JLabel("Batch");
        JTextField NameV = new JTextField(5);
        panel.setLayout(new GridLayout(2,1));
        panel.add(Name);
        panel.add(NameV);
        //panel.add(Id);
        //panel.add(IdV);
        int result = JOptionPane.showOptionDialog(null, panel, "Add New Batch",
            JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null,options1, null);
        if (result == JOptionPane.YES_OPTION && !NameV.getText().equals("")) {
            batch1.addItem(NameV.getText());
            batch2.addItem(NameV.getText());
        }else{
            JOptionPane.showMessageDialog(null, "Pleace Fill Batch!");
        }
        
    }//GEN-LAST:event_jButton6ActionPerformed
    public JPanel getjPanel1() {
        return jPanel1;
    }
    public void jtable(){
        DefaultTableModel tableModel = new DefaultTableModel();
        try {
            ResultSet rs=con.s.executeQuery("select nic,BookNo from test");
            while(rs.next()){
            String[] data = {rs.getString("N.I.C No"),rs.getString("No of Borrowed Books")} ;
            tableModel.addRow(data);
            }
            jTable1.setModel(tableModel);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ManageMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManageMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManageMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManageMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManageMembers().setVisible(true);
                
            }
            
        });
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD;
    private javax.swing.JLabel Batchtxt;
    private javax.swing.JButton DELETE;
    private javax.swing.JButton UPDATE;
    private javax.swing.JTextArea add;
    private javax.swing.JComboBox<String> batch1;
    private javax.swing.JComboBox<String> batch2;
    private javax.swing.JLabel coursetxt;
    private javax.swing.JComboBox<String> dept1;
    private javax.swing.JComboBox<String> dept2;
    private javax.swing.JCheckBox f_time;
    private javax.swing.JCheckBox female;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel m_id;
    private javax.swing.JCheckBox male;
    private javax.swing.JTextField nametxt;
    private javax.swing.JCheckBox p_time;
    private javax.swing.JTextField pno;
    private javax.swing.JTextField regnotxt;
    private javax.swing.JTextField searchtxt;
    private javax.swing.JComboBox<String> selecetcolumn;
    private javax.swing.JComboBox<String> type2;
    // End of variables declaration//GEN-END:variables
}
