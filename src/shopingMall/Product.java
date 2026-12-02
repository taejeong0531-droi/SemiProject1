
package shopingMall;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class Product extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private Runnable backAction;

    int targetPid;
    int currentShopNo;

    String url = "jdbc:oracle:thin:@localhost:1521:xe";
    String dbId = "scott";
    String dbPw = "1234";

    public Product() {
    }

    public Product(int targetPid, int currentShopNo, Runnable backAction) {

        this.targetPid = targetPid;
        this.currentShopNo = currentShopNo;
        this.backAction = backAction;

        setTitle("상품 상세페이지");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 950, 950);

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        // ==========================================
        // 뒤로가기 상단 영역
        // ==========================================

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(Color.WHITE);

        JButton btnBack = new JButton("← 뒤로가기");
        btnBack.setFont(new Font("맑은 고딕", Font.BOLD, 15));
        btnBack.setFocusPainted(false);
        btnBack.setBackground(Color.WHITE);
        btnBack.setBorder(new EmptyBorder(8, 12, 8, 12));
        btnBack.setCursor(
                new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnBack.addActionListener(e -> {
            if (backAction != null) {
                backAction.run();
            }
        });

        topBar.add(btnBack);
        contentPane.add(topBar, BorderLayout.NORTH);

        // ==========================================
        // 상품 정보 기본값
        // ==========================================

        int dbPrice = 0;
        String dbPname = "";
        String dbDetail = "";
        int dbStock = 0;
        String dbState = "판매종료";
        String dbImageUrl = null;

        // ==========================================
        // DB에서 상품 정보 조회
        // ==========================================

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (Connection conn =
                    DriverManager.getConnection(url, dbId, dbPw);

                 PreparedStatement pstmt = conn.prepareStatement(
                         "SELECT pname, price, stock, detail, state, url "
                       + "FROM PRODUCT WHERE pid = ?")) {

                pstmt.setInt(1, targetPid);

                try (ResultSet rs = pstmt.executeQuery()) {

                    if (rs.next()) {

                        dbPname = rs.getString("pname");
                        dbPrice = rs.getInt("price");
                        dbStock = rs.getInt("stock");
                        dbDetail = rs.getString("detail");
                        dbState = rs.getString("state");
                        dbImageUrl = rs.getString("url");

                        System.out.println("===== 상품 DB 조회 성공 =====");
                        System.out.println("상품 번호: " + targetPid);
                        System.out.println("상품명: " + dbPname);
                        System.out.println("가격: " + dbPrice);
                        System.out.println("이미지 경로: " + dbImageUrl);

                    } else {

                        JOptionPane.showMessageDialog(
                                this, "해당 상품을 찾을 수 없습니다.");
                    }
                }
            }

        } catch (Exception e) {

            System.out.println("===== 상품 DB 조회 실패 =====");
            e.printStackTrace();
        }

        // ==========================================
        // 전체 상세페이지 구성
        // ==========================================

        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(Color.WHITE);

        JPanel centerWrapper =
                new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));

        centerWrapper.setBackground(Color.WHITE);

        JPanel fixedContentPanel =
                new JPanel(new BorderLayout(0, 25));

        fixedContentPanel.setPreferredSize(new Dimension(800, 1100));

        fixedContentPanel.setBackground(Color.WHITE);

        // ==========================================
        // 상단 상품 정보 영역
        // ==========================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(30, 0));

        centerPanel.setBackground(Color.WHITE);
        centerPanel.setPreferredSize(
                new Dimension(800, 400));

        centerPanel.setMinimumSize(
                new Dimension(800, 400));

        centerPanel.setMaximumSize(
                new Dimension(800, 400));

        JPanel leftPanel = new JPanel(new BorderLayout());

        leftPanel.setBackground(new Color(248, 248, 248));
        leftPanel.setBorder(
                new LineBorder(new Color(230, 230, 230)));

        leftPanel.setPreferredSize(new Dimension(380, 400));
        leftPanel.setMinimumSize(new Dimension(380, 400));
        leftPanel.setMaximumSize(new Dimension(380, 400));

        JLabel lblMainImgText =
                new JLabel("", SwingConstants.CENTER);

        lblMainImgText.setFont(
                new Font("맑은 고딕", Font.PLAIN, 14));

        lblMainImgText.setForeground(Color.GRAY);

        // DB 이미지 표시
        ImageIcon productIcon =
                loadProductImage(dbImageUrl, 380, 400);

        if (productIcon != null) {

            lblMainImgText.setIcon(productIcon);

        } else {

            lblMainImgText.setText(
                    "<html><center>상품 이미지를 불러올 수 없습니다.<br>"
                    + "DB URL: " + dbImageUrl + "</center></html>"
            );

            System.out.println("이미지 로딩 실패: " + dbImageUrl);
        }

        leftPanel.add(lblMainImgText, BorderLayout.CENTER);
        centerPanel.add(leftPanel, BorderLayout.CENTER);

        // ==========================================
        // 오른쪽 상품 정보
        // ==========================================

        JPanel rightPanel = new JPanel(new BorderLayout());

        rightPanel.setBackground(Color.WHITE);
        rightPanel.setPreferredSize(
                new Dimension(380, 620));

        centerPanel.add(rightPanel, BorderLayout.EAST);

        String formattedBasePrice =
                String.format("%,d", dbPrice);

        JLabel lblNewLabel =
                new JLabel(formattedBasePrice);

        lblNewLabel.setFont(
                new Font("굴림", Font.BOLD, 28));

        rightPanel.add(lblNewLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        rightPanel.add(panel, BorderLayout.CENTER);

        JLabel lblNewLabel_1 =
                new JLabel(dbPname);

        lblNewLabel_1.setFont(
                new Font("굴림", Font.PLAIN, 22));

        panel.add(lblNewLabel_1, BorderLayout.NORTH);

        JPanel panel_1 = new JPanel(new BorderLayout());
        panel_1.setBackground(Color.WHITE);

        panel.add(panel_1, BorderLayout.CENTER);

        JPanel panel_2 =
                new JPanel(new BorderLayout(10, 0));
        panel_2.setBackground(Color.white);

        panel_1.add(panel_2, BorderLayout.NORTH);

//        JLabel lblNewLabel_2 =
//                new JLabel("배송지:");
//
//        lblNewLabel_2.setFont(
//                new Font("굴림", Font.PLAIN, 16));
//
//        panel_2.add(lblNewLabel_2, BorderLayout.WEST);

//        JLabel lblNewLabel_3 =
//                new JLabel("[배송지]");
//
//        lblNewLabel_3.setFont(
//                new Font("굴림", Font.PLAIN, 16));
//
//        panel_2.add(lblNewLabel_3, BorderLayout.CENTER);

        JPanel panel_3 = new JPanel(new BorderLayout());
        panel_3.setBackground(Color.WHITE);

        panel_1.add(panel_3, BorderLayout.CENTER);

        JPanel panel_4 =
                new JPanel(new BorderLayout(10, 0));
        panel_4.setBackground(Color.white);
        panel_3.add(panel_4, BorderLayout.NORTH);

        JLabel lblNewLabel_4 =
                new JLabel("배송정보:");

        lblNewLabel_4.setFont(
                new Font("굴림", Font.PLAIN, 16));

        panel_4.add(lblNewLabel_4, BorderLayout.WEST);

        JLabel lblNewLabel_5 = new JLabel(
                dbDetail + " (재고: " + dbStock + "개 / "
                + dbState + ")");

        lblNewLabel_5.setFont(
                new Font("굴림", Font.PLAIN, 14));

        panel_4.add(lblNewLabel_5, BorderLayout.CENTER);

        // ==========================================
        // 장바구니 버튼
        // ==========================================

        JPanel panel_5 = new JPanel(new BorderLayout());

        panel_3.add(panel_5, BorderLayout.SOUTH);

        JButton btnNewButton =
                new JButton("장바구니 담기");

        btnNewButton.setFont(
                new Font("굴림", Font.PLAIN, 20));

        btnNewButton.setBackground(
                new Color(30, 30, 30));

        btnNewButton.setForeground(Color.WHITE);
        btnNewButton.setFocusPainted(false);

        panel_5.add(btnNewButton);

        // ==========================================
        // 가격 및 수량 조절 영역
        // ==========================================

        JPanel panel_6Wrapper =
                new JPanel(new BorderLayout());

        panel_6Wrapper.setBackground(Color.WHITE);

        JPanel panel_6 =
                new JPanel(new FlowLayout(
                        FlowLayout.CENTER, 40, 10));

        panel_6.setBackground(
                new Color(255, 255, 255));

        panel_6.setPreferredSize(
                new Dimension(380, 70));

        JLabel lblPrice =
                new JLabel(formattedBasePrice + "원");

        lblPrice.setFont(
                new Font("굴림", Font.BOLD, 15));

        panel_6.add(lblPrice);

        JPanel qtyControlPanel =
                new JPanel(new FlowLayout(
                        FlowLayout.LEFT, 5, 0));

        qtyControlPanel.setBackground(
                new Color(255,255,255));
        JLabel lblQtyTitle =
                new JLabel("수량: ");

        lblQtyTitle.setFont(
                new Font("굴림", Font.PLAIN, 13));

        JTextField tfQuantity = new JTextField("1", 3);

        tfQuantity.setFont(
                new Font("굴림", Font.BOLD, 13));

        tfQuantity.setHorizontalAlignment(
                JTextField.CENTER);

        tfQuantity.setEditable(false);
        tfQuantity.setBackground(Color.WHITE);
        tfQuantity.setOpaque(true);

        JPanel spinnerPanel =
                new JPanel(new GridLayout(2, 1, 0, 0));
        spinnerPanel.setBackground(
                new Color(255,255,255));

        JButton btnUp = new JButton("▲");
        JButton btnDown = new JButton("▼");

        btnUp.setMargin(new Insets(0, 2, 0, 2));
        btnDown.setMargin(new Insets(0, 2, 0, 2));

        spinnerPanel.add(btnUp);
        spinnerPanel.add(btnDown);

        qtyControlPanel.add(lblQtyTitle);
        qtyControlPanel.add(tfQuantity);
        qtyControlPanel.add(spinnerPanel);

        panel_6.add(qtyControlPanel);

        panel_6Wrapper.add(panel_6, BorderLayout.NORTH);

        panel_3.add(panel_6Wrapper, BorderLayout.CENTER);

        // ==========================================
        // 수량 및 가격 계산
        // ==========================================

        final int unitPrice = dbPrice;
        final int[] quantity = { 1 };

        Runnable updateView = () -> {

            tfQuantity.setText(
                    String.valueOf(quantity[0]));

            int totalPrice =
                    quantity[0] * unitPrice;

            String formattedPrice =
                    String.format("%,d", totalPrice);

            lblPrice.setText(formattedPrice + "원");
        };

        btnUp.addActionListener(e -> {

            quantity[0]++;
            updateView.run();
        });

        btnDown.addActionListener(e -> {

            if (quantity[0] > 1) {

                quantity[0]--;
                updateView.run();
            }
        });

        // ==========================================
        // 장바구니 DB 저장
        // ==========================================

        btnNewButton.addActionListener(e -> {

            int qtyToCart = quantity[0];

            if (currentShopNo <= 0) {

                JOptionPane.showMessageDialog(
                        this, "로그인 해주세요");

                return;
            }

            // 장바구니 저장용 MERGE SQL
            String sql =
                    "MERGE INTO cart c "
                  + "USING (SELECT ? shopno, ? pid FROM dual) src "
                  + "ON (c.shopno = src.shopno AND c.pid = src.pid) "
                  + "WHEN MATCHED THEN "
                  + "UPDATE SET c.count = c.count + ? "
                  + "WHEN NOT MATCHED THEN "
                  + "INSERT (shopno, pid, count) "
                  + "VALUES (?, ?, ?)";

            try {

                Class.forName(
                        "oracle.jdbc.driver.OracleDriver");

                try (Connection conn =
                        DriverManager.getConnection(
                                url, dbId, dbPw)) {

                    // 회원 확인
                    String checkCustomer =
                            "SELECT COUNT(*) FROM customers "
                          + "WHERE shopno = ?";

                    try (PreparedStatement checkStmt =
                            conn.prepareStatement(checkCustomer)) {

                        checkStmt.setInt(1, currentShopNo);

                        try (ResultSet rs =
                                checkStmt.executeQuery()) {

                            rs.next();

                            if (rs.getInt(1) == 0) {

                                JOptionPane.showMessageDialog(
                                        this,
                                        "회원 정보를 찾을 수 없습니다.\n"
                                        + "회원 번호: " + currentShopNo);

                                return;
                            }
                        }
                    }

                    // 상품 확인
                    String checkProduct =
                            "SELECT COUNT(*) FROM product "
                          + "WHERE pid = ?";

                    try (PreparedStatement checkStmt =
                            conn.prepareStatement(checkProduct)) {

                        checkStmt.setInt(1, targetPid);

                        try (ResultSet rs =
                                checkStmt.executeQuery()) {

                            rs.next();

                            if (rs.getInt(1) == 0) {

                                JOptionPane.showMessageDialog(
                                        this,
                                        "상품 정보를 찾을 수 없습니다.");

                                return;
                            }
                        }
                    }

                    // 장바구니 저장
                    try (PreparedStatement pstmt =
                            conn.prepareStatement(sql)) {

                        pstmt.setInt(1, currentShopNo);
                        pstmt.setInt(2, targetPid);
                        pstmt.setInt(3, qtyToCart);
                        pstmt.setInt(4, currentShopNo);
                        pstmt.setInt(5, targetPid);
                        pstmt.setInt(6, qtyToCart);

                        int result =
                                pstmt.executeUpdate();

                        if (result > 0) {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "장바구니에 담았습니다!");
                        }
                    }
                }

            } catch (Exception ex) {

                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "장바구니 저장 실패\n" + ex.getMessage(),
                        "DB 오류",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }

            quantity[0] = 1;
            updateView.run();
        });

        // ==========================================
        // 하단 상세 및 리뷰 영역
        // ==========================================

        JPanel topGroupPanel =
                new JPanel(new BorderLayout(0, 15));

        topGroupPanel.setBackground(Color.WHITE);
        topGroupPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomContainer = new JPanel(new BorderLayout(0, 10));
        bottomContainer.setBackground(Color.WHITE);


        // DB 리뷰 영역 생성
        JPanel reviewArea =
                createReviewArea(targetPid);

        bottomContainer.add(
                reviewArea, BorderLayout.CENTER);

        // ==========================================
        // 전체 화면 결합
        // ==========================================

        fixedContentPanel.add(
                topGroupPanel, BorderLayout.NORTH);

        fixedContentPanel.add(
                bottomContainer, BorderLayout.CENTER);

        centerWrapper.add(fixedContentPanel);

        mainContainer.add(
                centerWrapper, BorderLayout.CENTER);

        // ==========================================
        // 마우스 휠 스크롤 설정
        // ==========================================

        JScrollPane scrollPane =
                new JScrollPane(mainContainer);

        scrollPane.setWheelScrollingEnabled(true);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane.setBorder(null);

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(30);

        scrollPane.getVerticalScrollBar()
                .setBlockIncrement(300);

        addWheelListenerToAll(
                mainContainer, scrollPane);

        contentPane.add(
                scrollPane, BorderLayout.CENTER);

        contentPane.revalidate();
        contentPane.repaint();
    }

    // ==========================================
    // DB 이미지 경로에서 이미지 불러오기
    // ==========================================

    private ImageIcon loadProductImage(
            String imagePath,
            int width,
            int height) {

        if (imagePath == null
                || imagePath.trim().isEmpty()) {

            return null;
        }

        try {

            BufferedImage image = null;

           

                // 프로젝트 내부 또는 컴퓨터 이미지
                File imageFile = new File(imagePath);

                if (imageFile.exists()) {

                    image = ImageIO.read(imageFile);

                } else {

                    // 클래스패스 내부 이미지 검색
                    String resourcePath =
                            imagePath.startsWith("/")
                            ? imagePath
                            : "/" + imagePath;

                    URL resourceUrl =
                            getClass().getResource(resourcePath);

                    if (resourceUrl != null) {

                        image = ImageIO.read(resourceUrl);
                    }
                }
            

            if (image == null) {

                System.out.println(
                        "이미지를 읽을 수 없습니다: "
                        + imagePath);

                return null;
            }

            Image scaledImage =
                    image.getScaledInstance(
                            width,
                            height,
                            Image.SCALE_SMOOTH);

            return new ImageIcon(scaledImage);

        } catch (Exception e) {

            System.out.println(
                    "이미지 로딩 오류: " + imagePath);

            e.printStackTrace();

            return null;
        }
    }

    // ==========================================
    // 상세 화면 패널 반환
    // ==========================================

    public JPanel getMainPanel() {

        return contentPane;
    }

    // ==========================================
    // 리뷰 카드 생성
    // 별점 | 작성자 | 리뷰 내용
    // ==========================================

    private JPanel createReviewCard(
            String stars,
            String userName,
            String content) {

        JPanel card =
                new JPanel(new GridBagLayout());

        card.setBackground(Color.WHITE);

        card.setBorder(
                new EmptyBorder(12, 15, 12, 15));

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 5, 0, 15);
        gbc.anchor = GridBagConstraints.WEST;

        // 별점
        JLabel lblStar = new JLabel(stars);

        lblStar.setFont(
                new Font("맑은 고딕", Font.BOLD, 14));

        lblStar.setForeground(
                new Color(230, 170, 30));

        lblStar.setPreferredSize(
                new Dimension(110, 25));

        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;

        card.add(lblStar, gbc);

        // 작성자 이름
        JLabel lblName =
                new JLabel(userName == null ? "" : userName);

        lblName.setFont(
                new Font("맑은 고딕", Font.BOLD, 13));

        lblName.setPreferredSize(
                new Dimension(100, 25));

        gbc.gridx = 1;
        gbc.weightx = 0;

        card.add(lblName, gbc);

        // 리뷰 내용
        String safeContent =
                escapeHtml(content);

        JLabel lblContent = new JLabel(
                "<html><div style='width:480px;'>"
                + safeContent
                + "</div></html>");

        lblContent.setFont(
                new Font("맑은 고딕", Font.PLAIN, 13));

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        card.add(lblContent, gbc);

        return card;
    }

    // ==========================================
    // 상세페이지 내부 모든 컴포넌트에 마우스 휠 적용
    // ==========================================

    private void addWheelListenerToAll(
            Component component,
            JScrollPane scrollPane) {

        component.addMouseWheelListener(
                new MouseWheelListener() {

            @Override
            public void mouseWheelMoved(
                    MouseWheelEvent e) {

                JScrollBar bar =
                        scrollPane.getVerticalScrollBar();

                int currentValue =
                        bar.getValue();

                int moveAmount =
                        bar.getUnitIncrement()
                        * e.getWheelRotation() * 3;

                int newValue =
                        currentValue + moveAmount;

                int maxValue =
                        bar.getMaximum()
                        - bar.getVisibleAmount();

                newValue = Math.max(
                        0, Math.min(newValue, maxValue));

                bar.setValue(newValue);

                e.consume();
            }
        });

        // 자식 컴포넌트에도 적용
        if (component instanceof Container) {

            Container container =
                    (Container) component;

            for (Component child :
                    container.getComponents()) {

                addWheelListenerToAll(
                        child, scrollPane);
            }
        }
    }

    // ==========================================
    // DB 리뷰 영역 생성
    // ==========================================

    private JPanel createReviewArea(int pid) {

        JPanel reviewArea =
                new JPanel(new BorderLayout(0, 15));

        reviewArea.setBackground(Color.WHITE);

        JLabel lblReviewHeader =
                new JLabel("리뷰");

        lblReviewHeader.setFont(
                new Font("맑은 고딕", Font.BOLD, 18));

        reviewArea.add(
                lblReviewHeader, BorderLayout.NORTH);

        JPanel reviewContentPanel =
                new JPanel(new BorderLayout(0, 15));

        reviewContentPanel.setBackground(Color.WHITE);

        // ==========================================
        // 별점 요약 영역
        // ==========================================

        JPanel ratingSummaryBox =
                new JPanel(new BorderLayout());

        ratingSummaryBox.setBackground(
                new Color(250, 250, 250));

        ratingSummaryBox.setBorder(
                new LineBorder(
                        new Color(230, 230, 230), 1));

        ratingSummaryBox.setPreferredSize(
                new Dimension(800, 80));

        JLabel lblScore =
                new JLabel("", SwingConstants.CENTER);

        lblScore.setFont(
                new Font("맑은 고딕", Font.BOLD, 18));

        ratingSummaryBox.add(
                lblScore, BorderLayout.CENTER);

        // ==========================================
        // 리뷰 목록 영역
        // ==========================================

        JPanel reviewListPanel =
                new JPanel(new BorderLayout(0, 10));

        reviewListPanel.setBackground(Color.WHITE);

        JPanel reviewCardsPanel =
                new JPanel(new GridLayout(0, 1, 0, 10));

        reviewCardsPanel.setBackground(Color.WHITE);

        // ==========================================
        // DB 조회 SQL
        // ==========================================

        String sql =
                "SELECT c.names, r.review, r.star "
              + "FROM review r "
              + "JOIN customers c ON r.shopno = c.shopno "
              + "WHERE r.pid = ? "
              + "ORDER BY r.rid DESC";

        String ratingSql =
                "SELECT AVG(star), COUNT(*) "
              + "FROM review "
              + "WHERE pid = ?";

        try {

            Class.forName(
                    "oracle.jdbc.driver.OracleDriver");

            try (Connection conn =
                    DriverManager.getConnection(
                            url, dbId, dbPw)) {

                // ==========================================
                // 평균 별점 및 리뷰 개수
                // ==========================================

                try (PreparedStatement pstmt =
                        conn.prepareStatement(ratingSql)) {

                    pstmt.setInt(1, pid);

                    try (ResultSet rs =
                            pstmt.executeQuery()) {

                        if (rs.next()) {

                            double avgStar =
                                    rs.getDouble(1);

                            boolean avgIsNull =
                                    rs.wasNull();

                            int reviewCount =
                                    rs.getInt(2);

                            if (avgIsNull) {
                                avgStar = 0;
                            }

                            lblScore.setText(
                                    "★ "
                                    + String.format(
                                            "%.1f", avgStar)
                                    + "     ("
                                    + reviewCount
                                    + "개)"
                            );
                        }
                    }
                }

                // ==========================================
                // 리뷰 목록 조회
                // ==========================================

                try (PreparedStatement pstmt =
                        conn.prepareStatement(sql)) {

                    pstmt.setInt(1, pid);

                    try (ResultSet rs =
                            pstmt.executeQuery()) {

                        int count = 0;

                        while (rs.next()) {

                            String writer =
                                    rs.getString("names");

                            String review =
                                    rs.getString("review");

                            double star =
                                    rs.getDouble("star");

                            // 리뷰 카드 생성
                            JPanel reviewCard =
                                    createReviewCard(
                                            makeStarText(star),
                                            writer,
                                            review);

                            reviewCardsPanel.add(
                                    reviewCard);

                            count++;
                        }

                        // 리뷰가 없는 경우
                        if (count == 0) {

                            JLabel emptyLabel =
                                    new JLabel(
                                            "아직 등록된 리뷰가 없습니다.",
                                            SwingConstants.CENTER);

                            emptyLabel.setFont(
                                    new Font(
                                            "맑은 고딕",
                                            Font.PLAIN,
                                            14));

                            emptyLabel.setForeground(
                                    Color.GRAY);

                            reviewCardsPanel.add(
                                    emptyLabel);
                        }
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "리뷰 조회 중 오류가 발생했습니다.\n"
                    + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE);
        }

        reviewListPanel.add(
                reviewCardsPanel, BorderLayout.CENTER);

        reviewContentPanel.add(
                ratingSummaryBox, BorderLayout.NORTH);

        reviewContentPanel.add(
                reviewListPanel, BorderLayout.CENTER);

        reviewArea.add(
                reviewContentPanel, BorderLayout.CENTER);

        return reviewArea;
    }

    // ==========================================
    // 별점 표시
    // ==========================================

    private String makeStarText(double star) {

        int fullStar =
                (int) Math.round(star);

        // 별점 범위 제한
        fullStar = Math.max(
                0, Math.min(fullStar, 5));

        StringBuilder result =
                new StringBuilder();

        for (int i = 0; i < 5; i++) {

            if (i < fullStar) {

                result.append("★ ");

            } else {

                result.append("☆ ");
            }
        }

        return result.toString();
    }

    // ==========================================
    // HTML 특수문자 처리
    // ==========================================

    private String escapeHtml(String text) {

        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\n", "<br>");
    }
}
