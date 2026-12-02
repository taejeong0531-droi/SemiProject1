package managementProject;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.*;

import shopingMall.*;

public class ListView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private ShopingMallView parentMall;

    public JPanel p_main;
    private JTextField textField;
    private JTextField textField_2;
    private JTextField textField_3;
    private JTextField textField_4;
    private JTextField textField_7;
    private JTextField textField_8;
    private JTextField textField_23;
    private JTextField textField_25;

    public JPanel temp_detail;
    private JToggleButton tglbtnNewToggleButton;

    JButton btnNewButton;
    Connection conn;
    JPanel panel_3;

    Checkbox cbs[];
    JButton btnNewButton_1_2;

    // Choice 대신 JComboBox 사용
    JComboBox<String> cho_gender;
    JComboBox<String> cho_grede;
    JComboBox<String> cho_email;

    JComboBox<String> cho_yyyy;
    JComboBox<String> cho_mm;
    JComboBox<String> cho_dd;

    JComboBox<String> cho_yyyy2;
    JComboBox<String> cho_mm2;
    JComboBox<String> cho_dd2;

    JComboBox<String> cho_yyyy_2;
    JComboBox<String> cho_mm_2;
    JComboBox<String> cho_dd_2;

    JComboBox<String> cho_yyyy2_2;
    JComboBox<String> cho_mm2_2;
    JComboBox<String> cho_dd2_2;

    JButton btn_add;
    JButton btnNewButton_1_1;

    private JPanel panel_7;

    private JLabel lblNewLabel_1;
    private JLabel lblNewLabel_2;
    private JLabel lblNewLabel_3;
    private JLabel lblNewLabel_4;
    private JLabel lblNewLabel_7;
    private JLabel lblNewLabel_8;
    private JLabel lblNewLabel_9;
    private JLabel lblNewLabel_10;
    private JLabel lblNewLabel_11;
    private JLabel lblNewLabel_12;
    private JLabel lblNewLabel_13;
    private JLabel lblNewLabel_14;

    String orderState = "shopno";

    Panel pList[];

    JLabel lList1[];
    JLabel lList2[];
    JLabel lList3[];
    JLabel lList4[];
    JLabel lList5[];
    JLabel lList6[];
    JLabel lList7[];
    JLabel lList8[];
    JLabel lList9[];
    JLabel lList10[];
    JLabel lList11[];

    public ListView() throws ClassNotFoundException, SQLException {

        // 콤보박스 기본 글꼴 설정
        UIManager.put(
            "ComboBox.font",
            new Font("맑은 고딕", Font.PLAIN, 14)
        );

        Class.forName("oracle.jdbc.driver.OracleDriver");

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "scott";
        String pwd = "1234";

        conn = DriverManager.getConnection(url, user, pwd);

        setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 962, 700);

        p_main = new JPanel();
        p_main.setBackground(Color.WHITE);
        p_main.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(p_main);
        p_main.setLayout(new BorderLayout(0, 0));

        JPanel p_panel = new JPanel();
        p_main.add(p_panel, BorderLayout.CENTER);
        p_panel.setLayout(new BorderLayout(0, 0));

        // 상단 검색 영역
        JPanel temp_1 = new JPanel();
        temp_1.setBackground(Color.LIGHT_GRAY);

        p_panel.add(temp_1, BorderLayout.NORTH);
        temp_1.setLayout(new BorderLayout(0, 0));

        JPanel temp_1_1 = new JPanel();
        temp_1_1.setBackground(Color.WHITE);

        temp_1.add(temp_1_1, BorderLayout.CENTER);

        textField = new JTextField();
        textField.setBackground(Color.WHITE);
        textField.setColumns(30);

        temp_1_1.add(textField);

        btnNewButton = new JButton("검색");
        temp_1_1.add(btnNewButton);
        btnNewButton.addActionListener(this);

        tglbtnNewToggleButton = new JToggleButton("상세");
        temp_1_1.add(tglbtnNewToggleButton);
        tglbtnNewToggleButton.addActionListener(this);

        // 상세 검색 영역
        temp_detail = new JPanel();
        temp_detail.setBackground(SystemColor.controlHighlight);
        temp_detail.setVisible(false);

        temp_1.add(temp_detail, BorderLayout.SOUTH);

        temp_detail.setLayout(new GridLayout(5, 1, 20, 20));
        temp_detail.setBorder(
            BorderFactory.createLineBorder(Color.black, 2)
        );

        // 회원번호 / 회원ID / 이름 / 성별 / 등급
        JPanel panel_1 = new JPanel();
        panel_1.setBackground(SystemColor.controlHighlight);

        temp_detail.add(panel_1);
        panel_1.setLayout(new GridLayout(2, 5, 10, 10));

        panel_1.add(new JLabel("회원 번호"));
        panel_1.add(new JLabel("회원ID"));
        panel_1.add(new JLabel("이름"));
        panel_1.add(new JLabel("성별"));
        panel_1.add(new JLabel("등급"));

        textField_2 = new JTextField();
        panel_1.add(textField_2);

        textField_3 = new JTextField();
        panel_1.add(textField_3);

        textField_4 = new JTextField();
        panel_1.add(textField_4);

        cho_gender = new JComboBox<>();
        panel_1.add(cho_gender);

        cho_gender.addItem("");
        cho_gender.addItem("남");
        cho_gender.addItem("여");

        cho_grede = new JComboBox<>();
        panel_1.add(cho_grede);

        cho_grede.addItem("");
        cho_grede.addItem("브론즈");
        cho_grede.addItem("실버");
        cho_grede.addItem("골드");
        cho_grede.addItem("다이아");

        // 이메일 / 전화번호 / 주소
        JPanel panel_1_1 = new JPanel();
        panel_1_1.setBackground(SystemColor.controlHighlight);

        temp_detail.add(panel_1_1);
        panel_1_1.setLayout(new GridLayout(2, 3, 10, 10));

        panel_1_1.add(new JLabel("이메일"));
        panel_1_1.add(new JLabel("전화번호"));
        panel_1_1.add(new JLabel("주소"));

        cho_email = new JComboBox<>();
        panel_1_1.add(cho_email);

        cho_email.addItem("");
        cho_email.addItem("naver.com");
        cho_email.addItem("gmail.com");
        cho_email.addItem("daum.net");
        cho_email.addItem("kakao.com");
        cho_email.addItem("outlook.com");

        textField_7 = new JTextField();
        panel_1_1.add(textField_7);

        textField_8 = new JTextField();
        panel_1_1.add(textField_8);

        // 생년월일 검색
        JPanel panel_2 = new JPanel();
        panel_2.setBackground(SystemColor.controlHighlight);

        temp_detail.add(panel_2);
        panel_2.setLayout(new BorderLayout(0, 0));

        JLabel birthLabel = new JLabel("생년월일(99/01/01)");
        panel_2.add(birthLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setBackground(SystemColor.controlHighlight);

        panel_2.add(panel, BorderLayout.CENTER);

        cho_yyyy = new JComboBox<>();
        panel.add(cho_yyyy);
        SetYear(1900, 2026, cho_yyyy);

        cho_mm = new JComboBox<>();
        panel.add(cho_mm);
        SetDay(1, 12, cho_mm);

        cho_dd = new JComboBox<>();
        panel.add(cho_dd);
        SetDay(1, 31, cho_dd);

        panel.add(new JLabel("~"));

        cho_yyyy2 = new JComboBox<>();
        panel.add(cho_yyyy2);
        SetYear(1980, 2026, cho_yyyy2);

        cho_mm2 = new JComboBox<>();
        panel.add(cho_mm2);
        SetDay(1, 12, cho_mm2);

        cho_dd2 = new JComboBox<>();
        panel.add(cho_dd2);
        SetDay(1, 31, cho_dd2);

        // 가입일 검색
        JPanel panel_2_1 = new JPanel();
        panel_2_1.setBackground(SystemColor.controlHighlight);

        temp_detail.add(panel_2_1);
        panel_2_1.setLayout(new BorderLayout(0, 0));

        panel_2_1.add(new JLabel("가입일"), BorderLayout.NORTH);

        JPanel panel_4 = new JPanel();
        panel_4.setBackground(SystemColor.controlHighlight);

        panel_2_1.add(panel_4, BorderLayout.SOUTH);

        cho_yyyy_2 = new JComboBox<>();
        panel_4.add(cho_yyyy_2);
        SetYear(1980, 2026, cho_yyyy_2);

        cho_mm_2 = new JComboBox<>();
        panel_4.add(cho_mm_2);
        SetDay(1, 12, cho_mm_2);

        cho_dd_2 = new JComboBox<>();
        panel_4.add(cho_dd_2);
        SetDay(1, 31, cho_dd_2);

        panel_4.add(new JLabel("~"));

        cho_yyyy2_2 = new JComboBox<>();
        panel_4.add(cho_yyyy2_2);
        SetYear(1980, 2026, cho_yyyy2_2);

        cho_mm2_2 = new JComboBox<>();
        panel_4.add(cho_mm2_2);
        SetDay(1, 12, cho_mm2_2);

        cho_dd2_2 = new JComboBox<>();
        panel_4.add(cho_dd2_2);
        SetDay(1, 31, cho_dd2_2);

        // 누적금액 검색
        JPanel panel_2_1_1 = new JPanel();
        panel_2_1_1.setBackground(SystemColor.controlHighlight);

        temp_detail.add(panel_2_1_1);
        panel_2_1_1.setLayout(new BorderLayout(0, 0));

        panel_2_1_1.add(new JLabel("누적금액"), BorderLayout.NORTH);

        JPanel panel_4_1 = new JPanel();
        panel_4_1.setBackground(SystemColor.controlHighlight);

        panel_2_1_1.add(panel_4_1, BorderLayout.SOUTH);

        textField_23 = new JTextField();
        textField_23.setColumns(10);
        panel_4_1.add(textField_23);

        panel_4_1.add(new JLabel("원"));
        panel_4_1.add(new JLabel("~"));

        textField_25 = new JTextField();
        textField_25.setColumns(10);
        panel_4_1.add(textField_25);

        panel_4_1.add(new JLabel("원"));

        // 관리자 상단 메뉴
        JPanel panel_6 = new JPanel();
        temp_1.add(panel_6, BorderLayout.NORTH);

        panel_6.setLayout(new GridLayout(0, 3, 0, 0));

        JLabel lblProduct = new JLabel("[상품, 주문, 리뷰]");

        lblProduct.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                ProductView pv = new ProductView(parentMall);

                parentMall.showAdminCenterPanel(pv.getMainPanel());

                pv.dispose();
            }
        });

        lblProduct.setHorizontalAlignment(SwingConstants.CENTER);
        lblProduct.setFont(new Font("Dialog", Font.ITALIC, 16));

        panel_6.add(lblProduct);

        JLabel lblTitle = new JLabel("고객목록");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Dialog", Font.PLAIN, 38));

        panel_6.add(lblTitle);

        JLabel lblQuestion = new JLabel("[문의]");

        lblQuestion.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                QuestView qv = new QuestView(parentMall);

                parentMall.showAdminCenterPanel(qv.getMainPanel());

                qv.dispose();
            }
        });

        lblQuestion.setFont(new Font("Dialog", Font.ITALIC, 16));
        lblQuestion.setHorizontalAlignment(SwingConstants.CENTER);

        panel_6.add(lblQuestion);

        // 고객 목록 스크롤 영역
        JScrollPane scrollPane = new JScrollPane();

        scrollPane.setHorizontalScrollBarPolicy(
            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.setVerticalScrollBarPolicy(
            ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS
        );

        p_panel.add(scrollPane, BorderLayout.CENTER);

        panel_3 = new JPanel();
        panel_3.setBackground(Color.WHITE);

        scrollPane.setViewportView(panel_3);
        panel_3.setLayout(new GridLayout(20, 1, 0, 0));

        scrollPane.setViewportBorder(
            new LineBorder(Color.BLACK)
        );

        // 목록 제목
        panel_7 = new JPanel();

        scrollPane.setColumnHeaderView(panel_7);
        panel_7.setLayout(new GridLayout(1, 12, 0, 0));

        lblNewLabel_1 = new JLabel("회원 번호 ▼");
        addSortListener(lblNewLabel_1, "shopno");
        panel_7.add(lblNewLabel_1);

        lblNewLabel_2 = new JLabel("회원ID");
        addSortListener(lblNewLabel_2, "id");
        panel_7.add(lblNewLabel_2);

        lblNewLabel_3 = new JLabel("이름");
        addSortListener(lblNewLabel_3, "names");
        panel_7.add(lblNewLabel_3);

        lblNewLabel_4 = new JLabel("성별");
        addSortListener(lblNewLabel_4, "gen");
        panel_7.add(lblNewLabel_4);

        lblNewLabel_7 = new JLabel("나이");
        addSortListener(lblNewLabel_7, "age");
        panel_7.add(lblNewLabel_7);

        lblNewLabel_8 = new JLabel("이메일");
        addSortListener(lblNewLabel_8, "email");
        panel_7.add(lblNewLabel_8);

        lblNewLabel_9 = new JLabel("전화번호");
        addSortListener(lblNewLabel_9, "tel");
        panel_7.add(lblNewLabel_9);

        lblNewLabel_14 = new JLabel("생년월일");
        addSortListener(lblNewLabel_14, "birth");
        panel_7.add(lblNewLabel_14);

        lblNewLabel_10 = new JLabel("주소");
        addSortListener(lblNewLabel_10, "addr");
        panel_7.add(lblNewLabel_10);

        lblNewLabel_11 = new JLabel("가입일");
        addSortListener(lblNewLabel_11, "regdate");
        panel_7.add(lblNewLabel_11);

        lblNewLabel_12 = new JLabel("누적 금액");
        addSortListener(lblNewLabel_12, "total");
        panel_7.add(lblNewLabel_12);

        lblNewLabel_13 = new JLabel("등급");
        addSortListener(lblNewLabel_13, "grade");
        panel_7.add(lblNewLabel_13);

        // 하단 버튼
        JPanel temp2 = new JPanel();
        temp2.setBackground(Color.WHITE);
        temp2.setLayout(new BorderLayout(0, 0));

        p_panel.add(temp2, BorderLayout.SOUTH);

        JPanel panel_5 = new JPanel();
        panel_5.setBackground(Color.WHITE);

        temp2.add(panel_5, BorderLayout.EAST);
        panel_5.setLayout(
            new FlowLayout(FlowLayout.CENTER, 5, 5)
        );

        btn_add = new JButton("추가");
        panel_5.add(btn_add);
        btn_add.addActionListener(this);

        btnNewButton_1_1 = new JButton("수정");
        panel_5.add(btnNewButton_1_1);
        btnNewButton_1_1.addActionListener(this);

        btnNewButton_1_2 = new JButton("삭제");
        panel_5.add(btnNewButton_1_2);
        btnNewButton_1_2.addActionListener(this);

        // 날짜 선택 이벤트 등록
        addDateEvents();

        getSelect();

        setKoreanFont(p_main);
    }

    public ListView(ShopingMallView parentMall)
            throws ClassNotFoundException, SQLException {

        this();

        this.parentMall = parentMall;
    }

    // 정렬 이벤트
    private void addSortListener(JLabel label, String column) {

        label.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = column;

                resetSortLabels();

                label.setText(label.getText() + " ▼");

                getSelect();
            }
        });
    }

    private void resetSortLabels() {

        lblNewLabel_1.setText("회원 번호");
        lblNewLabel_2.setText("회원ID");
        lblNewLabel_3.setText("이름");
        lblNewLabel_4.setText("성별");
        lblNewLabel_7.setText("나이");
        lblNewLabel_8.setText("이메일");
        lblNewLabel_9.setText("전화번호");
        lblNewLabel_14.setText("생년월일");
        lblNewLabel_10.setText("주소");
        lblNewLabel_11.setText("가입일");
        lblNewLabel_12.setText("누적 금액");
        lblNewLabel_13.setText("등급");
    }

    // 날짜 콤보박스 생성
    public void SetDay(
            int start_,
            int end_,
            JComboBox<String> cho) {

        cho.addItem("");

        for (int i = start_; i <= end_; i++) {
            cho.addItem(String.valueOf(i));
        }
    }

    public void SetYear(
            int start_,
            int end_,
            JComboBox<String> cho) {

        cho.addItem("");

        for (int i = start_; i <= end_; i++) {
            cho.addItem(String.valueOf(i));
        }
    }

    // 날짜 콤보박스 선택 이벤트
    private void addDateEvents() {

        // 생년월일 시작
        cho_yyyy.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_yyyy).isEmpty()) {
                    cho_mm.setSelectedItem("");
                    cho_dd.setSelectedItem("");
                } else {
                    if (getComboValue(cho_mm).isEmpty()) {
                        cho_mm.setSelectedItem("1");
                    }

                    if (getComboValue(cho_dd).isEmpty()) {
                        cho_dd.setSelectedItem("1");
                    }
                }
            }
        });

        cho_mm.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_mm).isEmpty()) {
                    cho_yyyy.setSelectedItem("");
                    cho_dd.setSelectedItem("");
                } else if (getComboValue(cho_yyyy).isEmpty()) {
                    cho_mm.setSelectedItem("");
                }
            }
        });

        cho_dd.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_dd).isEmpty()) {
                    cho_yyyy.setSelectedItem("");
                    cho_mm.setSelectedItem("");
                } else if (getComboValue(cho_yyyy).isEmpty()) {
                    cho_dd.setSelectedItem("");
                }
            }
        });

        // 생년월일 종료
        cho_yyyy2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_yyyy2).isEmpty()) {
                    cho_mm2.setSelectedItem("");
                    cho_dd2.setSelectedItem("");
                } else {
                    if (getComboValue(cho_mm2).isEmpty()) {
                        cho_mm2.setSelectedItem("1");
                    }

                    if (getComboValue(cho_dd2).isEmpty()) {
                        cho_dd2.setSelectedItem("1");
                    }
                }
            }
        });

        cho_mm2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_mm2).isEmpty()) {
                    cho_yyyy2.setSelectedItem("");
                    cho_dd2.setSelectedItem("");
                } else if (getComboValue(cho_yyyy2).isEmpty()) {
                    cho_mm2.setSelectedItem("");
                }
            }
        });

        cho_dd2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_dd2).isEmpty()) {
                    cho_yyyy2.setSelectedItem("");
                    cho_mm2.setSelectedItem("");
                } else if (getComboValue(cho_yyyy2).isEmpty()) {
                    cho_dd2.setSelectedItem("");
                }
            }
        });

        // 가입일 시작
        cho_yyyy_2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_yyyy_2).isEmpty()) {
                    cho_mm_2.setSelectedItem("");
                    cho_dd_2.setSelectedItem("");
                } else {
                    if (getComboValue(cho_mm_2).isEmpty()) {
                        cho_mm_2.setSelectedItem("1");
                    }

                    if (getComboValue(cho_dd_2).isEmpty()) {
                        cho_dd_2.setSelectedItem("1");
                    }
                }
            }
        });

        cho_mm_2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_mm_2).isEmpty()) {
                    cho_yyyy_2.setSelectedItem("");
                    cho_dd_2.setSelectedItem("");
                } else if (getComboValue(cho_yyyy_2).isEmpty()) {
                    cho_mm_2.setSelectedItem("");
                }
            }
        });

        cho_dd_2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_dd_2).isEmpty()) {
                    cho_yyyy_2.setSelectedItem("");
                    cho_mm_2.setSelectedItem("");
                } else if (getComboValue(cho_yyyy_2).isEmpty()) {
                    cho_dd_2.setSelectedItem("");
                }
            }
        });

        // 가입일 종료
        cho_yyyy2_2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_yyyy2_2).isEmpty()) {
                    cho_mm2_2.setSelectedItem("");
                    cho_dd2_2.setSelectedItem("");
                } else {
                    if (getComboValue(cho_mm2_2).isEmpty()) {
                        cho_mm2_2.setSelectedItem("1");
                    }

                    if (getComboValue(cho_dd2_2).isEmpty()) {
                        cho_dd2_2.setSelectedItem("1");
                    }
                }
            }
        });

        cho_mm2_2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_mm2_2).isEmpty()) {
                    cho_yyyy2_2.setSelectedItem("");
                    cho_dd2_2.setSelectedItem("");
                } else if (getComboValue(cho_yyyy2_2).isEmpty()) {
                    cho_mm2_2.setSelectedItem("");
                }
            }
        });

        cho_dd2_2.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {

                if (getComboValue(cho_dd2_2).isEmpty()) {
                    cho_yyyy2_2.setSelectedItem("");
                    cho_mm2_2.setSelectedItem("");
                } else if (getComboValue(cho_yyyy2_2).isEmpty()) {
                    cho_dd2_2.setSelectedItem("");
                }
            }
        });
    }

    // 콤보박스에서 선택한 문자열 가져오기
    private String getComboValue(JComboBox<String> combo) {

        Object value = combo.getSelectedItem();

        return value == null ? "" : value.toString();
    }

    // 고객 목록 조회
    public void getSelect() {

        if (tglbtnNewToggleButton.isSelected()) {

            panel_3.removeAll();

        } else {

            panel_3.removeAll();
        }

        StringBuilder sql = new StringBuilder(
            "SELECT * FROM customers WHERE "
        );

        if (tglbtnNewToggleButton.isSelected()) {

            String shopno = textField_2.getText().trim();
            String id = textField_3.getText().trim();
            String name = textField_4.getText().trim();

            String gen = getComboValue(cho_gender);
            String grade = getComboValue(cho_grede);
            String email = getComboValue(cho_email);

            String tel = textField_7.getText().trim();
            String addr = textField_8.getText().trim();

            String b1 = getComboValue(cho_yyyy) + "/"
                    + getComboValue(cho_mm) + "/"
                    + getComboValue(cho_dd);

            String b2 = getComboValue(cho_yyyy2) + "/"
                    + getComboValue(cho_mm2) + "/"
                    + getComboValue(cho_dd2);

            String b3 = getComboValue(cho_yyyy_2) + "/"
                    + getComboValue(cho_mm_2) + "/"
                    + getComboValue(cho_dd_2);

            String b4 = getComboValue(cho_yyyy2_2) + "/"
                    + getComboValue(cho_mm2_2) + "/"
                    + getComboValue(cho_dd2_2);

            String minTotal = textField_23.getText().trim();
            String maxTotal = textField_25.getText().trim();

            if (!shopno.isEmpty()) {
                sql.append("shopno = ")
                   .append(shopno)
                   .append(" AND ");
            }

            if (!id.isEmpty()) {
                sql.append("id LIKE '%")
                   .append(id)
                   .append("%' AND ");
            }

            if (!name.isEmpty()) {
                sql.append("names LIKE '%")
                   .append(name)
                   .append("%' AND ");
            }

            if (!gen.isEmpty()) {
                sql.append("gen = '")
                   .append(gen)
                   .append("' AND ");
            }

            if (!grade.isEmpty()) {
                sql.append("grade = '")
                   .append(grade)
                   .append("' AND ");
            }

            if (!email.isEmpty()) {
                sql.append(
                    "substr(email,instr(email,'@')+1,length(email)) = '"
                )
                .append(email)
                .append("' AND ");
            }

            if (!tel.isEmpty()) {
                sql.append("tel LIKE '%")
                   .append(tel)
                   .append("%' AND ");
            }

            if (!addr.isEmpty()) {
                sql.append("addr LIKE '%")
                   .append(addr)
                   .append("%' AND ");
            }

            if (!getComboValue(cho_yyyy).isEmpty()) {
                sql.append("TO_DATE(birth) >= TO_DATE('")
                   .append(b1)
                   .append("') AND ");
            }

            if (!getComboValue(cho_yyyy2).isEmpty()) {
                sql.append("TO_DATE(birth) <= TO_DATE('")
                   .append(b2)
                   .append("') AND ");
            }

            if (!getComboValue(cho_yyyy_2).isEmpty()) {
                sql.append("TO_DATE(regdate) >= TO_DATE('")
                   .append(b3)
                   .append("') AND ");
            }

            if (!getComboValue(cho_yyyy2_2).isEmpty()) {
                sql.append("TO_DATE(regdate) <= TO_DATE('")
                   .append(b4)
                   .append("') AND ");
            }

            if (!minTotal.isEmpty() && !maxTotal.isEmpty()) {

                sql.append("total BETWEEN ")
                   .append(minTotal)
                   .append(" AND ")
                   .append(maxTotal)
                   .append(" AND ");

            } else if (!minTotal.isEmpty()) {

                sql.append("total >= ")
                   .append(minTotal)
                   .append(" AND ");

            } else if (!maxTotal.isEmpty()) {

                sql.append("total <= ")
                   .append(maxTotal)
                   .append(" AND ");
            }

        } else {

            String names = textField.getText().trim();

            if (!names.isEmpty()) {
                sql.append("names LIKE '%")
                   .append(names)
                   .append("%' AND ");
            }
        }

        sql.append("shopno<>0 and usestate = '사용중' ORDER BY ")
           .append(orderState);

        try {

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql.toString());

            ArrayList<String> alShopno = new ArrayList<>();
            ArrayList<String> alId = new ArrayList<>();
            ArrayList<String> alNames = new ArrayList<>();
            ArrayList<String> alGen = new ArrayList<>();
            ArrayList<String> alAge = new ArrayList<>();
            ArrayList<String> alEmail = new ArrayList<>();
            ArrayList<String> alTel = new ArrayList<>();
            ArrayList<String> alBirth = new ArrayList<>();
            ArrayList<String> alAddr = new ArrayList<>();
            ArrayList<String> alRegdate = new ArrayList<>();
            ArrayList<String> alTotal = new ArrayList<>();
            ArrayList<String> alGrade = new ArrayList<>();

            while (rs.next()) {

                alShopno.add(rs.getString("shopno"));
                alId.add(rs.getString("id"));
                alNames.add(rs.getString("names"));
                alGen.add(rs.getString("gen"));
                alAge.add(rs.getString("age"));
                alEmail.add(rs.getString("email"));
                alTel.add(rs.getString("tel"));
                alBirth.add(rs.getString("birth"));
                alAddr.add(rs.getString("addr"));
                alRegdate.add(rs.getString("regdate"));
                alTotal.add(rs.getString("total"));
                alGrade.add(rs.getString("grade"));
            }

            rs.close();
            st.close();

            int len = alShopno.size();

            pList = new Panel[len];
            cbs = new Checkbox[len];

            lList1 = new JLabel[len];
            lList2 = new JLabel[len];
            lList3 = new JLabel[len];
            lList4 = new JLabel[len];
            lList5 = new JLabel[len];
            lList6 = new JLabel[len];
            lList7 = new JLabel[len];
            lList8 = new JLabel[len];
            lList9 = new JLabel[len];
            lList10 = new JLabel[len];
            lList11 = new JLabel[len];

            panel_3.setLayout(new GridLayout(0, 1, 10, 10));

            for (int i = 0; i < len; i++) {

                pList[i] = new Panel(new GridLayout(1, 12));

                panel_3.add(pList[i]);

                cbs[i] = new Checkbox(alShopno.get(i));
                pList[i].add(cbs[i]);

                // ID
                lList1[i] = new JLabel(alId.get(i));
                pList[i].add(lList1[i]);

                // 이름
                lList2[i] = new JLabel(alNames.get(i));
                pList[i].add(lList2[i]);

                // 성별
                lList3[i] = new JLabel(alGen.get(i));
                pList[i].add(lList3[i]);

                // 나이
                lList4[i] = new JLabel(alAge.get(i));
                pList[i].add(lList4[i]);

                // 이메일
                String temp_email = alEmail.get(i);

                if (temp_email != null) {

                    if (temp_email.length() > 7) {
                        lList5[i] = new JLabel(
                            temp_email.substring(0, 7) + "..."
                        );

                        lList5[i].setToolTipText(temp_email);

                    } else {
                        lList5[i] = new JLabel(temp_email);
                    }

                } else {
                    lList5[i] = new JLabel("null");
                }

                pList[i].add(lList5[i]);

                // 전화번호
                String temp_tel = alTel.get(i);

                if (temp_tel != null) {

                    if (temp_tel.length() > 7) {
                        lList6[i] = new JLabel(
                            temp_tel.substring(0, 7) + "..."
                        );

                        lList6[i].setToolTipText(temp_tel);

                    } else {
                        lList6[i] = new JLabel(temp_tel);
                    }

                } else {
                    lList6[i] = new JLabel("null");
                }

                pList[i].add(lList6[i]);

                // 생년월일
                lList7[i] = new JLabel(alBirth.get(i));
                pList[i].add(lList7[i]);

                // 주소
                String temp_addr = alAddr.get(i);

                if (temp_addr != null) {

                    if (temp_addr.length() > 7) {
                        lList8[i] = new JLabel(
                            temp_addr.substring(0, 7) + "..."
                        );

                        lList8[i].setToolTipText(temp_addr);

                    } else {
                        lList8[i] = new JLabel(temp_addr);
                    }

                } else {
                    lList8[i] = new JLabel("null");
                }

                pList[i].add(lList8[i]);

                // 가입일
                lList9[i] = new JLabel(alRegdate.get(i));
                pList[i].add(lList9[i]);

                // 누적금액
                String temp_total = alTotal.get(i);

                if (temp_total != null && temp_total.length() > 7) {

                    lList10[i] = new JLabel(
                        temp_total.substring(0, 7) + "..."
                    );

                    lList10[i].setToolTipText(temp_total);

                } else {

                    lList10[i] = new JLabel(
                        temp_total == null ? "null" : temp_total
                    );
                }

                pList[i].add(lList10[i]);

                // 등급
                lList11[i] = new JLabel(alGrade.get(i));
                pList[i].add(lList11[i]);
            }

            panel_3.setPreferredSize(
                new Dimension(800, len * 40)
            );

            panel_3.revalidate();
            panel_3.repaint();

            this.revalidate();
            this.repaint();

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                this,
                "고객 목록을 불러오는 중 오류가 발생했습니다.\n"
                    + e.getMessage(),
                "DB 오류",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        // 상세 검색 버튼
        if (obj == tglbtnNewToggleButton) {

            if (tglbtnNewToggleButton.isSelected()) {

                temp_detail.setVisible(true);

                textField.setEditable(false);
                textField.setText("");
                textField.setBackground(Color.LIGHT_GRAY);

            } else {

                temp_detail.setVisible(false);

                textField.setEditable(true);
                textField.setText("");
                textField.setBackground(Color.WHITE);
            }

            p_main.revalidate();
            p_main.repaint();

        }

        // 검색 버튼
        else if (obj == btnNewButton) {

            getSelect();
        }

        // 삭제 버튼
        else if (obj == btnNewButton_1_2) {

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
            int selectedIndex = -1;

            for (int i = 0; i < cbs.length; i++) {

                if (cbs[i].getState()) {
                    count++;
                    selectedIndex = i;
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

                String delshopno = cbs[selectedIndex].getLabel();

                String sql =
                    "UPDATE customers SET usestate='미사용' "
                    + "WHERE shopno=" + delshopno;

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

                    getSelect();

                } catch (SQLException e1) {

                    e1.printStackTrace();
                }
            }
        }

        // 추가 버튼
        else if (obj == btn_add) {

            Main addview = new Main(this);

            addview.setVisible(true);
            addview.setLocation(1000, 100);
        }

        // 수정 버튼
        else if (obj == btnNewButton_1_1) {

            if (cbs == null || cbs.length == 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "수정할 고객이 없습니다.",
                    "선택 오류",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int count = 0;
            String temp = "";

            for (int i = 0; i < cbs.length; i++) {

                if (cbs[i].getState()) {

                    count++;

                    temp = cbs[i].getLabel();
                }
            }

            if (count == 1) {

                int t = Integer.parseInt(temp);

                Modify mf = new Modify(this);

                mf.getNum(t);
                mf.main();
                mf.setLocation(1000, 100);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "수정할 고객을 1명만 선택해주세요.",
                    "선택 오류",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    // 한글 글꼴 적용
    public void setKoreanFont(Component component) {

        Font oldFont = component.getFont();

        int style = oldFont != null
                ? oldFont.getStyle()
                : Font.PLAIN;

        int size = oldFont != null
                ? oldFont.getSize()
                : 14;

        component.setFont(
            new Font("맑은 고딕", style, size)
        );

        if (component instanceof Container) {

            Container container = (Container) component;

            for (Component c : container.getComponents()) {

                setKoreanFont(c);
            }
        }
    }

    @Override
    public Insets insets() {

        return new Insets(50, 30, 30, 30);
    }

    public void setParentMall(ShopingMallView parentMall2) {

        this.parentMall = parentMall2;
    }
}