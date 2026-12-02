
package managementProject;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import shopingMall.ShopingMallView;

public class ProductView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private ShopingMallView parentMall;
    private JPanel contentPane;

    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_4;
    private JTextField textField_5;

    JPanel panel_4;
    JPanel panel_9;
    JPanel panel_11;

    JToggleButton tglbtnNewToggleButton;

    JLabel lblNewLabel_9;
    JLabel lblNewLabel_10;
    JLabel lblNewLabel_11;
    JLabel lblNewLabel_12;
    JLabel lblNewLabel_17;
    JLabel lblNewLabel_18;
    JLabel lblNewLabel_19;

    JButton btnNewButton;
    JButton btnNewButton_1;
    JButton btnNewButton_2;

    String orderState = "pid";

    JCheckBox cbs[];

    Connection conn;

    JComboBox<String> choice;
    JComboBox<String> choice_1;

    JPanel pList[];

    JLabel lList1[];
    JLabel lList2[];
    JLabel lList3[];
    JLabel lList4[];
    JLabel lList5[];
    JLabel lList6[];

    private final Font koreanFont =
            new Font("맑은 고딕", Font.PLAIN, 12);

    // 상품 한 행의 높이
    private static final int ROW_HEIGHT = 30;

    // 한 화면에 표시할 상품 개수
    private static final int VISIBLE_PRODUCT_COUNT = 15;

    public ProductView() {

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

            JOptionPane.showMessageDialog(
                    this,
                    "데이터베이스 연결에 실패했습니다.",
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // 15개 상품을 표시할 수 있도록 창 높이 조정
        setBounds(100, 100, 800, 850);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        JPanel panel = new JPanel();
        contentPane.add(panel, BorderLayout.CENTER);
        panel.setLayout(new BorderLayout(0, 0));

        JPanel panel_1 = new JPanel();
        panel.add(panel_1, BorderLayout.NORTH);
        panel_1.setLayout(new BorderLayout(0, 0));

        JPanel panel_2 = new JPanel();
        panel_1.add(panel_2, BorderLayout.NORTH);
        panel_2.setLayout(new GridLayout(1, 3, 0, 0));

        // 문의
        JLabel lblNewLabel = new JLabel("[문의]");
        lblNewLabel.setFont(new Font("맑은 고딕", Font.ITALIC, 16));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel_2.add(lblNewLabel);

        lblNewLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                findParentMall();

                QuestView qv = new QuestView(parentMall);

                if (parentMall != null) {
                    parentMall.showAdminCenterPanel(qv.getMainPanel());
                    qv.dispose();
                } else {
                    qv.setVisible(true);
                }
            }
        });

        // 상품 목록 제목
        JLabel lblNewLabel_1 = new JLabel("상품 목록");
        lblNewLabel_1.setFont(new Font("맑은 고딕", Font.BOLD, 38));
        lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
        panel_2.add(lblNewLabel_1);

        // 고객 목록
        JLabel lblNewLabel_2 = new JLabel("[고객 목록]");
        lblNewLabel_2.setFont(new Font("맑은 고딕", Font.ITALIC, 16));
        lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
        panel_2.add(lblNewLabel_2);

        lblNewLabel_2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                findParentMall();

                try {
                    ListView lv = new ListView();
                    lv.setParentMall(parentMall);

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

        // 검색 영역
        JPanel panel_3 = new JPanel();
        panel_3.setBackground(Color.WHITE);
        panel_1.add(panel_3, BorderLayout.CENTER);
        panel_3.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

        textField = new JTextField();
        panel_3.add(textField);
        textField.setColumns(20);

        btnNewButton = new JButton("검색");
        panel_3.add(btnNewButton);
        btnNewButton.addActionListener(this);

        tglbtnNewToggleButton = new JToggleButton("상세");
        tglbtnNewToggleButton.addActionListener(this);
        panel_3.add(tglbtnNewToggleButton);

        // 상세 검색 영역
        panel_4 = new JPanel();
        panel_4.setBorder(new LineBorder(Color.BLACK, 2));
        panel_1.add(panel_4, BorderLayout.SOUTH);
        panel_4.setLayout(new GridLayout(2, 1, 0, 0));
        panel_4.setVisible(false);

        JPanel panel_6 = new JPanel();
        panel_4.add(panel_6);
        panel_6.setLayout(new GridLayout(2, 4, 30, 0));

        JLabel lblNewLabel_3 = new JLabel("상품 번호");
        panel_6.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("상품 이름");
        panel_6.add(lblNewLabel_4);

        JLabel lblNewLabel_5 = new JLabel("판매 상태");
        panel_6.add(lblNewLabel_5);

        JLabel lblNewLabel_15 = new JLabel("카테고리");
        panel_6.add(lblNewLabel_15);

        textField_1 = new JTextField();
        panel_6.add(textField_1);

        textField_2 = new JTextField();
        panel_6.add(textField_2);

        // 판매 상태
        choice = new JComboBox<String>();
        choice.addItem("");
        choice.addItem("판매중");
        choice.addItem("판매종료");
        panel_6.add(choice);

        // 카테고리
        choice_1 = new JComboBox<String>();
        choice_1.addItem("");
        choice_1.addItem("아날로그");
        choice_1.addItem("디지털");
        panel_6.add(choice_1);

        // 가격 검색 영역
        JPanel panel_5 = new JPanel();
        panel_4.add(panel_5);
        panel_5.setLayout(new BorderLayout(0, 0));

        JPanel panel_7 = new JPanel();
        panel_7.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel_5.add(panel_7, BorderLayout.CENTER);

        textField_4 = new JTextField();
        panel_7.add(textField_4);
        textField_4.setColumns(10);

        JLabel lblNewLabel_7 = new JLabel("원 ~ ");
        panel_7.add(lblNewLabel_7);

        textField_5 = new JTextField();
        panel_7.add(textField_5);
        textField_5.setColumns(10);

        JLabel lblNewLabel_8 = new JLabel("원");
        panel_7.add(lblNewLabel_8);

        JLabel lblNewLabel_6 = new JLabel("상품 가격");
        lblNewLabel_6.setHorizontalAlignment(SwingConstants.LEFT);
        panel_5.add(lblNewLabel_6, BorderLayout.NORTH);

        // 관리자 메뉴
        JPanel panel_12 = new JPanel();
        panel_12.setBorder(null);
        panel_12.setBackground(Color.WHITE);
        panel_1.add(panel_12, BorderLayout.WEST);

        JLabel lblNewLabel_13 = new JLabel("[상품 목록]");
        lblNewLabel_13.setFont(new Font("맑은 고딕", Font.BOLD, 14));
        panel_12.add(lblNewLabel_13);

        // 주문 목록
        JLabel lblNewLabel_14 = new JLabel("[주문 목록]");
        lblNewLabel_14.setFont(new Font("맑은 고딕", Font.ITALIC, 12));
        panel_12.add(lblNewLabel_14);

        lblNewLabel_14.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                findParentMall();

                BuyView bv = new BuyView(parentMall);

                if (parentMall != null) {
                    parentMall.showAdminCenterPanel(bv.getMainPanel());
                    bv.dispose();
                } else {
                    bv.setVisible(true);
                }
            }
        });

        // 리뷰 목록
        JLabel lblNewLabel_16 = new JLabel("[리뷰 목록]");
        lblNewLabel_16.setFont(new Font("맑은 고딕", Font.ITALIC, 12));
        panel_12.add(lblNewLabel_16);

        lblNewLabel_16.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                findParentMall();

                ReviewView rv = new ReviewView(parentMall);

                if (parentMall != null) {
                    parentMall.showAdminCenterPanel(rv.getMainPanel());
                    rv.dispose();
                } else {
                    rv.setVisible(true);
                }
            }
        });

        /*
         * 상품 목록 영역
         *
         * panel_9 안에 제목 행과 스크롤 영역을 분리한다.
         * 제목 행은 고정되고 상품 목록만 스크롤된다.
         */
        panel_9 = new JPanel(new BorderLayout(0, 0));
        panel.add(panel_9, BorderLayout.CENTER);

        // 상품 목록 제목 행
        JPanel panel_10 = new JPanel();
        panel_10.setLayout(new GridLayout(1, 7, 0, 0));
        panel_9.add(panel_10, BorderLayout.NORTH);

        orderState = "pid";

        // 상품 번호 정렬
        lblNewLabel_9 = new JLabel("상품 번호 ▼");

        lblNewLabel_9.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "pid";
                resetSortLabels();
                lblNewLabel_9.setText("상품 번호 ▼");

                getSelect();
            }
        });

        lblNewLabel_9.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_9);

        // 상품 이름 정렬
        lblNewLabel_10 = new JLabel("상품 이름");

        lblNewLabel_10.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "pname";
                resetSortLabels();
                lblNewLabel_10.setText("상품 이름 ▼");

                getSelect();
            }
        });

        lblNewLabel_10.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_10);

        // 가격 정렬
        lblNewLabel_11 = new JLabel("가격");

        lblNewLabel_11.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "price";
                resetSortLabels();
                lblNewLabel_11.setText("가격 ▼");

                getSelect();
            }
        });

        lblNewLabel_11.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_11);

        // 재고 정렬
        lblNewLabel_12 = new JLabel("재고");

        lblNewLabel_12.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "stock";
                resetSortLabels();
                lblNewLabel_12.setText("재고 ▼");

                getSelect();
            }
        });

        lblNewLabel_12.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_12);

        // 판매 상태 정렬
        lblNewLabel_17 = new JLabel("판매 상태");

        lblNewLabel_17.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "state";
                resetSortLabels();
                lblNewLabel_17.setText("판매 상태 ▼");

                getSelect();
            }
        });

        lblNewLabel_17.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_17);

        // 카테고리 정렬
        lblNewLabel_18 = new JLabel("카테고리");

        lblNewLabel_18.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "category";
                resetSortLabels();
                lblNewLabel_18.setText("카테고리 ▼");

                getSelect();
            }
        });

        lblNewLabel_18.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_18);

        // 하위 카테고리 정렬
        lblNewLabel_19 = new JLabel("하위 카테고리");

        lblNewLabel_19.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                orderState = "subcate";
                resetSortLabels();
                lblNewLabel_19.setText("하위 카테고리 ▼");

                getSelect();
            }
        });

        lblNewLabel_19.setFont(new Font("맑은 고딕", Font.BOLD, 12));
        panel_10.add(lblNewLabel_19);

        // 상품 데이터가 표시되는 영역
        panel_11 = new JPanel();
        panel_11.setLayout(new BoxLayout(panel_11, BoxLayout.Y_AXIS));

        // 상품 목록 전용 스크롤 패널
        JScrollPane scrollPane = new JScrollPane(panel_11);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getVerticalScrollBar().setUnitIncrement(30);

        // 약 15개 상품이 보이는 높이
        scrollPane.setPreferredSize(
                new Dimension(700, ROW_HEIGHT * VISIBLE_PRODUCT_COUNT)
        );

        panel_9.add(scrollPane, BorderLayout.CENTER);

        // 하단 버튼
        JPanel panel_8 = new JPanel();
        panel_8.setLayout(new FlowLayout(FlowLayout.RIGHT));
        panel.add(panel_8, BorderLayout.SOUTH);

        btnNewButton_1 = new JButton("추가");
        panel_8.add(btnNewButton_1);
        btnNewButton_1.addActionListener(this);

        btnNewButton_2 = new JButton("수정");
        panel_8.add(btnNewButton_2);
        btnNewButton_2.addActionListener(this);

        // 한글 폰트 적용
        setKoreanFont(contentPane);

        lblNewLabel.setFont(new Font("맑은 고딕", Font.ITALIC, 16));
        lblNewLabel_1.setFont(new Font("맑은 고딕", Font.BOLD, 38));
        lblNewLabel_2.setFont(new Font("맑은 고딕", Font.ITALIC, 16));
        lblNewLabel_13.setFont(new Font("맑은 고딕", Font.BOLD, 14));

        getSelect();
    }

    /**
     * 부모 쇼핑몰 화면을 전달받는 생성자
     */
    public ProductView(ShopingMallView parentMall) {
        this();
        this.parentMall = parentMall;
    }

    /**
     * 부모 쇼핑몰 화면 찾기
     */
    private void findParentMall() {

        if (parentMall == null) {

            Window win = SwingUtilities.getWindowAncestor(this);

            if (win instanceof ShopingMallView) {
                parentMall = (ShopingMallView) win;
            }
        }
    }

    /**
     * 정렬 라벨 초기화
     */
    private void resetSortLabels() {

        lblNewLabel_9.setText("상품 번호");
        lblNewLabel_10.setText("상품 이름");
        lblNewLabel_11.setText("가격");
        lblNewLabel_12.setText("재고");
        lblNewLabel_17.setText("판매 상태");
        lblNewLabel_18.setText("카테고리");
        lblNewLabel_19.setText("하위 카테고리");
    }

    /**
     * 한글 폰트 적용
     */
    private void setKoreanFont(Component component) {

        component.setFont(koreanFont);

        if (component instanceof Container) {

            Component[] components =
                    ((Container) component).getComponents();

            for (Component child : components) {
                setKoreanFont(child);
            }
        }
    }

    /**
     * 상품 조회
     */
    public void getSelect() {

        if (conn == null) {
            return;
        }

        StringBuilder sql = new StringBuilder(
                "SELECT * FROM product WHERE pid <> 0 "
        );

        List<Object> params = new ArrayList<Object>();

        try {

            if (tglbtnNewToggleButton.isSelected()) {

                // 상품 번호
                String pid = textField_1.getText().trim();

                if (!pid.isEmpty()) {
                    sql.append(" AND pid = ?");
                    params.add(Integer.parseInt(pid));
                }

                // 상품 이름
                String pname = textField_2.getText().trim();

                if (!pname.isEmpty()) {
                    sql.append(" AND pname LIKE ?");
                    params.add("%" + pname + "%");
                }

                // 판매 상태
                String state = String.valueOf(
                        choice.getSelectedItem()
                );

                if (!state.isEmpty()) {
                    sql.append(" AND state = ?");
                    params.add(state);
                }

                // 카테고리
                String cate = String.valueOf(
                        choice_1.getSelectedItem()
                );

                if (!cate.isEmpty()) {
                    sql.append(" AND category = ?");
                    params.add(cate);
                }

                // 최저 가격
                String minPrice = textField_4.getText().trim();

                if (!minPrice.isEmpty()) {
                    sql.append(" AND price >= ?");
                    params.add(Integer.parseInt(minPrice));
                }

                // 최고 가격
                String maxPrice = textField_5.getText().trim();

                if (!maxPrice.isEmpty()) {
                    sql.append(" AND price <= ?");
                    params.add(Integer.parseInt(maxPrice));
                }

            } else {

                // 일반 검색
                String pname = textField.getText().trim();

                if (!pname.isEmpty()) {
                    sql.append(" AND pname LIKE ?");
                    params.add("%" + pname + "%");
                }
            }

            // 정렬 기준은 지정된 컬럼만 사용
            String[] allowedColumns = {
                    "pid",
                    "pname",
                    "price",
                    "stock",
                    "state",
                    "category",
                    "subcate"
            };

            boolean validOrder = false;

            for (String column : allowedColumns) {

                if (column.equals(orderState)) {
                    validOrder = true;
                    break;
                }
            }

            if (!validOrder) {
                orderState = "pid";
            }

            sql.append(" ORDER BY ").append(orderState);

            try (PreparedStatement ps =
                    conn.prepareStatement(sql.toString())) {

                for (int i = 0; i < params.size(); i++) {
                    ps.setObject(i + 1, params.get(i));
                }

                try (ResultSet rs = ps.executeQuery()) {

                    panel_11.removeAll();

                    ArrayList<String> alPid = new ArrayList<String>();
                    ArrayList<String> alPname = new ArrayList<String>();
                    ArrayList<String> alPrice = new ArrayList<String>();
                    ArrayList<String> alStock = new ArrayList<String>();
                    ArrayList<String> alState = new ArrayList<String>();
                    ArrayList<String> alCate = new ArrayList<String>();
                    ArrayList<String> alSubcate = new ArrayList<String>();

                    while (rs.next()) {

                        alPid.add(rs.getString("pid"));
                        alPname.add(rs.getString("pname"));
                        alPrice.add(rs.getString("price"));
                        alStock.add(rs.getString("stock"));
                        alState.add(rs.getString("state"));
                        alCate.add(rs.getString("category"));
                        alSubcate.add(rs.getString("subcate"));
                    }

                    int len = alPid.size();

                    pList = new JPanel[len];
                    cbs = new JCheckBox[len];

                    lList1 = new JLabel[len];
                    lList2 = new JLabel[len];
                    lList3 = new JLabel[len];
                    lList4 = new JLabel[len];
                    lList5 = new JLabel[len];
                    lList6 = new JLabel[len];

                    for (int i = 0; i < len; i++) {

                        // 상품 한 줄
                        pList[i] = new JPanel(
                                new GridLayout(1, 7, 0, 0)
                        );

                        // 모든 상품 행의 높이를 30px로 고정
                        pList[i].setPreferredSize(
                                new Dimension(700, ROW_HEIGHT)
                        );

                        pList[i].setMinimumSize(
                                new Dimension(0, ROW_HEIGHT)
                        );

                        pList[i].setMaximumSize(
                                new Dimension(
                                        Integer.MAX_VALUE,
                                        ROW_HEIGHT
                                )
                        );

                        pList[i].setAlignmentX(Component.LEFT_ALIGNMENT);

                        panel_11.add(pList[i]);

                        // 상품 번호 체크박스
                        cbs[i] = new JCheckBox(alPid.get(i));
                        pList[i].add(cbs[i]);

                        // 상품명
                        String tempPname = alPname.get(i);

                        if (tempPname != null && tempPname.length() > 7) {

                            lList1[i] = new JLabel(
                                    tempPname.substring(0, 6) + "..."
                            );

                            lList1[i].setToolTipText(tempPname);

                        } else {

                            lList1[i] = new JLabel(tempPname);
                        }

                        pList[i].add(lList1[i]);

                        // 가격
                        lList2[i] = new JLabel(alPrice.get(i));
                        pList[i].add(lList2[i]);

                        // 재고
                        lList3[i] = new JLabel(alStock.get(i));
                        pList[i].add(lList3[i]);

                        // 판매 상태
                        lList4[i] = new JLabel(alState.get(i));
                        pList[i].add(lList4[i]);

                        // 카테고리
                        lList5[i] = new JLabel(alCate.get(i));
                        pList[i].add(lList5[i]);

                        // 하위 카테고리
                        lList6[i] = new JLabel(alSubcate.get(i));
                        pList[i].add(lList6[i]);
                    }

                    // 상품 목록 갱신
                    panel_11.revalidate();
                    panel_11.repaint();

                    panel_9.revalidate();
                    panel_9.repaint();

                    contentPane.revalidate();
                    contentPane.repaint();
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "상품 번호와 가격에는 숫자만 입력해주세요.",
                    "검색 오류",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "상품 조회 중 오류가 발생했습니다.\n" + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    /**
     * 다른 화면에서 사용할 상품 화면 패널
     */
    public JPanel getMainPanel() {
        return contentPane;
    }

    /**
     * 버튼 이벤트
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == tglbtnNewToggleButton) {

            if (tglbtnNewToggleButton.isSelected()) {

                textField.setEditable(false);
                textField.setBackground(Color.LIGHT_GRAY);

                panel_4.setVisible(true);

            } else {

                textField.setEditable(true);
                textField.setBackground(Color.WHITE);

                panel_4.setVisible(false);
            }

            getSelect();

        } else if (obj == btnNewButton) {

            // 검색
            getSelect();

        } else if (obj == btnNewButton_1) {

            // 상품 추가
            ProductAddView pav = new ProductAddView(this);
            pav.setVisible(true);
            pav.setLocation(850, 100);

        } else if (obj == btnNewButton_2) {

            // 상품 수정
            int temp = getIdNum();

            if (temp > 0) {

                ProductUpdateView puv = new ProductUpdateView(this);
                puv.setVisible(true);
                puv.getPid(temp);
                puv.setLocation(850, 100);
            }
        }
    }

    /**
     * 선택한 상품 번호 반환
     */
    public int getIdNum() {

        if (cbs == null || cbs.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "수정할 상품이 없습니다."
            );

            return 0;
        }

        int temp = 0;
        int countcbs = 0;

        for (int i = 0; i < cbs.length; i++) {

            if (cbs[i].isSelected()) {
                countcbs++;
            }
        }

        if (countcbs > 1) {

            JOptionPane.showMessageDialog(
                    this,
                    "1개만 선택할 수 있습니다."
            );

        } else if (countcbs == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "수정할 상품 1개를 선택해주세요."
            );

        } else {

            for (int i = 0; i < cbs.length; i++) {

                if (cbs[i].isSelected()) {

                    temp = Integer.parseInt(cbs[i].getText());
                    break;
                }
            }
        }

        return temp;
    }
    

    public void refreshShopingMall() {
        // 현재 관리자 상품 목록만 DB에서 다시 조회
        getSelect();
    }

    
}
