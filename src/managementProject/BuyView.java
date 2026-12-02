
package managementProject;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import shopingMall.ShopingMallView;

public class BuyView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField textField;

    // 메인 쇼핑몰 화면 연결
    private ShopingMallView parentMall;

    // DB 연결
    private Connection conn;

    // 정렬 기준
    private String orderState1 = "bid";
    private String orderState2 = "bid";

    // 폰트
    private final Font normalFont =
            new Font("맑은 고딕", Font.PLAIN, 13);

    private final Font boldFont =
            new Font("맑은 고딕", Font.BOLD, 14);

    private final Font titleFont =
            new Font("맑은 고딕", Font.BOLD, 30);

    // 처리 중 패널
    private JPanel panel_10;

    // 처리 완료 패널
    private JPanel panel_15;

    // 정렬 제목
    private JLabel lblNewLabel_6;
    private JLabel lblNewLabel_7;
    private JLabel lblNewLabel_8;

    private JLabel lblNewLabel_12;
    private JLabel lblNewLabel_13;
    private JLabel lblNewLabel_14;

    private JLabel lblNewLabel_32;
    private JLabel lblNewLabel_33;

    // 주문 상태 콤보박스
    private ArrayList<JComboBox<String>> choiceList =
            new ArrayList<JComboBox<String>>();

    private ArrayList<JComboBox<String>> choiceList_2 =
            new ArrayList<JComboBox<String>>();

    // 주문 번호 라벨
    private ArrayList<JLabel> lList0 =
            new ArrayList<JLabel>();

    private ArrayList<JLabel> lList0_2 =
            new ArrayList<JLabel>();

    // 저장 버튼
    private JButton btnNewButton_1;

    /**
     * 기본 생성자
     */
    public BuyView() {

        connectDB();

        setTitle("주문 목록");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 1100, 650);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // 상단 메뉴
        createTopMenu();

        // 주문 목록 화면
        createOrderPanel();

        // 주문 목록 조회
        getSelect1();
        getSelect2();

    }

    /**
     * 메인 쇼핑몰 화면에서 사용할 생성자
     */
    public BuyView(ShopingMallView parentMall) {

        this();

        this.parentMall = parentMall;
    }

    /**
     * DB 연결
     */
    private void connectDB() {

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            String url = "jdbc:oracle:thin:@localhost:1521:xe";
            String user = "scott";
            String pwd = "1234";

            conn = DriverManager.getConnection(url, user, pwd);

        } catch (ClassNotFoundException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Oracle JDBC 드라이버를 찾을 수 없습니다."
            );

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "데이터베이스 연결에 실패했습니다."
            );
        }
    }

    /**
     * 상단 메뉴 생성
     */
    private void createTopMenu() {

        JPanel panel = new JPanel(new GridLayout(1, 3, 0, 0));

        contentPane.add(panel, BorderLayout.NORTH);

        // 문의
        JLabel lblQuest = new JLabel("[문의]");
        lblQuest.setHorizontalAlignment(SwingConstants.CENTER);
        lblQuest.setFont(new Font("맑은 고딕", Font.ITALIC, 16));

        lblQuest.setForeground(Color.BLACK);
        lblQuest.setCursor(
                new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        lblQuest.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                QuestView qv = new QuestView(parentMall);

                if (parentMall != null) {

                    parentMall.showAdminCenterPanel(
                            qv.getMainPanel()
                    );

                    qv.dispose();

                } else {

                    qv.setVisible(true);
                }
            }
        });

        panel.add(lblQuest);

        // 제목
        JLabel lblTitle = new JLabel("주문 목록");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(titleFont);

        panel.add(lblTitle);

        // 고객 목록
        JLabel lblCustomer = new JLabel("[고객 목록]");
        lblCustomer.setHorizontalAlignment(SwingConstants.CENTER);
        lblCustomer.setFont(new Font("맑은 고딕", Font.PLAIN, 16));

        lblCustomer.setCursor(
                new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        lblCustomer.addMouseListener(new MouseAdapter() {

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

        panel.add(lblCustomer);
    }

    /**
     * 주문 목록 화면 생성
     */
    private void createOrderPanel() {

        JPanel panel_1 = new JPanel(new BorderLayout());

        contentPane.add(panel_1, BorderLayout.CENTER);

        // 메뉴 및 검색 영역
        JPanel panel_3 = new JPanel(new BorderLayout());

        panel_1.add(panel_3, BorderLayout.NORTH);

        // 상품 / 주문 / 리뷰 메뉴
        JPanel panel_4 = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panel_4.setBackground(Color.WHITE);

        panel_3.add(panel_4, BorderLayout.WEST);

        JLabel lblProduct = new JLabel("[상품 목록]");
        lblProduct.setFont(normalFont);
        lblProduct.setCursor(
                new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        lblProduct.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                ProductView pv = new ProductView(parentMall);

                if (parentMall != null) {

                    parentMall.showAdminCenterPanel(
                            pv.getMainPanel()
                    );

                } else {

                    pv.setVisible(true);
                }
            }
        });

        panel_4.add(lblProduct);

        JLabel lblOrder = new JLabel("[주문 목록]");
        lblOrder.setFont(boldFont);

        panel_4.add(lblOrder);

        JLabel lblReview = new JLabel("[리뷰 목록]");
        lblReview.setFont(normalFont);
        lblReview.setCursor(
                new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
        );

        lblReview.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                ReviewView rv = new ReviewView(parentMall);

                if (parentMall != null) {

                    parentMall.showAdminCenterPanel(
                            rv.getMainPanel()
                    );

                } else {

                    rv.setVisible(true);
                }
            }
        });

        panel_4.add(lblReview);

        // 검색 영역
        JPanel panel_5 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel_5.setBackground(Color.WHITE);

        panel_3.add(panel_5, BorderLayout.CENTER);

        textField = new JTextField();
        textField.setFont(normalFont);
        textField.setColumns(20);

        panel_5.add(textField);

        JButton btnSearch = new JButton("상품 번호 검색");
        btnSearch.setFont(normalFont);

        btnSearch.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                getSelect1();
                getSelect2();
            }
        });

        panel_5.add(btnSearch);

        // 처리 중 / 처리 완료 영역
        JPanel panel_6 = new JPanel(new GridLayout(2, 1, 10, 10));

        panel_1.add(panel_6, BorderLayout.CENTER);

        // 처리 중 영역
        createProcessingPanel(panel_6);

        // 처리 완료 영역
        createCompletePanel(panel_6);
    }

    /**
     * 처리 중 주문 패널
     */
    private void createProcessingPanel(JPanel parent) {

        JPanel panel_7 = new JPanel(new BorderLayout());

        parent.add(panel_7);

        // 정렬 영역
        JPanel panel_9 = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 30, 5)
        );

        panel_7.add(panel_9, BorderLayout.NORTH);

        lblNewLabel_32 = new JLabel("주문 번호 ▼");
        lblNewLabel_32.setFont(normalFont);

        lblNewLabel_32.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState1 = "bid";

                lblNewLabel_32.setText("주문 번호 ▼");
                lblNewLabel_6.setText("상품 번호");
                lblNewLabel_7.setText("회원 번호");
                lblNewLabel_8.setText("주문 개수");

                getSelect1();
            }
        });

        panel_9.add(lblNewLabel_32);

        lblNewLabel_6 = new JLabel("상품 번호");
        lblNewLabel_6.setFont(normalFont);

        lblNewLabel_6.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState1 = "pid";

                lblNewLabel_32.setText("주문 번호");
                lblNewLabel_6.setText("상품 번호 ▼");
                lblNewLabel_7.setText("회원 번호");
                lblNewLabel_8.setText("주문 개수");

                getSelect1();
            }
        });

        panel_9.add(lblNewLabel_6);

        lblNewLabel_7 = new JLabel("회원 번호");
        lblNewLabel_7.setFont(normalFont);

        lblNewLabel_7.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState1 = "shopno";

                lblNewLabel_32.setText("주문 번호");
                lblNewLabel_6.setText("상품 번호");
                lblNewLabel_7.setText("회원 번호 ▼");
                lblNewLabel_8.setText("주문 개수");

                getSelect1();
            }
        });

        panel_9.add(lblNewLabel_7);

        lblNewLabel_8 = new JLabel("주문 개수");
        lblNewLabel_8.setFont(normalFont);

        lblNewLabel_8.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState1 = "count";

                lblNewLabel_32.setText("주문 번호");
                lblNewLabel_6.setText("상품 번호");
                lblNewLabel_7.setText("회원 번호");
                lblNewLabel_8.setText("주문 개수 ▼");

                getSelect1();
            }
        });

        panel_9.add(lblNewLabel_8);

        // 주문 데이터 영역
        JScrollPane scrollPane = new JScrollPane();

        panel_7.add(scrollPane, BorderLayout.CENTER);

        panel_10 = new JPanel();
        panel_10.setBackground(Color.WHITE);
        panel_10.setLayout(
                new BoxLayout(panel_10, BoxLayout.Y_AXIS)
        );

        scrollPane.setViewportView(panel_10);

        // 테이블 제목
        JPanel panel_16 = createTableHeader();

        scrollPane.setColumnHeaderView(panel_16);

        // 하단 영역
        JPanel panel_11 = new JPanel(new GridLayout(1, 2));

        panel_7.add(panel_11, BorderLayout.SOUTH);

        JPanel panel_12 = new JPanel(new GridLayout(1, 2));

        panel_11.add(panel_12);

        JLabel lblProcessing = new JLabel("▲ 처리 중");
        lblProcessing.setFont(normalFont);

        panel_12.add(lblProcessing);

        JLabel lblComplete = new JLabel("처리 완료 ▼");
        lblComplete.setFont(normalFont);
        lblComplete.setHorizontalAlignment(SwingConstants.RIGHT);

        panel_12.add(lblComplete);

        JPanel panel_13 = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        panel_11.add(panel_13);

        btnNewButton_1 = new JButton("저장");
        btnNewButton_1.setFont(normalFont);
        btnNewButton_1.addActionListener(this);

        panel_13.add(btnNewButton_1);
    }

    /**
     * 처리 완료 주문 패널
     */
    private void createCompletePanel(JPanel parent) {

        JPanel panel_8 = new JPanel(new BorderLayout());

        parent.add(panel_8);

        // 정렬 영역
        JPanel panel_14 = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 30, 5)
        );

        panel_8.add(panel_14, BorderLayout.NORTH);

        lblNewLabel_33 = new JLabel("주문 번호 ▼");
        lblNewLabel_33.setFont(normalFont);

        lblNewLabel_33.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState2 = "bid";

                lblNewLabel_33.setText("주문 번호 ▼");
                lblNewLabel_12.setText("상품 번호");
                lblNewLabel_13.setText("회원 번호");
                lblNewLabel_14.setText("주문 개수");

                getSelect2();
            }
        });

        panel_14.add(lblNewLabel_33);

        lblNewLabel_12 = new JLabel("상품 번호");
        lblNewLabel_12.setFont(normalFont);

        lblNewLabel_12.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState2 = "pid";

                lblNewLabel_33.setText("주문 번호");
                lblNewLabel_12.setText("상품 번호 ▼");
                lblNewLabel_13.setText("회원 번호");
                lblNewLabel_14.setText("주문 개수");

                getSelect2();
            }
        });

        panel_14.add(lblNewLabel_12);

        lblNewLabel_13 = new JLabel("회원 번호");
        lblNewLabel_13.setFont(normalFont);

        lblNewLabel_13.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState2 = "shopno";

                lblNewLabel_33.setText("주문 번호");
                lblNewLabel_12.setText("상품 번호");
                lblNewLabel_13.setText("회원 번호 ▼");
                lblNewLabel_14.setText("주문 개수");

                getSelect2();
            }
        });

        panel_14.add(lblNewLabel_13);

        lblNewLabel_14 = new JLabel("주문 개수");
        lblNewLabel_14.setFont(normalFont);

        lblNewLabel_14.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                orderState2 = "count";

                lblNewLabel_33.setText("주문 번호");
                lblNewLabel_12.setText("상품 번호");
                lblNewLabel_13.setText("회원 번호");
                lblNewLabel_14.setText("주문 개수 ▼");

                getSelect2();
            }
        });

        panel_14.add(lblNewLabel_14);

        // 주문 데이터 영역
        JScrollPane scrollPane_1 = new JScrollPane();

        panel_8.add(scrollPane_1, BorderLayout.CENTER);

        panel_15 = new JPanel();
        panel_15.setBackground(Color.WHITE);
        panel_15.setLayout(
                new BoxLayout(panel_15, BoxLayout.Y_AXIS)
        );

        scrollPane_1.setViewportView(panel_15);

        // 테이블 제목
        JPanel panel_17 = createTableHeader();

        scrollPane_1.setColumnHeaderView(panel_17);

        JLabel emptyLabel = new JLabel(" ");
        panel_8.add(emptyLabel, BorderLayout.SOUTH);
    }

    /**
     * 테이블 제목 생성
     */
    private JPanel createTableHeader() {

        JPanel header = new JPanel(new GridLayout(1, 9, 0, 0));

        header.setBackground(new Color(192, 192, 192));

        String[] titles = {
                "주문 번호",
                "상품 번호",
                "상품명",
                "회원 번호",
                "이름",
                "주문 개수",
                "주소",
                "상태",
                "비고"
        };

        for (String title : titles) {

            JLabel label = new JLabel(title);

            label.setFont(boldFont);
            label.setHorizontalAlignment(SwingConstants.CENTER);

            header.add(label);
        }

        header.setPreferredSize(new Dimension(1000, 30));

        return header;
    }

    /**
     * 주문 데이터 클래스
     */
    private class OrderRow {

        String bid;
        String pid;
        String pname;
        String shopno;
        String names;
        String count;
        String addr;
        String state;
        String note;
    }

    /**
     * 처리 중 목록 조회
     */
    public void getSelect1() {

        loadOrders(false);
    }

    /**
     * 처리 완료 목록 조회
     */
    public void getSelect2() {

        loadOrders(true);
    }

    /**
     * 주문 목록 조회 공통 메서드
     */
    private void loadOrders(boolean completed) {

        if (conn == null) {
            return;
        }

        String pidText = textField.getText().trim();

        // 상품 번호 검색값 검사
        if (!pidText.isEmpty()) {

            try {

                Integer.parseInt(pidText);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "상품 번호는 숫자로 입력해주세요."
                );

                return;
            }
        }

        JPanel targetPanel = completed ? panel_15 : panel_10;

        targetPanel.removeAll();

        if (completed) {

            choiceList_2.clear();
            lList0_2.clear();

        } else {

            choiceList.clear();
            lList0.clear();
        }

        String sql =
                "SELECT b.bid, b.pid, p.pname, c.shopno, c.names, " +
                "b.count, c.addr, b.state, b.note " +
                "FROM product p, customers c, buy b " +
                "WHERE b.pid = p.pid " +
                "AND b.shopno = c.shopno ";

        if (completed) {

            sql +=
                    "AND b.state IN ('환불', '취소', '배송 완료') ";

        } else {

            sql +=
                    "AND (b.state IS NULL OR b.state = '접수' " +
                    "OR b.state = '배송중') ";
        }

        if (!pidText.isEmpty()) {
            sql += "AND b.pid = ? ";
        }

        // 정렬 컬럼은 지정된 값만 사용
        String orderColumn = completed ? orderState2 : orderState1;

        if (!orderColumn.equals("bid")
                && !orderColumn.equals("pid")
                && !orderColumn.equals("shopno")
                && !orderColumn.equals("count")) {

            orderColumn = "bid";
        }

        sql += "ORDER BY b." + orderColumn;

        ArrayList<OrderRow> rows = new ArrayList<OrderRow>();

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            if (!pidText.isEmpty()) {
                ps.setInt(1, Integer.parseInt(pidText));
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    OrderRow row = new OrderRow();

                    row.bid = String.valueOf(rs.getInt("bid"));
                    row.pid = String.valueOf(rs.getInt("pid"));
                    row.pname = rs.getString("pname");
                    row.shopno = String.valueOf(rs.getInt("shopno"));
                    row.names = rs.getString("names");
                    row.count = String.valueOf(rs.getInt("count"));
                    row.addr = rs.getString("addr");
                    row.state = rs.getString("state");
                    row.note = rs.getString("note");

                    rows.add(row);
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "주문 목록을 불러오지 못했습니다."
            );
        }

        // 검색 결과 출력
        for (OrderRow row : rows) {

            createOrderRow(targetPanel, row, completed);
        }

        if (rows.isEmpty()) {

            JLabel emptyLabel = new JLabel("주문 내역이 없습니다.");

            emptyLabel.setFont(normalFont);
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);

            targetPanel.add(emptyLabel);
        }

        targetPanel.setPreferredSize(
                new Dimension(
                        1000,
                        Math.max(1, rows.size()) * 45
                )
        );

        targetPanel.revalidate();
        targetPanel.repaint();

        this.revalidate();
        this.repaint();
    }

    /**
     * 주문 한 줄 생성
     */
    private void createOrderRow(
            JPanel targetPanel,
            OrderRow row,
            boolean completed
    ) {

        JPanel rowPanel = new JPanel(
                new GridLayout(1, 9, 10, 5)
        );

        rowPanel.setBackground(Color.WHITE);
        rowPanel.setPreferredSize(new Dimension(1000, 40));
        rowPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        // 주문 번호
        JLabel lblBid = createRowLabel(row.bid);

        rowPanel.add(lblBid);

        if (completed) {
            lList0_2.add(lblBid);
        } else {
            lList0.add(lblBid);
        }

        // 상품 번호
        rowPanel.add(createRowLabel(row.pid));

        // 상품명
        rowPanel.add(createRowLabel(row.pname));

        // 회원 번호
        rowPanel.add(createRowLabel(row.shopno));

        // 이름
        rowPanel.add(createRowLabel(row.names));

        // 주문 개수
        rowPanel.add(createRowLabel(row.count));

        // 주소
        rowPanel.add(createRowLabel(row.addr));

        // 상태 콤보박스
        JComboBox<String> combo = new JComboBox<String>();

        setChoice(combo);

        if (row.state == null) {
            combo.setSelectedItem("");
        } else {
            combo.setSelectedItem(row.state);
        }

        combo.setFont(normalFont);

        rowPanel.add(combo);

        if (completed) {
            choiceList_2.add(combo);
        } else {
            choiceList.add(combo);
        }

        // 비고 버튼
        JButton btnNote = new JButton(row.bid + "번 주문 비고");

        btnNote.setFont(new Font("맑은 고딕", Font.PLAIN, 11));

        final int bid = Integer.parseInt(row.bid);

        btnNote.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                BuyNoteView bnv = new BuyNoteView(bid);

                bnv.setVisible(true);
                bnv.setLocationRelativeTo(BuyView.this);
            }
        });

        rowPanel.add(btnNote);

        targetPanel.add(rowPanel);
    }

    /**
     * 주문 목록 라벨 생성
     */
    private JLabel createRowLabel(String text) {

        JLabel label = new JLabel(text == null ? "" : text);

        label.setFont(normalFont);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        return label;
    }

    /**
     * 주문 상태 선택 항목
     */
    public void setChoice(JComboBox<String> combo) {

        combo.removeAllItems();

        combo.addItem("");
        combo.addItem("배송 완료");
        combo.addItem("배송중");
        combo.addItem("접수");
        combo.addItem("취소");
        combo.addItem("환불");
    }

    /**
     * 주문 상태 전체 저장
     */
    public void saveAll() {

        if (conn == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "데이터베이스 연결을 확인해주세요."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "저장하시겠습니까?",
                "저장 확인",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "UPDATE buy SET state = ? WHERE bid = ?";

        boolean oldAutoCommit = true;

        try {

            oldAutoCommit = conn.getAutoCommit();

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                // 처리 중 주문 저장
                for (int i = 0; i < lList0.size(); i++) {

                    String bid = lList0.get(i).getText();

                    String state = String.valueOf(
                            choiceList.get(i).getSelectedItem()
                    );

                    if (state.isEmpty()) {

                        ps.setNull(1, java.sql.Types.VARCHAR);

                    } else {

                        ps.setString(1, state);
                    }

                    ps.setInt(2, Integer.parseInt(bid));

                    ps.addBatch();
                }

                // 처리 완료 주문 저장
                for (int i = 0; i < lList0_2.size(); i++) {

                    String bid = lList0_2.get(i).getText();

                    String state = String.valueOf(
                            choiceList_2.get(i).getSelectedItem()
                    );

                    if (state.isEmpty()) {

                        ps.setNull(1, java.sql.Types.VARCHAR);

                    } else {

                        ps.setString(1, state);
                    }

                    ps.setInt(2, Integer.parseInt(bid));

                    ps.addBatch();
                }

                ps.executeBatch();
            }

            conn.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "주문 상태가 저장되었습니다."
            );

        } catch (SQLException e) {

            try {
                conn.rollback();
            } catch (SQLException rollbackError) {
                rollbackError.printStackTrace();
            }

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "주문 상태 저장에 실패했습니다."
            );

        } finally {

            try {
                conn.setAutoCommit(oldAutoCommit);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // 변경된 주문 상태에 맞게 목록 다시 조회
        getSelect1();
        getSelect2();
    }

    /**
     * 주문 상태 개별 업데이트
     */
    public void updateOne(String sql) {

        if (conn == null) {
            return;
        }

        try (java.sql.Statement st = conn.createStatement()) {

            st.executeUpdate(sql);

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    /**
     * 버튼 이벤트
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == btnNewButton_1) {

            saveAll();
        }
    }

    /**
     * ShopingMallView에 삽입할 화면 반환
     */
    public JPanel getMainPanel() {

        return contentPane;
    }

    /**
     * DB 연결 종료
     */
    public void closeDB() {

        try {

            if (conn != null && !conn.isClosed()) {
                conn.close();
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}
