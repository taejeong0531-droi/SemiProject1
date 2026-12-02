package managementProject;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import shopingMall.ShopingMallView;

import java.sql.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JScrollPane;
import java.awt.Color;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class QuestView extends JFrame implements ActionListener{

   private static final long serialVersionUID = 1L;
   private JPanel contentPane;
   
   /**전역 변수 선언*/
   private ShopingMallView parentMall;
   Connection conn;
   
   JLabel lblNewLabel_3; //문의번호1
   JLabel lblNewLabel_4; //상품명1
   JLabel lblNewLabel_5; //회원명1
   JLabel lblNewLabel_7; //질문1
   JLabel lblNewLabel_6; //카테고리1

   JLabel lblNewLabel_8; //문의번호2
   JLabel lblNewLabel_9; //상품명2
   JLabel lblNewLabel_10; //회원명2
   JLabel lblNewLabel_11;//질문2
   JLabel lblNewLabel_12; //카테고리2
   
   JCheckBox chckbxNewCheckBox; //주문/결제
   JCheckBox chckbxNewCheckBox_1; //배송
   JCheckBox chckbxNewCheckBox_2; //환불
   JCheckBox chckbxNewCheckBox_3; //계정

   Panel pList1[];
   JLabel lList1[];
   JLabel lList2[];
   JLabel lList3[];
   JLabel lList4[];
   JLabel lList5[];
   JLabel lList6[];

   JButton bList1[];
   
   Panel pList1_2[];
   JLabel lList1_2[];
   JLabel lList2_2[];
   JLabel lList3_2[];
   JLabel lList4_2[];
   JLabel lList5_2[];
   JLabel lList6_2[];
   
   JButton bList1_2[];
   
   Boolean qcate1,qcate2,qcate3,qcate4;
   String orderState1="qid",orderState2="qid";
   
   JPanel panel_7; //미처리 패널
   JPanel panel_9; //처리됨 패널
   


   /**
    * Create the frame.
    * @param parentMall 
    */
   public QuestView(ShopingMallView parentMall) {
       this.parentMall = parentMall;

       try {
           Class.forName("oracle.jdbc.driver.OracleDriver");
           String url = "jdbc:oracle:thin:@localhost:1521:xe";
           String user = "scott";
           String pwd = "1234";
           conn = DriverManager.getConnection(url, user, pwd);
       } catch (ClassNotFoundException e) {
           e.printStackTrace();
       } catch (SQLException e1) {
           e1.printStackTrace();
       }

       // 아래 기존 UI 생성 코드는 그대로 유지
      
      
      
      
      setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      setBounds(100, 100, 811, 482);
      contentPane = new JPanel();
      contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
      setContentPane(contentPane);
      contentPane.setLayout(new BorderLayout(0, 0));
      
      JPanel panel = new JPanel();
      contentPane.add(panel, BorderLayout.NORTH);
      panel.setLayout(new GridLayout(1, 3, 0, 0));
      
      JLabel lblNewLabel = new JLabel("[고객 목록]");
      lblNewLabel.addMouseListener(new MouseAdapter() {
          @Override
          public void mouseClicked(MouseEvent e) {
              try {
                  ListView lv = new ListView(parentMall);

                  if (parentMall != null) {
                      parentMall.showAdminCenterPanel(lv.p_main);
                  } else {
                      lv.setVisible(true);
                  }

              } catch (Exception ex) {
                  ex.printStackTrace();
              }
          }
      });
      
      lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
      lblNewLabel.setFont(new Font("굴림", Font.ITALIC, 16));
      panel.add(lblNewLabel);
      
      JLabel lblNewLabel_1 = new JLabel("문의");
      lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
      lblNewLabel_1.setFont(new Font("굴림", Font.PLAIN, 38));
      panel.add(lblNewLabel_1);
      
      JLabel lblNewLabel_2 = new JLabel("[상품, 주문, 리뷰]");
      lblNewLabel_2.addMouseListener(new MouseAdapter() {
          @Override
          public void mouseClicked(MouseEvent e) {
              try {
                  ProductView pv = new ProductView(parentMall);

                  if (parentMall != null) {
                      parentMall.showAdminCenterPanel(pv.getMainPanel());
                  } else {
                      pv.setVisible(true);
                  }

              } catch (Exception ex) {
                  ex.printStackTrace();
              }
          }
      });
      lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
      lblNewLabel_2.setFont(new Font("굴림", Font.ITALIC, 16));
      panel.add(lblNewLabel_2);
      
      JPanel panel_1 = new JPanel();
      contentPane.add(panel_1, BorderLayout.CENTER);
      panel_1.setLayout(new BorderLayout(0, 0));
      
      JPanel panel_3 = new JPanel();
      panel_1.add(panel_3, BorderLayout.NORTH);
      panel_3.setLayout(new BorderLayout(0, 0));
      
      JPanel panel_4 = new JPanel();
      panel_3.add(panel_4, BorderLayout.NORTH);
      panel_4.setLayout(new GridLayout(0, 4, 0, 0));
      
      chckbxNewCheckBox = new JCheckBox("주문/결제");
      chckbxNewCheckBox.setSelected(true);
      chckbxNewCheckBox.addItemListener(new ItemListener() {
         public void itemStateChanged(ItemEvent e) {
            getSelect1();
            getSelect2();
         }
      });
      panel_4.add(chckbxNewCheckBox);
      
      chckbxNewCheckBox_1 = new JCheckBox("배송");
      chckbxNewCheckBox_1.setSelected(true);
      chckbxNewCheckBox_1.addItemListener(new ItemListener() {
         public void itemStateChanged(ItemEvent e) {
            getSelect1();
            getSelect2();
         }
      });
      panel_4.add(chckbxNewCheckBox_1);
      
      chckbxNewCheckBox_2 = new JCheckBox("환불");
      chckbxNewCheckBox_2.setSelected(true);
      chckbxNewCheckBox_2.addItemListener(new ItemListener() {
         public void itemStateChanged(ItemEvent e) {
            getSelect1();
            getSelect2();
         }
      });
      panel_4.add(chckbxNewCheckBox_2);
      
      chckbxNewCheckBox_3 = new JCheckBox("계정");
      chckbxNewCheckBox_3.setSelected(true);
      chckbxNewCheckBox_3.addItemListener(new ItemListener() {
         public void itemStateChanged(ItemEvent e) {
            getSelect1();
            getSelect2();
         }
      });
      panel_4.add(chckbxNewCheckBox_3);
      
      JPanel panel_5 = new JPanel();
      panel_1.add(panel_5, BorderLayout.CENTER);
      panel_5.setLayout(new GridLayout(2, 1, 10, 10));
      
      JScrollPane scrollPane = new JScrollPane();
      panel_5.add(scrollPane);
      
      JPanel panel_6 = new JPanel();
      panel_6.setBackground(new Color(192, 192, 192));
      scrollPane.setColumnHeaderView(panel_6);
      panel_6.setLayout(new GridLayout(1, 6, 0, 0));
      
      JLabel lblNewLabel_13 = new JLabel("처리 상태");
      lblNewLabel_13.setFont(new Font("굴림", Font.BOLD, 14));
      panel_6.add(lblNewLabel_13);
      
      lblNewLabel_3 = new JLabel("문의 번호 ▼");
      lblNewLabel_3.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState1="qid";
            lblNewLabel_3.setText("문의 번호 ▼");
            lblNewLabel_4.setText("상품명");
            lblNewLabel_5.setText("회원 이름");
            lblNewLabel_7.setText("질문");
            lblNewLabel_6.setText("카테고리");
            getSelect1();
         }
      });
      panel_6.add(lblNewLabel_3);
      
      lblNewLabel_4 = new JLabel("상품명");
      lblNewLabel_4.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState1="pname";
            lblNewLabel_3.setText("문의 번호");
            lblNewLabel_4.setText("상품명 ▼");
            lblNewLabel_5.setText("회원 이름");
            lblNewLabel_7.setText("질문");
            lblNewLabel_6.setText("카테고리");
            getSelect1();
         }
      });
      panel_6.add(lblNewLabel_4);
      
      lblNewLabel_5 = new JLabel("회원 이름");
      lblNewLabel_5.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState1="names";
            lblNewLabel_3.setText("문의 번호");
            lblNewLabel_4.setText("상품명");
            lblNewLabel_5.setText("회원 이름 ▼");
            lblNewLabel_7.setText("질문");
            lblNewLabel_6.setText("카테고리");
            getSelect1();
         }
      });
      panel_6.add(lblNewLabel_5);
      
      lblNewLabel_7 = new JLabel("질문");
      lblNewLabel_7.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState1="quest";
            lblNewLabel_3.setText("문의 번호");
            lblNewLabel_4.setText("상품명");
            lblNewLabel_5.setText("회원 이름");
            lblNewLabel_7.setText("질문 ▼");
            lblNewLabel_6.setText("카테고리");
            getSelect1();
         }
      });
      panel_6.add(lblNewLabel_7);
      
      lblNewLabel_6 = new JLabel("카테고리");
      lblNewLabel_6.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState1="qcate";
            lblNewLabel_3.setText("문의 번호");
            lblNewLabel_4.setText("상품명");
            lblNewLabel_5.setText("회원 이름");
            lblNewLabel_7.setText("질문");
            lblNewLabel_6.setText("카테고리 ▼");
            getSelect1();
         }
      });
      panel_6.add(lblNewLabel_6);
      
      panel_7 = new JPanel();
      panel_7.setBackground(new Color(255, 255, 255));
      scrollPane.setViewportView(panel_7);
      panel_7.setLayout(new GridLayout(5, 1, 5, 10));
      
      JScrollPane scrollPane_1 = new JScrollPane();
      panel_5.add(scrollPane_1);
      
      JPanel panel_8 = new JPanel();
      panel_8.setBackground(new Color(192, 192, 192));
      scrollPane_1.setColumnHeaderView(panel_8);
      panel_8.setLayout(new GridLayout(0, 6, 0, 0));
      
      JLabel lblNewLabel_14 = new JLabel("처리 상태");
      lblNewLabel_14.setFont(new Font("굴림", Font.BOLD, 14));
      panel_8.add(lblNewLabel_14);
      
      lblNewLabel_8 = new JLabel("문의 번호 ▼");
      lblNewLabel_8.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState2="qid";
            lblNewLabel_8.setText("문의 번호 ▼");
            lblNewLabel_9.setText("상품명");
            lblNewLabel_10.setText("회원 이름");
            lblNewLabel_11.setText("질문");
            lblNewLabel_12.setText("카테고리");
            getSelect2();
         }
      });
      panel_8.add(lblNewLabel_8);
      
      lblNewLabel_9 = new JLabel("상품명");
      lblNewLabel_9.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState2="pname";
            lblNewLabel_8.setText("문의 번호");
            lblNewLabel_9.setText("상품명 ▼");
            lblNewLabel_10.setText("회원 이름");
            lblNewLabel_11.setText("질문");
            lblNewLabel_12.setText("카테고리");
            getSelect2();
         }
      });
      panel_8.add(lblNewLabel_9);
      
      lblNewLabel_10 = new JLabel("회원 이름");
      lblNewLabel_10.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState2="names";
            lblNewLabel_8.setText("문의 번호");
            lblNewLabel_9.setText("상품명");
            lblNewLabel_10.setText("회원 이름 ▼");
            lblNewLabel_11.setText("질문");
            lblNewLabel_12.setText("카테고리");
            getSelect2();
         }
      });
      panel_8.add(lblNewLabel_10);
      
      lblNewLabel_11 = new JLabel("질문");
      lblNewLabel_11.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState2="quest";
            lblNewLabel_8.setText("문의 번호");
            lblNewLabel_9.setText("상품명");
            lblNewLabel_10.setText("회원 이름");
            lblNewLabel_11.setText("질문 ▼");
            lblNewLabel_12.setText("카테고리");
            getSelect2();
         }
      });
      panel_8.add(lblNewLabel_11);
      
      lblNewLabel_12 = new JLabel("카테고리");
      lblNewLabel_12.addMouseListener(new MouseAdapter() {
         @Override
         public void mouseClicked(MouseEvent e) {
            orderState2="qcate";
            lblNewLabel_8.setText("문의 번호");
            lblNewLabel_9.setText("상품명");
            lblNewLabel_10.setText("회원 이름");
            lblNewLabel_11.setText("질문");
            lblNewLabel_12.setText("카테고리 ▼");
            getSelect2();
         }
      });
      panel_8.add(lblNewLabel_12);
      
      panel_9 = new JPanel();
      panel_9.setBackground(new Color(255, 255, 255));
      scrollPane_1.setViewportView(panel_9);
      panel_9.setLayout(new GridLayout(5, 1, 0, 10));
      
      JPanel panel_2 = new JPanel();
      contentPane.add(panel_2, BorderLayout.SOUTH);
      
      getSelect1();
      getSelect2();
   }

   public void getSelect1() {
      panel_7.removeAll();
      String cbsck=ckCbs();
      String sql="select qid, pname, names, quest ,qcate from quest q, product p, customers c where q.shopno=c.shopno and nvl(q.pid,0)=p.pid and answer is null and "+cbsck;
      sql+=" order by "+orderState1;
      
      try {
         Statement st=conn.createStatement();
         ResultSet rs=st.executeQuery(sql);
         
         ArrayList<String> alqid= new ArrayList<String>();
         ArrayList<String> alpname= new ArrayList<String>();
         ArrayList<String> alnames= new ArrayList<String>();
         ArrayList<String> alquest= new ArrayList<String>();
         ArrayList<String> alqcate= new ArrayList<String>();
         
         while(rs.next()) {
            String dbqid=rs.getInt("qid")+"";
            String dbpname=rs.getString("pname");
            String dbnames=rs.getString("names");
            //String tempquest=rs.getString("quest");
            String dbquest=rs.getString("quest");
            String dbqcate=rs.getString("qcate");
            
            alqid.add(dbqid);
            alpname.add(dbpname);
            alnames.add(dbnames);
            alquest.add(dbquest);
            alqcate.add(dbqcate);
         }
         
         int len=alqid.size();
         pList1=new Panel[len]; 
         lList1=new JLabel[len]; //상태
         lList2=new JLabel[len]; //pid
         lList3=new JLabel[len]; //pname
         lList4=new JLabel[len]; //names
         lList5=new JLabel[len]; //quest
         lList6=new JLabel[len]; //cate
         bList1=new JButton[len];
         
         if(len>5) {
            panel_7.setLayout(new GridLayout(len, 1, 0, 0));
         }
         
         for(int i=0;i<len;i++) {
            pList1[i]=new Panel(new GridLayout(1,6,10,10));
            panel_7.add(pList1[i]);
            
            //lList1[i]=new Label("대기중");
            //pList1[i].add(lList1[i]);
            bList1[i]=new JButton(alqid.get(i)+"번 대기중");
            bList1[i].addActionListener(this);
            pList1[i].add(bList1[i]);
            
            lList2[i]=new JLabel(alqid.get(i));
            pList1[i].add(lList2[i]);
            
            lList3[i]=new JLabel(alpname.get(i));
            pList1[i].add(lList3[i]);
            
            lList4[i]=new JLabel(alnames.get(i));
            pList1[i].add(lList4[i]);
            
            String temp_quest=alquest.get(i);
            if(temp_quest!=null) {
               if(temp_quest.length()>7) {
                  lList5[i]=new JLabel(temp_quest.substring(0, 7)+"...");
                  lList5[i].setToolTipText(temp_quest);
               }else {
                  lList5[i]=new JLabel(alquest.get(i));
               }
            }else {
               lList5[i]=new JLabel("");
            }
            pList1[i].add(lList5[i]);
            
            lList6[i]=new JLabel(alqcate.get(i));
            pList1[i].add(lList6[i]);
         }
         panel_7.setPreferredSize(
                new Dimension(700, len * 40)
            );

         panel_7.revalidate();
         panel_7.repaint();
         rs.close();
         st.close();
         
      } catch (SQLException e) {
         e.printStackTrace();
      }
      this.validate();
      
   }
   public void getSelect2() {
      panel_9.removeAll();
      String cbsck=ckCbs();
      String sql="select qid, pname, names, quest ,qcate from quest q, product p, customers c where q.shopno=c.shopno and nvl(q.pid,0)=p.pid and answer is not null and "+cbsck;
      sql+=" order by "+orderState2;
      
      try {
         Statement st=conn.createStatement();
         ResultSet rs=st.executeQuery(sql);
         
         ArrayList<String> alqid= new ArrayList<String>();
         ArrayList<String> alpname= new ArrayList<String>();
         ArrayList<String> alnames= new ArrayList<String>();
         ArrayList<String> alquest= new ArrayList<String>();
         ArrayList<String> alqcate= new ArrayList<String>();
         
         while(rs.next()) {
            String dbqid=rs.getInt("qid")+"";
            String dbpname=rs.getString("pname");
            String dbnames=rs.getString("names");
            
            String dbquest=rs.getString("quest");
            
            String dbqcate=rs.getString("qcate");
            
            alqid.add(dbqid);
            alpname.add(dbpname);
            alnames.add(dbnames);
            alquest.add(dbquest);
            alqcate.add(dbqcate);
         }
         
         int len=alqid.size();
         pList1_2=new Panel[len]; 
         lList1_2=new JLabel[len]; //상태
         lList2_2=new JLabel[len]; //pid
         lList3_2=new JLabel[len]; //pname
         lList4_2=new JLabel[len]; //names
         lList5_2=new JLabel[len]; //quest
         lList6_2=new JLabel[len]; //cate
         bList1_2=new JButton[len];
         
//         if(len>5) {
//            panel_9.setLayout(new GridLayout(len, 1, 0, 0));
//         }
         
         for(int i=0;i<len;i++) {
            pList1_2[i]=new Panel(new GridLayout(1,6,10,10));
            panel_9.add(pList1_2[i]);
            
            //lList1[i]=new Label("대기중");
            //pList1[i].add(lList1[i]);
            bList1_2[i]=new JButton(alqid.get(i)+"번 답변완료");
            bList1_2[i].addActionListener(this);
            pList1_2[i].add(bList1_2[i]);
            
            lList2_2[i]=new JLabel(alqid.get(i));
            pList1_2[i].add(lList2_2[i]);
            
            lList3_2[i]=new JLabel(alpname.get(i));
            pList1_2[i].add(lList3_2[i]);
            
            lList4_2[i]=new JLabel(alnames.get(i));
            pList1_2[i].add(lList4_2[i]);
            
            String temp_quest=alquest.get(i);
            if(temp_quest!=null) {
               if(temp_quest.length()>7) {
                  lList5_2[i]=new JLabel(temp_quest.substring(0, 7)+"...");
                  lList5_2[i].setToolTipText(temp_quest);
               }else {
                  lList5_2[i]=new JLabel(alquest.get(i));
               }
            }else {
               lList5_2[i]=new JLabel("");
            }
            pList1_2[i].add(lList5_2[i]);
            
            lList6_2[i]=new JLabel(alqcate.get(i));
            pList1_2[i].add(lList6_2[i]);
         }
         panel_9.setPreferredSize(
                new Dimension(700, len * 40)
            );

         panel_9.revalidate();
         panel_9.repaint();
         rs.close();
         st.close();
         
      } catch (SQLException e) {
         e.printStackTrace();
      }
      this.validate();
      
   }
   
   public String ckCbs() {
      qcate1=chckbxNewCheckBox.isSelected();
      qcate2=chckbxNewCheckBox_1.isSelected();
      qcate3=chckbxNewCheckBox_2.isSelected();
      qcate4=chckbxNewCheckBox_3.isSelected();
      String sql="(";
      int count=0;
      if(qcate1) {
         sql+="qcate= '주문/결제' or ";
         count++;
      }
      if(qcate2) {
         sql+="qcate= '배송' or ";
         count++;
      }
      if(qcate3) {
         sql+="qcate= '환불' or ";
         count++;
      }
      if(qcate4) {
         sql+="qcate= '계정' or ";
         count++;
      }
      if(count==0) {
         sql="1=0";
      }else {
         String tsql=sql.substring(0, sql.length()-3);
         sql=tsql+"and qcate is not null)";
      }
      return sql;
      
   }
   
   public JPanel getMainPanel() {
       return contentPane;
   }

   @Override
   public void actionPerformed(ActionEvent e) {
      Object obj=e.getSource();
      
      String temp=obj+"";
      String t= temp.substring(temp.indexOf("text=")+5, temp.indexOf("번"));
      int te=Integer.parseInt(t);
      QuestAnswerView qav=new QuestAnswerView(this,te);
      qav.setVisible(true);
      qav.setLocation(900, 100);
   }
   
}