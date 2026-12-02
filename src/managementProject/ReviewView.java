
package managementProject;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JScrollPane;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

import javax.swing.border.LineBorder;
import javax.swing.JToggleButton;

import shopingMall.ShopingMallView;

public class ReviewView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;

    // 메인 쇼핑몰 화면 연결
    private ShopingMallView parentMall;

    /** 전역 변수 선언 파트 */
    JPanel panel_11;
    Connection conn;
    JToggleButton tglbtnNewToggleButton;
    Checkbox cbs[];

    JLabel lblNewLabel_4;
    JLabel lblNewLabel_5;
    String orderState = "rid";
    JPanel panel_5;
    Choice choice;
    JPanel panel_9;
    private JTextField textField_3;
    JButton btnNewButton_2, btnNewButton_3;
    private int pidNum;

    /** 수정 */
    Panel pList[];
    JLabel lList1[];
    JLabel lList2[];
    JLabel lList3[];
    JLabel lList4[];
    Button bList[];

    JLabel lblNewLabel_12; // 상품명
    JLabel lblNewLabel_13; // 작성자
    JLabel lblNewLabel_14; // 리뷰

    /**
     * 기존 생성자
     */
    public ReviewView() {

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String user = "scott";
            String pwd = "1234";

            conn = DriverManager.getConnection(url, user, pwd);

        } catch (ClassNotFoundException e) {
            e.printStackTrace();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 811, 482);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        JPanel panel = new JPanel();
        contentPane.add(panel, BorderLayout.NORTH);
        panel.setLayout(new GridLayout(0, 3, 0, 0));

        // 문의
        JLabel lblNewLabel_1 = new JLabel("[문의]");

        lblNewLabel_1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                QuestView qv = new QuestView(parentMall);

                if (parentMall != null) {
                    parentMall.showAdminCenterPanel(qv.getMainPanel());
                } else {
                    qv.setVisible(true);
                }
            }
        });

        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_1.setFont(new Font("굴림", Font.ITALIC, 16));
        panel.add(lblNewLabel_1);

        JLabel lblNewLabel_7 = new JLabel("리뷰 목록");
        lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_7.setFont(new Font("굴림", Font.BOLD, 38));
        panel.add(lblNewLabel_7);

        // 고객 목록
        JLabel lblNewLabel_8 = new JLabel("[고객 목록]");

        lblNewLabel_8.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                try {
                    ListView lv = new ListView(parentMall);

                    if (parentMall != null) {
                        parentMall.showAdminCenterPanel(lv.p_main);
                    } else {
                        lv.setVisible(true);
                    }

                } catch (ClassNotFoundException e1) {
                    e1.printStackTrace();

                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        });

        lblNewLabel_8.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel_8.setFont(new Font("굴림", Font.ITALIC, 16));
        panel.add(lblNewLabel_8);

        JPanel panel_1 = new JPanel();
        contentPane.add(panel_1, BorderLayout.CENTER);
        panel_1.setLayout(new BorderLayout(0, 0));

        JPanel panel_2 = new JPanel();
        panel_2.setBackground(new Color(255, 255, 255));
        panel_1.add(panel_2, BorderLayout.NORTH);
        panel_2.setLayout(new BorderLayout(0, 0));

        JPanel panel_4 = new JPanel();
        panel_4.setBackground(new Color(255, 255, 255));
        panel_2.add(panel_4, BorderLayout.CENTER);
        panel_4.setLayout(new BorderLayout(0, 0));

        JPanel panel_3 = new JPanel();
        panel_4.add(panel_3, BorderLayout.NORTH);
        panel_3.setLayout(new BorderLayout(0, 0));

        JPanel panel_10 = new JPanel();
        panel_10.setBackground(new Color(255, 255, 255));

        FlowLayout flowLayout_1 = (FlowLayout) panel_10.getLayout();
        flowLayout_1.setAlignment(FlowLayout.LEFT);

        panel_3.add(panel_10, BorderLayout.WEST);

        // 상품 목록
        JLabel lblNewLabel_9 = new JLabel("[상품 목록]");

        lblNewLabel_9.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                ProductView pv = new ProductView(parentMall);

                if (parentMall != null) {
                    parentMall.showAdminCenterPanel(pv.getMainPanel());
                } else {
                    pv.setVisible(true);
                }
            }
        });

        lblNewLabel_9.setFont(new Font("굴림", Font.ITALIC, 12));
        panel_10.add(lblNewLabel_9);

        // 주문 목록
        JLabel lblNewLabel_10 = new JLabel("[주문 목록]");

        lblNewLabel_10.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                BuyView bv = new BuyView(parentMall);

                if (parentMall != null) {
                    parentMall.showAdminCenterPanel(bv.getMainPanel());
                    bv.dispose();
                }
            }
        });

        lblNewLabel_10.setFont(new Font("굴림", Font.ITALIC, 12));
        panel_10.add(lblNewLabel_10);

        JLabel lblNewLabel_11 = new JLabel("[리뷰 목록]");
        lblNewLabel_11.setFont(new Font("굴림", Font.BOLD, 14));
        panel_10.add(lblNewLabel_11);

        panel_11 = new JPanel();
        panel_11.setBackground(new Color(255, 255, 255));
        panel_3.add(panel_11, BorderLayout.CENTER);
        panel_11.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

        textField = new JTextField();
        panel_11.add(textField);
        textField.setColumns(20);

        JButton btnNewButton = new JButton("검색");

        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                getSelect();
            }
        });

        panel_11.add(btnNewButton);

        tglbtnNewToggleButton = new JToggleButton("상세");

        tglbtnNewToggleButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Object obj = e.getSource();

                if (obj == tglbtnNewToggleButton) {

                    if (tglbtnNewToggleButton.isSelected()) {

                        textField.setEditable(false);
                        textField.setBackground(Color.LIGHT_GRAY);
                        panel_5.setVisible(true);

                    } else if (tglbtnNewToggleButton.isSelected() == false) {

                        textField.setEditable(true);
                        textField.setBackground(Color.white);
                        panel_5.setVisible(false);
                    }

                    getSelect();
                }
            }
        });

        panel_11.add(tglbtnNewToggleButton);

        panel_5 = new JPanel();
        panel_5.setBackground(new Color(192, 192, 192));
        panel_5.setBorder(new LineBorder(new Color(0, 0, 0), 2));
        panel_4.add(panel_5, BorderLayout.CENTER);
        panel_5.setLayout(new GridLayout(2, 4, 20, 5));

        JLabel lblNewLabel = new JLabel("리뷰 번호");
        panel_5.add(lblNewLabel);

        JLabel lblNewLabel_6 = new JLabel("상품명");
        panel_5.add(lblNewLabel_6);

        JLabel lblNewLabel_2 = new JLabel("작성자");
        panel_5.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("별점");
        panel_5.add(lblNewLabel_3);

        textField_1 = new JTextField();
        panel_5.add(textField_1);
        textField_1.setColumns(10);

        textField_3 = new JTextField();
        panel_5.add(textField_3);
        textField_3.setColumns(10);

        textField_2 = new JTextField();
        panel_5.add(textField_2);
        textField_2.setColumns(10);

        panel_5.setVisible(false);

        choice = new Choice();
        panel_5.add(choice);

        choice.add("");
        choice.add("0");
        choice.add("0.5");
        choice.add("1");
        choice.add("1.5");
        choice.add("2");
        choice.add("2.5");
        choice.add("3");
        choice.add("3.5");
        choice.add("4");
        choice.add("4.5");
        choice.add("5");

        JPanel panel_6 = new JPanel();
        panel_1.add(panel_6, BorderLayout.CENTER);
        panel_6.setLayout(new BorderLayout(0, 0));

        JPanel panel_7 = new JPanel();
        panel_6.add(panel_7, BorderLayout.NORTH);
        panel_7.setLayout(new GridLayout(0, 5, 0, 0));

        lblNewLabel_4 = new JLabel("리뷰 번호 ▼");

        lblNewLabel_4.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "rid";

                lblNewLabel_4.setText("리뷰 번호 ▼");
                lblNewLabel_5.setText("별점");
                lblNewLabel_12.setText("상품명");
                lblNewLabel_13.setText("작성자");
                lblNewLabel_14.setText("리뷰");

                getSelect();
            }
        });

        panel_7.add(lblNewLabel_4);

        lblNewLabel_5 = new JLabel("별점");

        lblNewLabel_5.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "star";

                lblNewLabel_4.setText("리뷰 번호");
                lblNewLabel_5.setText("별점 ▼");
                lblNewLabel_12.setText("상품명");
                lblNewLabel_13.setText("작성자");
                lblNewLabel_14.setText("리뷰");

                getSelect();
            }
        });

        lblNewLabel_12 = new JLabel("상품명");

        lblNewLabel_12.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "pname";

                lblNewLabel_4.setText("리뷰 번호");
                lblNewLabel_5.setText("별점");
                lblNewLabel_12.setText("상품명 ▼");
                lblNewLabel_13.setText("작성자");
                lblNewLabel_14.setText("리뷰");

                getSelect();
            }
        });

        panel_7.add(lblNewLabel_12);

        lblNewLabel_13 = new JLabel("작성자");

        lblNewLabel_13.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "names";

                lblNewLabel_4.setText("리뷰 번호");
                lblNewLabel_5.setText("별점");
                lblNewLabel_12.setText("상품명");
                lblNewLabel_13.setText("작성자 ▼");
                lblNewLabel_14.setText("리뷰");

                getSelect();
            }
        });

        panel_7.add(lblNewLabel_13);

        lblNewLabel_14 = new JLabel("리뷰");

        lblNewLabel_14.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "review";

                lblNewLabel_4.setText("리뷰 번호");
                lblNewLabel_5.setText("별점");
                lblNewLabel_12.setText("상품명");
                lblNewLabel_13.setText("작성자");
                lblNewLabel_14.setText("리뷰 ▼");

                getSelect();
            }
        });

        panel_7.add(lblNewLabel_14);
        panel_7.add(lblNewLabel_5);

        JScrollPane scrollPane = new JScrollPane();
        panel_6.add(scrollPane, BorderLayout.CENTER);

        panel_9 = new JPanel();
        panel_9.setBackground(new Color(255, 255, 255));

        scrollPane.setViewportView(panel_9);
        panel_9.setLayout(new GridLayout(20, 1, 0, 0));

        JPanel panel_8 = new JPanel();

        FlowLayout flowLayout = (FlowLayout) panel_8.getLayout();
        flowLayout.setAlignment(FlowLayout.RIGHT);

        panel_6.add(panel_8, BorderLayout.SOUTH);

        btnNewButton_2 = new JButton("열람");
        btnNewButton_2.addActionListener(this);
        panel_8.add(btnNewButton_2);

        btnNewButton_3 = new JButton("삭제");
        panel_8.add(btnNewButton_3);
        btnNewButton_3.addActionListener(this);

        getSelect();
    }

    /**
     * 메인 쇼핑몰 화면에서 사용할 생성자
     */
    public ReviewView(ShopingMallView parentMall) {
        this();
        this.parentMall = parentMall;
    }

    public void getSelect() {

        if (tglbtnNewToggleButton.isSelected()) {

            panel_9.removeAll();

            String rid = textField_1.getText();
            String pname = textField_3.getText();
            String names = textField_2.getText();
            String star = choice.getSelectedItem();

            String sql = "select rid,pname,names, review,star "
                    + "from review r, product p, customers c "
                    + "where r.pid=p.pid and r.shopno=c.shopno and ";

            if (rid.isEmpty() == false) {
                sql += "rid= " + rid + " and ";
            }

            if (pname.isEmpty() == false) {
                sql += "pname like '%" + pname + "%' and ";
            }

            if (names.isEmpty() == false) {
                sql += "names like '%" + names + "%' and ";
            }

            if (star.isEmpty() == false) {
                sql += "star = " + star + " and ";
            }

            sql += "rid is not null order by " + orderState;

            try {

                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                ArrayList<String> arrlist = new ArrayList<String>();

                ArrayList<String> alRid = new ArrayList<String>();
                ArrayList<String> alPname = new ArrayList<String>();
                ArrayList<String> alNames = new ArrayList<String>();
                ArrayList<String> alReview = new ArrayList<String>();
                ArrayList<String> alStar = new ArrayList<String>();

                while (rs.next()) {

                    int dbrid = rs.getInt("rid");
                    String dbpname = rs.getString("pname");
                    String dbnames = rs.getString("names");
                    String dbreview = rs.getString("review");
                    double dbstar = rs.getDouble("star");

                    String dbretemp = "";

                    if (dbreview == null) {
                        dbretemp = "";
                    } else {

                        if (dbreview.length() > 10) {
                            dbretemp = dbreview.substring(0, 10) + "...";
                        } else {
                            dbretemp = dbreview;
                        }
                    }

                    alRid.add(dbrid + "");
                    alPname.add(dbpname);
                    alNames.add(dbnames);
                    alReview.add(dbretemp);
                    alStar.add(dbstar + "");
                }

                rs.close();
                st.close();

                int len = alRid.size();

                pList = new Panel[len];

                lList1 = new JLabel[len];
                lList2 = new JLabel[len];
                lList3 = new JLabel[len];
                lList4 = new JLabel[len];

                bList = new Button[len];
                cbs = new Checkbox[len];

                if (len > 20) {
                    panel_9.setLayout(new GridLayout(len, 1, 0, 0));
                }

                for (int i = 0; i < len; i++) {

                    pList[i] = new Panel(new GridLayout(1, 5, 5, 5));
                    panel_9.add(pList[i]);

                    cbs[i] = new Checkbox(alRid.get(i));
                    pList[i].add(cbs[i]);

                    lList1[i] = new JLabel(alPname.get(i));
                    pList[i].add(lList1[i]);

                    lList2[i] = new JLabel(alNames.get(i));
                    pList[i].add(lList2[i]);

                    lList3[i] = new JLabel(alReview.get(i));
                    pList[i].add(lList3[i]);

                    lList4[i] = new JLabel(alStar.get(i));
                    pList[i].add(lList4[i]);
                }

                panel_9.setPreferredSize(
                        new Dimension(700, len * 40)
                );

                panel_9.revalidate();
                panel_9.repaint();

                arrlist.clear();
                this.validate();

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else if (tglbtnNewToggleButton.isSelected() == false) {

            String rid = textField.getText();

            panel_9.removeAll();

            String sql = "select rid,pname,names,review,star "
                    + "from review,product,customers "
                    + "where review.pid=product.pid and review.shopno=customers.shopno ";

            if (rid.isEmpty() == false) {
                sql += "and rid= " + rid;
            }

            sql += " order by " + orderState;

            try {

                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql);

                ArrayList<String> arrlist = new ArrayList<String>();

                ArrayList<String> alRid = new ArrayList<String>();
                ArrayList<String> alPname = new ArrayList<String>();
                ArrayList<String> alNames = new ArrayList<String>();
                ArrayList<String> alReview = new ArrayList<String>();
                ArrayList<String> alStar = new ArrayList<String>();

                while (rs.next()) {

                    int dbrid = rs.getInt("rid");
                    String dbpname = rs.getString("pname");
                    String dbnames = rs.getString("names");
                    String dbreview = rs.getString("review");
                    double dbstar = rs.getDouble("star");

                    String dbretemp = "";

                    if (dbreview == null) {
                        dbretemp = "";
                    } else {

                        if (dbreview.length() > 10) {
                            dbretemp = dbreview.substring(0, 10) + "...";
                        } else {
                            dbretemp = dbreview;
                        }
                    }

                    alRid.add(dbrid + "");
                    alPname.add(dbpname);
                    alNames.add(dbnames);
                    alReview.add(dbretemp);
                    alStar.add(dbstar + "");
                }

                rs.close();
                st.close();

                int len = alRid.size();

                pList = new Panel[len];

                lList1 = new JLabel[len];
                lList2 = new JLabel[len];
                lList3 = new JLabel[len];
                lList4 = new JLabel[len];

                bList = new Button[len];
                cbs = new Checkbox[len];

                if (len > 10) {
                    panel_9.setLayout(new GridLayout(len + 10, 1, 10, 10));
                }

                for (int i = 0; i < len; i++) {

                    pList[i] = new Panel(new GridLayout(1, 5, 5, 5));
                    panel_9.add(pList[i]);

                    cbs[i] = new Checkbox(alRid.get(i));
                    pList[i].add(cbs[i]);

                    lList1[i] = new JLabel(alPname.get(i));
                    pList[i].add(lList1[i]);

                    lList2[i] = new JLabel(alNames.get(i));
                    pList[i].add(lList2[i]);

                    lList3[i] = new JLabel(alReview.get(i));
                    pList[i].add(lList3[i]);

                    lList4[i] = new JLabel(alStar.get(i));
                    pList[i].add(lList4[i]);
                }

                panel_9.setPreferredSize(
                        new Dimension(700, len * 40)
                );

                panel_9.revalidate();
                panel_9.repaint();

                arrlist.clear();
                this.validate();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public int getIdNum() {

        int temp = 0;
        int countcbs = 0;

        for (int i = 0; i < cbs.length; i++) {
            if (cbs[i].getState()) {
                countcbs++;
            }
        }

        if (countcbs > 1) {

            JOptionPane.showMessageDialog(this, "1개만 선택가능합니다");

        } else if (countcbs == 0) {

            JOptionPane.showMessageDialog(this, "1개를 선택해야합니다");

        } else if (countcbs == 1) {

            for (int i = 0; i < cbs.length; i++) {

                if (cbs[i].getState()) {

                    String t = cbs[i].getLabel();
                    temp = Integer.parseInt(t);
                }
            }
        }

        return temp;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == btnNewButton_2) {

            int temp = getIdNum();

            if (temp > 0) {

                ReviewDetailView rdv = new ReviewDetailView(this, temp);
                rdv.setVisible(true);
                rdv.setLocation(850, 100);
            }
        }

        if (obj == btnNewButton_3) {

            if (cbs == null || cbs.length == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "삭제할 항목이 없습니다.",
                        "경고",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int count = 0;

            for (int i = 0; i < cbs.length; i++) {

                if (cbs[i].getState()) {
                    count++;
                }
            }

            if (count == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "삭제할 고객을 선택해주세요.",
                        "선택 오류",
                        JOptionPane.WARNING_MESSAGE
                );

                return;

            } else if (count > 1) {

                JOptionPane.showMessageDialog(
                        this,
                        "삭제는 1명씩만 가능합니다. 두 개 이상 선택할 수 없습니다.",
                        "입력 오류",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "정말 삭제하시겠습니까?",
                    "삭제 확인",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                int temp = getIdNum();

                if (temp <= 0) {
                    return;
                }

                String sql = "delete from review where rid=" + temp;

                try {

                    Statement st = conn.createStatement();
                    st.executeUpdate(sql);

                    JOptionPane.showMessageDialog(
                            this,
                            "삭제되었습니다.",
                            "성공",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    st.close();

                } catch (SQLException e1) {
                    e1.printStackTrace();
                }

                getSelect();
            }
        }
    }

    /**
     * ShopingMallView에 삽입할 화면 반환
     */
    public JPanel getMainPanel() {
        return contentPane;
    }
}
