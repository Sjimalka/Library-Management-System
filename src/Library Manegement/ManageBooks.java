/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lms1;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.*;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author Deshan
 */
public class ManageBooks extends javax.swing.JFrame {
    connection con =new connection();
    String Quary="select * from books order by b_no asc;";
    int b_no;
    String fb_no;
    String NewCatogoryName;
    String tableselectNo;
    boolean updatingCategoryList=true;
    String isbmno="";
    
    
    /**
     * Creates new form ManageBooks
     */
    public ManageBooks() {
        initComponents();
        LoadDataForTable(Quary);
        LoadCatogoryNames();
        GenerateBookNo();
        qty.setValue(1);
        bno1.setFocusable(false);
        rbooks.setVisible(false);
        rbooks1.setVisible(false);
        rbooks2.setVisible(false);
    }
    
    void LoadDataForTable(String Query){
            String[] columnNames = {"Book No", "ISBM No","Book Name","Author","Category","Status"};
            DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
            try {
                
                ResultSet rs=con.s.executeQuery(Query);
                while(rs.next()){

                String[] data = {rs.getString("b_no"),rs.getString("isbm_no"),rs.getString("book_name"),rs.getString("auther"),rs.getString("category"),rs.getString("status")} ;
                tableModel.addRow(data);
            }
            jTable1.setModel(tableModel);
            jTable1.setAutoResizeMode(jTable1.AUTO_RESIZE_NEXT_COLUMN);
            TableColumnModel colModel=jTable1.getColumnModel();
            colModel.getColumn(0).setPreferredWidth(50);    
            colModel.getColumn(1).setPreferredWidth(90);
            colModel.getColumn(2).setPreferredWidth(130);
            colModel.getColumn(3).setPreferredWidth(130);
            //colModel.getColumn(5).setPreferredWidth(20);
            } catch (SQLException e) {
            e.printStackTrace();
            }
    }
    void LoadCatogoryNames(){
        updatingCategoryList=true;
        category1.removeAllItems();
        category2.removeAllItems();
        try {
                ResultSet rs=con.s.executeQuery("select distinct category from books;");
                category2.addItem("All");
                while(rs.next()){
                category1.addItem(rs.getString("category"));
                category2.addItem(rs.getString("category"));
            }
            } catch (SQLException e) {
            e.printStackTrace();
            }
        updatingCategoryList=false;
    }
    /*void LoadCatogoryCodes(){
        String CatogoryId="";
        try {
                ResultSet rs=con.s.executeQuery("select b_no from books where category='"+category1.getSelectedItem().toString()+"' limit 1;");

                if(!rs.next()){
                    CatogoryId=NewCatogoryId+"-";
                }else{
                    String[] bnoSplit =rs.getString("b_no").split("-");
                    CatogoryId=bnoSplit[0]+"-";
                }
            } catch (SQLException e){
            e.printStackTrace();
            }
    }*/
    void GenerateBookNo(){
        
        try {
                ResultSet rs=con.s.executeQuery("select b_no as max_num from books order by length(max_num) desc,max_num desc limit 1;");

                if(!rs.next()){
                        b_no=1000;
                }else{
                        b_no=Integer.parseInt(rs.getString("max_num"));
                        b_no++;
                        
                        //bno.add(bno);
                        //System.out.println(b_no);
                        //bno1.setText("a\nb\nc");
                }
                fb_no=Integer.toString(b_no);
                bno1.setText(fb_no);
            } catch (SQLException e){
            e.printStackTrace();
            }
    }
    void emptyFields(){
        //isbm.getText()name.getText()author.getText()category1.getSelectedItem().toString()
            jTable1.clearSelection();
            isbm.setText("");
            name.setText("");
            author.setText("");
            qty.setValue(1);
            LoadDataForTable(Quary);
            LoadCatogoryNames();
            GenerateBookNo();
    }
    boolean checkFieldsNotEmpty(){
        boolean NotEmpty=true;
        String a="",b="",c="",d="";
        if(isbm.getText().equals("")){NotEmpty=false;a="Pleace Fill Book isbm Number !\n";}
        if(author.getText().equals("")){NotEmpty=false;b="Pleace Fill Book Author !\n";}
        if(qty.getValue().equals(0)){NotEmpty=false;c="Pleace select qty grater than '0' !\n";}
        if(name.getText().equals("")){NotEmpty=false;d="Pleace Fill Book Name !\n";}
        if(NotEmpty==false){
            String errorM=a+b+c+d;
            JOptionPane.showMessageDialog(null, errorM, "Error", JOptionPane.WARNING_MESSAGE);
        }
        return NotEmpty;
    }
    public void generate_bno(){
        
        
        /*String[] categoriesANDcode={"nawel","nw"};
        int categoryName=0;
        while(!category1.getSelectedItem().toString().equals(categoriesANDcode[categoryName])){
            categoryName=+2;
        }
        categoryName++;
        String categoryCode=categoriesANDcode[categoryName];
        
        
        try {
                
                
                ResultSet rs=con.s.executeQuery("select trim('"+categoryCode+"-' from m_id) as max_num from books where category like '"+category1.getSelectedItem().toString()+"' order by length(max_num) desc,max_num desc limit 1;");
                    String book_no="";
                    if(!rs.next()){
                        book_no=categoryCode+"-1";
                        
                    }else{
                        int book_no_no=Integer.parseInt(rs.getString("max_num"));
                        book_no_no++;
                        
                        book_no=categoryCode+"-"+Integer.toString(book_no_no);
                    }
                    bno.setText(book_no);
            
            } catch (SQLException e) {
            e.printStackTrace();
            }*/
        
    }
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
        jLabel3 = new javax.swing.JLabel();
        category1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        name = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        isbm = new javax.swing.JTextField();
        add = new javax.swing.JButton();
        Update = new javax.swing.JButton();
        Delete = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        search = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        searchCombo = new javax.swing.JComboBox<>();
        author = new javax.swing.JTextField();
        status = new javax.swing.JComboBox<>();
        jButton3 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        qty = new javax.swing.JSpinner();
        jScrollPane3 = new javax.swing.JScrollPane();
        bno1 = new javax.swing.JTextArea();
        category2 = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        rbooks1 = new javax.swing.JLabel();
        rbooks2 = new javax.swing.JLabel();
        rbooks = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("Book NO");

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel2.setText("ISBM No");

        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel3.setText("Book Name");

        category1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                category1ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel4.setText("author");

        name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel6.setText("category");

        add.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        add.setText("Add");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });

        Update.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Update.setText("Update");
        Update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateActionPerformed(evt);
            }
        });

        Delete.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        Delete.setText("Delete");
        Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Book No", "ISBM NO", "Book Name", "Available"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jTable1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        search.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                searchCaretUpdate(evt);
            }
        });
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton2.setText("Search");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel9.setText("Status");

        searchCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Book No", "ISBM NO", "Book Name", "Author" }));
        searchCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchComboActionPerformed(evt);
            }
        });

        status.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Available", "Unavailable" }));
        status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statusActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        jButton3.setText("+");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel5.setText("Qty");

        qty.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                qtyStateChanged(evt);
            }
        });

        bno1.setColumns(20);
        bno1.setRows(5);
        bno1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        bno1.setMinimumSize(new java.awt.Dimension(4, 20));
        jScrollPane3.setViewportView(bno1);

        category2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Available", "Unavailable" }));
        category2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                category2ActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel10.setText("Catogory");

        rbooks1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        rbooks1.setText("Related No ");

        rbooks2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        rbooks2.setText("of Books - ");

        rbooks.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        rbooks.setText("1");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(1, 1, 1)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel6)
                                        .addComponent(jLabel5))
                                    .addGap(29, 29, 29)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(category1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(author, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                                                .addComponent(name, javax.swing.GroupLayout.Alignment.LEADING))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addComponent(qty, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(rbooks1)
                                        .addComponent(rbooks2))
                                    .addGap(28, 28, 28)
                                    .addComponent(rbooks))))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(1, 1, 1)
                                    .addComponent(jLabel2)))
                            .addGap(50, 50, 50)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(isbm, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(add, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Update, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(14, 14, 14)
                            .addComponent(jLabel9)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(30, 30, 30)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(category2, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(searchCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 609, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(searchCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(category2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(status, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(isbm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(qty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(author, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel6)
                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(category1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(rbooks1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rbooks2)
                            .addComponent(rbooks))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(add, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Delete, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Update, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 399, Short.MAX_VALUE))
                .addGap(83, 83, 83))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        Object[] options1 = { "ADD", "Cancel",};

        JPanel panel = new JPanel();
        
        JLabel Name=new JLabel("Category Name");
        JTextField NameV = new JTextField(5);
        panel.setLayout(new GridLayout(2,1));
        panel.add(Name);
        panel.add(NameV);
        //panel.add(Id);
        //panel.add(IdV);
        int result = JOptionPane.showOptionDialog(null, panel, "Add New Category",
            JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null,options1, null);
        if (result == JOptionPane.YES_OPTION && !NameV.getText().equals("")) {
            NewCatogoryName=NameV.getText();
            category1.addItem(NewCatogoryName);
        }else{
            JOptionPane.showMessageDialog(null, "Pleace Fill Category Name !");
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        // TODO add your handling code here:
        if(add.getText().equals("Add")){
        if(checkFieldsNotEmpty()){
        try {
            for(int i=0;i<(Integer)qty.getValue();i++){
            con.s.executeUpdate("INSERT INTO books VALUES("+b_no+",'"+isbm.getText()+"','"+name.getText()+"','"+author.getText()+"','"+category1.getSelectedItem().toString()+"','Available');");
            System.out.println(Integer.toString(b_no));
            b_no++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        emptyFields();
        }
        }else if(add.getText().equals("New")){
            emptyFields();
            qty.setEnabled(true);
            add.setText("Add");
            rbooks.setVisible(false);
            rbooks1.setVisible(false);
            rbooks2.setVisible(false);
        }
        /*try {
            con.s.executeUpdate("INSERT INTO books VALUES('"bno.getText()"','"+isbm.getText()+"','"+name.getText()+"','"+author.getText()+"','"+category1.getSelectedItem().toString()+"','Available');");
            System.out.println("ela");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        LoadDataForTable(Quary);*/
    }//GEN-LAST:event_addActionPerformed

    private void category1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_category1ActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_category1ActionPerformed

    private void qtyStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_qtyStateChanged
        // TODO add your handling code here:
        if((Integer)qty.getValue()<1||(Integer)qty.getValue()==1){
            qty.setValue(1);
            bno1.setText(fb_no);
        }
        if((Integer)qty.getValue()>1){
            String ab_no="";
            for(int i=1;i<(Integer)qty.getValue();i++){
                b_no++;
                ab_no+="\n"+Integer.toString(b_no);
            }
            bno1.setText(fb_no+ab_no);
            b_no=Integer.parseInt(fb_no);
        }
        /*DefaultListModel model = new DefaultListModel();
        String[] bnoArray=new String[50];
        for(int i=0;i<(Integer)qty.getValue();i++){
            bnoArray[i]=Integer.toString(b_no);
            model.add(i, bnoArray[i]);
            b_no++;
        }
        bno.setListData(bnoArray);)*/
    }//GEN-LAST:event_qtyStateChanged

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int row=jTable1.getSelectedRow();
        tableselectNo=jTable1.getValueAt(row,0).toString();
        isbmno=jTable1.getValueAt(row,1).toString();
        try {
                
                ResultSet rs=con.s.executeQuery("select * from books where b_no='"+tableselectNo+"';");
                while(rs.next()){
                    bno1.setText(rs.getString("b_no"));
                    isbm.setText(rs.getString("isbm_no"));
                    name.setText(rs.getString("book_name"));
                    author.setText(rs.getString("auther"));
                    category1.setSelectedItem(rs.getString("category"));
                    qty.setEnabled(false);
                }
            } catch (SQLException e) {
            e.printStackTrace();
            }
        try {
                
                ResultSet rs=con.s.executeQuery("select count(*)as count from books where isbm_no='"+isbmno+"';");
                while(rs.next()){
                    rbooks.setText(rs.getString("count"));
                }
                rbooks.setVisible(true);
                rbooks1.setVisible(true);
                rbooks2.setVisible(true);
            } catch (SQLException e) {
            e.printStackTrace();
            }
            
            add.setText("New");
    }//GEN-LAST:event_jTable1MouseClicked

    private void UpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateActionPerformed
        // TODO add your handling code here:
        if((jTable1.getSelectedRow()!=-1)&&(checkFieldsNotEmpty())){
            try {
                con.s.executeUpdate("update books set isbm_no='"+isbm.getText()+"',book_name='"+name.getText()+"',auther='"+author.getText()+"',category='"+category1.getSelectedItem().toString()+"' WHERE b_no="+bno1.getText()+";");
            } catch (SQLException e) {
                e.printStackTrace();
            }
            emptyFields();
            qty.setEnabled(true);
            add.setText("Add");
        }else{
            JOptionPane.showMessageDialog(null, "Pleace Select Book !", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_UpdateActionPerformed

    private void DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteActionPerformed
        // TODO add your handling code here:
        if((jTable1.getSelectedRow()!=-1)){
            int no_of_borrow=0;
            String updatemember="";
            String deleteisuuebook="";
             /*try {
                
                
                ResultSet rs=con.s.executeQuery("select * from issue_books where b_no='"+tableselectNo+"';");
                    if(rs.next()){
                    
                    rs.beforeFirst();
                    System.out.println("erro");
                    while(rs.next()){
                    updatemember=rs.getString("m_id");}
                    
                    String mg="This Book borrowed By "+updatemember+"\nAre you sure Delete this Book?";
                    int res = JOptionPane.showConfirmDialog(null, mg, "Are you Delete this Book- "+bno1.getText(),JOptionPane.YES_NO_OPTION);
                    
                    if(res==0){
                        rs.beforeFirst();
                        if(rs.next()){
                        deleteisuuebook=bno1.getText();
                        }
                        try {
                                con.s.executeUpdate("delete from issue_books WHERE b_no='"+deleteisuuebook+"';");
                            } catch (SQLException e) {
                            e.printStackTrace();
                            }
                    }
                    }
                    
                   
                    try {
                        con.s.executeUpdate("delete from books WHERE b_no='"+bno1.getText()+"';");
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    
            } catch (SQLException e) {
            e.printStackTrace();
            }
            try {
                
                                ResultSet rs3=con.s.executeQuery("select no_of_borrow from students where m_id='"+updatemember+"';");
                
                                while(rs3.next()){
                                no_of_borrow=Integer.parseInt(rs3.getString("no_of_borrow"));
                                no_of_borrow-=1;
                
                
                            }
                            } catch (SQLException e) {
                            e.printStackTrace();
                            }
                    
                        try {
                                con.s.executeUpdate("update students set no_of_borrow='"+no_of_borrow+"' WHERE m_id='"+updatemember+"';");
                            } catch (SQLException e) {
                            e.printStackTrace();
                            }
            emptyFields();
            qty.setEnabled(true);
            add.setText("Add");*/
            try {
                        con.s.executeUpdate("delete from books WHERE b_no='"+bno1.getText()+"';");
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
            emptyFields();
            qty.setEnabled(true);
            add.setText("Add");
        }else{
            JOptionPane.showMessageDialog(null, "Pleace Select Book !", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_DeleteActionPerformed
    public String searchingFilter(){
        String searchColumn1="b_no";
        String Quary2="";
        String Quary3="";
        if(!search.getText().equals("")){
            //if(!status.getSelectedItem().equals("All")){
                Quary2+=" and ";
                if(searchCombo.getSelectedItem().equals("Book No")){//Book NoISBM NOBook NameAuthorCategory
                    searchColumn1="b_no";
                }else if(searchCombo.getSelectedItem().equals("ISBM NO")){//Book NoISBM NOBook NameAuthorCategory
                    searchColumn1="isbm_no";
                }else if(searchCombo.getSelectedItem().equals("Book Name")){//Book NoISBM NOBook NameAuthorCategory
                    searchColumn1="book_name";
                }else if(searchCombo.getSelectedItem().equals("Author")){//Book NoISBM NOBook NameAuthorCategory
                    searchColumn1="auther";
                }
                Quary="select * from books where "+searchColumn1+" like '%"+search.getText()+"%'";    
        }else{
            Quary2+=" where ";
            Quary="select * from books";
        }
        
        if(!status.getSelectedItem().equals("All")){
                    if(status.getSelectedItem().equals("Available")){
                        Quary2+="status='Available'";
                    }else if(status.getSelectedItem().equals("Unavailable")){
                        Quary2+="status='Unavailable'";
                    }
        }else{Quary2="";}
                
        if(!category2.getSelectedItem().equals("All")){
                    if((Quary2.equals(""))&&(Quary.equals("select * from books"))){
                        
                        Quary3=" where category='"+category2.getSelectedItem()+"'"; 
                    }else{
                       Quary3=" and category='"+category2.getSelectedItem()+"'";
                    }
        }else{Quary3="";}
        
        Quary+=Quary2+Quary3+" order by b_no asc;";
        System.out.println(Quary);
        return Quary;
    }
    private void nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameActionPerformed

    private void searchCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_searchCaretUpdate
        // TODO add your handling code here:
        LoadDataForTable(searchingFilter());
    }//GEN-LAST:event_searchCaretUpdate

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchActionPerformed

    private void searchComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchComboActionPerformed
        // TODO add your handling code here:
        LoadDataForTable(searchingFilter());
    }//GEN-LAST:event_searchComboActionPerformed

    private void statusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusActionPerformed
        // TODO add your handling code here:
        LoadDataForTable(searchingFilter());
    }//GEN-LAST:event_statusActionPerformed

    private void category2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_category2ActionPerformed
        // TODO add your handling code here:
        if(updatingCategoryList==false){
            LoadDataForTable(searchingFilter());
        }
    }//GEN-LAST:event_category2ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        LoadDataForTable(searchingFilter());
    }//GEN-LAST:event_jButton2ActionPerformed
    
    public JPanel getjPanel1() {
        return jPanel1;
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
            java.util.logging.Logger.getLogger(ManageBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManageBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManageBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManageBooks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManageBooks().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Delete;
    private javax.swing.JButton Update;
    private javax.swing.JButton add;
    private javax.swing.JTextField author;
    private javax.swing.JTextArea bno1;
    private javax.swing.JComboBox<String> category1;
    private javax.swing.JComboBox<String> category2;
    private javax.swing.JTextField isbm;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField name;
    private javax.swing.JSpinner qty;
    private javax.swing.JLabel rbooks;
    private javax.swing.JLabel rbooks1;
    private javax.swing.JLabel rbooks2;
    private javax.swing.JTextField search;
    private javax.swing.JComboBox<String> searchCombo;
    private javax.swing.JComboBox<String> status;
    // End of variables declaration//GEN-END:variables
}
