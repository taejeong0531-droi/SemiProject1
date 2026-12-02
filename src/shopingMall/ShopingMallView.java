package shopingMall;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Label;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;

import managementProject.LoginView;
import managementProject.ListView;

public class ShopingMallView extends JFrame {

	private Container mallMainContent;
    public Connection conn;
    public int loginShopno = 0; // 로그인한 고객 번호. 관리자/로그아웃 상태는 0

    private JPanel contentPane;
    public JPanel centerPanel;
    public JLabel lblLoginState;
    public JLabel lblAdminPage;

    public JPanel head_3;
    public JPanel categoripanel;
    public JTextField tf_select;
    public JButton bt_select;
    public String getcatego;
    public JPanel panel_6;
    public JComboBox<String> cbCategory;
    public JPanel subcategori;
    public JLabel lblMainCategory;
    public String selectedSubCategory = "전체";
    public String searchKeyword = "";
    public JLabel lblCustomerName;
    
    public ArrayList<JPanel> arrlistJpan;
    public ArrayList<String> arrlistStr;

    // DB에서 읽은 상품 정보와 이미지 캐시
    public ArrayList<Product> productList = new ArrayList<Product>();
    public HashMap<String, ImageIcon> imageCache = new HashMap<String, ImageIcon>();
    public int currentPage = 1;
    public int pageSize = 12;

    String url;
    JPanel product1;
    int price;
    String pname;
    

    public ShopingMallView() {
    	try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:xe";
	        String user = "scott";
	        String password = "1234";
	        conn = java.sql.DriverManager.getConnection(url, user, password);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 1000, 900);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // 전체 메인 패널
        JPanel p_main = new JPanel();
        p_main.setLayout(new BorderLayout(0, 0));

        // 1. NORTH (상단 전체 영역 - 2단 구조 고정)
        JPanel head = new JPanel();
        head.setBackground(Color.WHITE);
        head.setOpaque(true);
        p_main.add(head, BorderLayout.NORTH);
        head.setLayout(new BorderLayout(0, 0));

        // [1행] 로고, 검색창, 유저 메뉴 영역
        JPanel row1 = new JPanel(new BorderLayout());
        row1.setBackground(Color.WHITE);
        row1.setBorder(new EmptyBorder(10, 10, 5, 10));
        head.add(row1, BorderLayout.NORTH);

        // 1행 좌측: 쇼핑몰 로고 + 검색창 + 검색 버튼
        JPanel row1Left = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        row1Left.setBackground(Color.WHITE);

        JLabel la_headLabel = new JLabel("똑딱똑딱");
        la_headLabel.setFont(new Font("맑은 고딕", Font.BOLD, 25));
        la_headLabel.setForeground(new Color(35, 75, 125));
        la_headLabel.setBorder(new EmptyBorder(0, 2, 3, 12));
        la_headLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        la_headLabel.setToolTipText("똑딱똑딱 홈으로 이동");
        la_headLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                goHome();
            }
        });
        row1Left.add(la_headLabel);

     // 고객 이름 표시 라벨
     lblCustomerName = new JLabel("");
     lblCustomerName.setFont(new Font("맑은 고딕", Font.BOLD, 14));
     lblCustomerName.setForeground(new Color(35, 90, 160));
     lblCustomerName.setBorder(new EmptyBorder(0, 5, 0, 10));
     lblCustomerName.setVisible(false);

     row1Left.add(lblCustomerName);

     
     
     tf_select = new JTextField();
        tf_select.setColumns(20);
        row1Left.add(tf_select);

        bt_select = new JButton("검색");
        row1Left.add(bt_select);
        bt_select.addActionListener(e -> searchProducts());
        tf_select.addActionListener(e -> searchProducts());

        row1.add(row1Left, BorderLayout.WEST);

     // 1행 우측: 관리자페이지, 고객 이름, 로그인, 마이페이지, 장바구니
        JPanel row1Right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        row1Right.setBackground(Color.WHITE);

        lblAdminPage = new JLabel("관리자페이지 ");
        lblAdminPage.setVisible(false);
        lblAdminPage.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        lblAdminPage.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                
                if (head_3 != null) head_3.setVisible(false);
                if (categoripanel != null) categoripanel.setVisible(false);
                if (tf_select != null) tf_select.setVisible(false);
                if (bt_select != null) bt_select.setVisible(false);
                if (subcategori != null) subcategori.setVisible(false);
                if (lblMainCategory != null) lblMainCategory.setVisible(false);
                
                showAdminView();
                
            }
        });

        row1Right.add(lblAdminPage);

        // 고객 이름 표시 라벨 (로그아웃 왼쪽)
        lblCustomerName = new JLabel("");
        lblCustomerName.setFont(new Font("맑은 고딕", Font.BOLD, 13));
        lblCustomerName.setForeground(new Color(0, 0, 0));
        lblCustomerName.setBorder(new EmptyBorder(0, 0, 0, 0));
        lblCustomerName.setVisible(false);

        row1Right.add(lblCustomerName);

        // 로그인 / 로그아웃
        lblLoginState = new JLabel("로그인");
        lblLoginState.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        lblLoginState.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                if (lblLoginState.getText().equals("로그아웃")) {

                    int choice = JOptionPane.showConfirmDialog(
                        ShopingMallView.this,
                        "로그아웃 하시겠습니까?",
                        "로그아웃",
                        JOptionPane.YES_NO_OPTION
                    );

                    if (choice == JOptionPane.YES_OPTION) {

                        lblLoginState.setText("로그인");
                        loginShopno = 0;
                        lblAdminPage.setVisible(false);

                        // 고객 이름 초기화
                        lblCustomerName.setText("");
                        lblCustomerName.setVisible(false);

                        if (head_3 != null) head_3.setVisible(true);
                        if (categoripanel != null) categoripanel.setVisible(true);
                        if (tf_select != null) tf_select.setVisible(true);
                        if (bt_select != null) bt_select.setVisible(true);

                        if (subcategori != null) subcategori.setVisible(true);
                        if (lblMainCategory != null) lblMainCategory.setVisible(true);

                        if (centerPanel != null) {
                            centerPanel.removeAll();
                            showPage();
                            centerPanel.revalidate();
                            centerPanel.repaint();
                        }

                        JOptionPane.showMessageDialog(
                            ShopingMallView.this,
                            "로그아웃 되었습니다."
                        );
                    }

                } else {

                    // 로그인 화면 생성
                    LoginView lvObj = new LoginView(conn, ShopingMallView.this);

                    JFrame loginFrame = new JFrame("로그인");
                    loginFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                    loginFrame.setSize(450, 300);
                    loginFrame.setLocationRelativeTo(null);

                    loginFrame.setContentPane(lvObj.makeLoginView());
                    loginFrame.setVisible(true);
                }
            }
        });

        row1Right.add(lblLoginState);

     // 마이페이지
        JLabel lblMyPage = new JLabel(" 마이페이지");
        lblMyPage.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        lblMyPage.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                // 로그인 여부 확인
                if (loginShopno == 0) {
                    JOptionPane.showMessageDialog(
                        ShopingMallView.this,
                        "로그인 후 이용해주세요."
                    );
                    return;
                }

             // 카테고리 및 서브 카테고리 숨기기
                if (categoripanel != null) categoripanel.setVisible(false);
                if (head_3 != null) head_3.setVisible(false);
                // 기존 중앙 화면 제거
                centerPanel.removeAll();
                centerPanel.setLayout(new BorderLayout());

                // 마이페이지 표시
                MyPageView myPage = new MyPageView(
                    conn,
                    loginShopno,
                    ShopingMallView.this
                );

                centerPanel.add(myPage, BorderLayout.CENTER);

                centerPanel.revalidate();
                centerPanel.repaint();
            }
        });

        row1Right.add(lblMyPage);

        // 장바구니
        JLabel lblCart = new JLabel(" 장바구니");
        lblCart.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        lblCart.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                if (loginShopno == 0) {
                    JOptionPane.showMessageDialog(
                        ShopingMallView.this,
                        "로그인 후 이용해주세요."
                    );
                    return;
                }

                JFrame cartFrame = new JFrame("장바구니");
                CartView1 cartView = new CartView1(conn, loginShopno);

                cartFrame.getContentPane().add(cartView.makeCartView());
                cartFrame.setSize(1250, 500);
                cartFrame.setLocationRelativeTo(ShopingMallView.this);
                cartFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                cartFrame.setVisible(true);
            }
        });

        row1Right.add(lblCart);

        row1.add(row1Right, BorderLayout.EAST);

        // [2행] 카테고리 바 영역
        categoripanel = new JPanel();
        categoripanel.setBackground(Color.WHITE);
        categoripanel.setBorder(new EmptyBorder(0, 10, 5, 10));
        categoripanel.setLayout(new BorderLayout(0, 0));
        head.add(categoripanel, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setOpaque(true);
        categoripanel.add(panel, BorderLayout.NORTH);
        panel.setLayout(new BorderLayout(0, 0));

        JPanel panel_1 = new JPanel();
        panel_1.setBackground(Color.WHITE);
        panel_1.setOpaque(true);
        panel.add(panel_1, BorderLayout.WEST);

        JLabel lblCategoryTitle = new JLabel("카테고리");
        panel_1.add(lblCategoryTitle);

        cbCategory = new JComboBox<String>();
        panel_1.add(cbCategory);

        cbCategory.addItem("전체");
        cbCategory.addItem("아날로그");
        cbCategory.addItem("디지털");

        cbCategory.addActionListener(e -> {
            selectedSubCategory = "전체";
            currentPage = 1;
            updateSubcategoryButtons();
            showPage();
        });

        JPanel panel_2 = new JPanel();
        categoripanel.add(panel_2, BorderLayout.CENTER);
        panel_2.setLayout(new BorderLayout(0, 0));
        panel_2.setBackground(Color.WHITE);

        lblMainCategory = new JLabel("전체", SwingConstants.CENTER);
        lblMainCategory.setFont(new Font("맑은 고딕", Font.PLAIN, 24));
        lblMainCategory.setPreferredSize(new Dimension(1000, 45));
        panel_2.add(lblMainCategory, BorderLayout.NORTH);

        subcategori = new JPanel();
        subcategori.setBackground(Color.WHITE);
        subcategori.setOpaque(true);
        subcategori.setBorder(new EmptyBorder(5, 0, 5, 0));
        panel_2.add(subcategori, BorderLayout.CENTER);

        updateSubcategoryButtons();

        // 상하단 구분 회색 바
        head_3 = new JPanel();
        head_3.setBackground(Color.LIGHT_GRAY);
        head_3.setPreferredSize(new Dimension(1000, 3));
        head.add(head_3, BorderLayout.SOUTH);

        // 2. CENTER (중앙 컨텐츠 영역)
        JPanel center = new JPanel();
        center.setBackground(Color.WHITE);
        center.setOpaque(true);
        p_main.add(center, BorderLayout.CENTER);
        center.setLayout(new BorderLayout(0, 0));
        center.setBorder(new EmptyBorder(20, 10, 20, 10));
        centerPanel = center;

        // 초기 상품 목록 로드
        loadProductsFromDB();

        // 3. SOUTH (하단 푸터 영역)
        JPanel foot = new JPanel();
        foot.setBackground(new Color(0, 0, 51));
        foot.setPreferredSize(new Dimension(1000, 150));
        p_main.add(foot, BorderLayout.SOUTH);
        foot.setLayout(new GridLayout(1, 3, 0, 0));

        JPanel foot_1 = new JPanel();
        foot_1.setOpaque(false);
        foot.add(foot_1);
        foot_1.setLayout(new GridLayout(3, 1, 0, 0));

        JLabel f1_title = new JLabel("  고객센터");
        f1_title.setForeground(Color.WHITE);
        JLabel f1_content1 = new JLabel("  온라인 똑딱똑딱        1515-1515");
        f1_content1.setForeground(Color.WHITE);
        JLabel f1_content2 = new JLabel("  똑딱똑딱 매장              1515-1516");
        f1_content2.setForeground(Color.WHITE);
        foot_1.add(f1_title);
        foot_1.add(f1_content1);
        foot_1.add(f1_content2);

        JPanel foot_2 = new JPanel();
        foot_2.setOpaque(false);
        foot.add(foot_2);
        foot_2.setLayout(new GridLayout(4, 1, 0, 0));

        JLabel f2_title = new JLabel("  멤버십");
        f2_title.setForeground(Color.WHITE);
        JLabel f2_c1 = new JLabel("  멤버십소개");
        f2_c1.setForeground(Color.WHITE);
        JLabel f2_c2 = new JLabel("  포인트적립/사용내역");
        f2_c2.setForeground(Color.WHITE);
        JLabel f2_c3 = new JLabel("  멤버십패밀리");
        f2_c3.setForeground(Color.WHITE);
        foot_2.add(f2_title);
        foot_2.add(f2_c1);
        foot_2.add(f2_c2);
        foot_2.add(f2_c3);

        JPanel foot_3_panel = new JPanel();
        foot_3_panel.setOpaque(false);
        foot.add(foot_3_panel);
        foot_3_panel.setLayout(new GridLayout(6, 1, 0, 0));

        JLabel f3_title = new JLabel("  회사소개");
        f3_title.setForeground(Color.WHITE);
        JLabel f3_c1 = new JLabel("  기업 소개");
        f3_c1.setForeground(Color.WHITE);
        JLabel f3_c2 = new JLabel("  똑딱똑딱 시계 전문몰");
        f3_c2.setForeground(Color.WHITE);
        JLabel f3_c3 = new JLabel("  경영이념");
        f3_c3.setForeground(Color.WHITE);
        JLabel f3_c4 = new JLabel("  인재채용");
        f3_c4.setForeground(Color.WHITE);
        JLabel f3_c5 = new JLabel("  가맹문의");
        f3_c5.setForeground(Color.WHITE);
        foot_3_panel.add(f3_title);
        foot_3_panel.add(f3_c1);
        foot_3_panel.add(f3_c2);
        foot_3_panel.add(f3_c3);
        foot_3_panel.add(f3_c4);
        foot_3_panel.add(f3_c5);

        // p_main 전체를 스크롤 영역에 넣기
        JScrollPane scrollPane = new JScrollPane(p_main);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        setContentPane(scrollPane);

        setSize(1100, 800);
        setLocationRelativeTo(null);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(300);
        setVisible(true);
    }

    // DB에서 상품 정보를 읽어 ArrayList에 저장
    public void loadProductsFromDB() {

        String sql = "SELECT * FROM product";

        ArrayList<Product> newProductList = new ArrayList<Product>();

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int productId = rs.getInt("pid");
                String productName = rs.getString("pname");
                int productPrice = rs.getInt("price");
                String imageUrl = rs.getString("url");
                String productCategory = rs.getString("category");
                String productSubCategory = rs.getString("subcate");

                newProductList.add(
                    new Product(
                        productId,
                        productName,
                        productPrice,
                        imageUrl,
                        productCategory,
                        productSubCategory
                    )
                );
            }

            // 조회 성공 후 기존 목록 교체
            productList.clear();
            productList.addAll(newProductList);

            System.out.println("전체 상품 수: " + productList.size());

            currentPage = 1;

            // 현재 화면이 쇼핑몰 메인일 때만 화면 갱신
            if (centerPanel != null && centerPanel.getParent() != null) {
                showPage();
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                this,
                "상품을 불러오지 못했습니다: " + e.getMessage()
            );
        }
    }

    // DB 카테고리 값이 Analog/Digital 또는 한글이어도 필터링
    public boolean isSameCategory(String selectedCategory, String dbCategory) {
        if (selectedCategory == null || dbCategory == null) {
            return false;
        }

        String selected = selectedCategory.trim();
        String category = dbCategory.trim();

        if ("전체".equals(selected)) {
            return true;
        }

        if ("아날로그".equals(selected) || "Analog".equalsIgnoreCase(selected)) {
            return "Analog".equalsIgnoreCase(category) || "아날로그".equals(category);
        }

        if ("디지털".equals(selected) || "Digital".equalsIgnoreCase(selected)) {
            return "Digital".equalsIgnoreCase(category) || "디지털".equals(category);
        }

        return selected.equalsIgnoreCase(category);
    }

    // 이미지 캐시
    public ImageIcon getProductImage(String imageUrl) {
        if (imageUrl == null || imageUrl.trim().length() == 0) {
            return null;
        }

        String key = imageUrl.trim();

        if (imageCache.containsKey(key)) {
            return imageCache.get(key);
        }

        ImageIcon originalIcon = new ImageIcon(key);

        if (originalIcon.getIconWidth() == -1) {
            System.out.println("이미지 없음: " + key);
            return null;
        }

        Image image = originalIcon.getImage().getScaledInstance(
            110, 110, Image.SCALE_SMOOTH
        );

        ImageIcon resizedIcon = new ImageIcon(image);
        imageCache.put(key, resizedIcon);
        return resizedIcon;
    }

    // 상품 하나의 화면 생성
    public JPanel createProductPanel(Product p) {
        JPanel product = new JPanel();
        product.setBackground(Color.WHITE);
        product.setOpaque(true);
        product.setLayout(new BorderLayout(0, 5));

        ImageIcon icon = getProductImage(p.url);
        JLabel imageLabel;

        if (icon == null) {
            imageLabel = new JLabel("이미지 없음");
        } else {
            imageLabel = new JLabel(icon);
        }

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(110, 110));

        // 이미지 클릭 시 상품 상세 화면을 중앙에 표시
        imageLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        imageLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                // 현재 상품 목록 상태 저장
                int savedPage = currentPage;

                // 상세페이지 생성
                shopingMall.Product detailView =
                        new shopingMall.Product(p.pid, loginShopno, () -> {

                    // 뒤로가기 클릭 시 기존 상품 목록 복구
                    showPage();

                    // 기존 페이지 위치 복구
                    currentPage = savedPage;
                    showPage();
                });

                // 기존 상품 목록 제거
                centerPanel.removeAll();

                // 상세페이지 패널만 추가
                centerPanel.setLayout(new BorderLayout());
                centerPanel.add(detailView.getMainPanel(), BorderLayout.CENTER);

                centerPanel.revalidate();
                centerPanel.repaint();

                // 상세페이지 JFrame은 화면에 띄우지 않음
                detailView.dispose();
            }
        });
        product.add(imageLabel, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.setOpaque(true);
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.setPreferredSize(new Dimension(150, 145));
        bottom.setMinimumSize(new Dimension(150, 145));

        JButton bt_add = new JButton("담기");
        bt_add.setAlignmentX(Component.CENTER_ALIGNMENT);
        bt_add.setPreferredSize(new Dimension(110, 25));
        bt_add.setMaximumSize(new Dimension(110, 25));

        // 장바구니 담기
        bt_add.addActionListener(e -> {
            if (loginShopno == 0) {
                JOptionPane.showMessageDialog(this, "로그인 후 이용해주세요.");
                return;
            }

            try {
                CartView1.addToCart(conn, loginShopno, p.pid);
                JOptionPane.showMessageDialog(this, p.pname + " 상품을 장바구니에 담았습니다.");
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                    "장바구니 담기 실패: " + ex.getMessage());
            }
        });

        bottom.add(bt_add);
        bottom.add(Box.createVerticalStrut(2));

        JPanel namePricePanel = new JPanel();
        namePricePanel.setLayout(new BoxLayout(namePricePanel, BoxLayout.Y_AXIS));
        namePricePanel.setBackground(Color.WHITE);
        namePricePanel.setOpaque(true);
        namePricePanel.setPreferredSize(new Dimension(150, 100));
        namePricePanel.setMaximumSize(new Dimension(150, 100));

        JLabel priceLabel = new JLabel(p.price + "원", JLabel.CENTER);
        priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        priceLabel.setPreferredSize(new Dimension(150, 22));
        priceLabel.setMaximumSize(new Dimension(150, 22));

        JLabel nameLabel = new JLabel(
            "<html><div style='width:145px; text-align:center; white-space:normal;'>"
                + escapeHtml(p.pname) + "</div></html>",
            JLabel.CENTER
        );
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameLabel.setPreferredSize(new Dimension(150, 75));
        nameLabel.setMaximumSize(new Dimension(150, 75));

        namePricePanel.add(priceLabel);
        namePricePanel.add(nameLabel);
        bottom.add(namePricePanel);

        product.add(bottom, BorderLayout.SOUTH);
        return product;
    }

    public String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");
    }

    // 로고 클릭 시 쇼핑몰 첫 화면으로 이동
    public void goHome() {
        if (lblLoginState != null && "로그아웃".equals(lblLoginState.getText())) {
            if (head_3 != null) head_3.setVisible(true);
            if (categoripanel != null) categoripanel.setVisible(true);
            if (tf_select != null) tf_select.setVisible(true);
            if (bt_select != null) bt_select.setVisible(true);
            if (subcategori != null) subcategori.setVisible(true);
            if (lblMainCategory != null) lblMainCategory.setVisible(true);
        }

        if (tf_select != null) {tf_select.setText("");}
        searchKeyword = "";
        selectedSubCategory = "전체";
        currentPage = 1;

        if (cbCategory != null) {cbCategory.setSelectedItem("전체");}
        loadProductsFromDB();
        updateSubcategoryButtons();
        showPage();
    }

    // 상품명 검색
    public void searchProducts() {
        searchKeyword = tf_select.getText().trim();
        currentPage = 1;
        showPage();
    }

    // 상품의 하위 카테고리 반환
    public String getProductType(Product p) {
        return p.subcate;
    }

    // 대분류 선택에 따라 하위 카테고리 표시
    public void updateSubcategoryButtons() {
        if (subcategori == null || cbCategory == null) {
            return;
        }

        subcategori.removeAll();

        String selectedCategory = (String) cbCategory.getSelectedItem();
        String[] subcategories;

        if ("아날로그".equals(selectedCategory)) {
            subcategories = new String[] {"전체", "손목시계", "탁상시계", "벽시계"};
        } else if ("디지털".equals(selectedCategory)) {
            subcategories = new String[] {"전체", "스마트워치", "탁상시계", "벽시계",};
        } else {
            subcategories = new String[] {"전체", "손목시계", "탁상시계", "벽시계", "스마트워치"};
        }

        lblMainCategory.setText(selectedCategory);
        subcategori.setLayout(new GridLayout(1, subcategories.length, 5, 0));

        for (int i = 0; i < subcategories.length; i++) {
            String categoryName = subcategories[i];
            JLabel label = new JLabel(categoryName, SwingConstants.CENTER);
            label.setFont(new Font("맑은 고딕", Font.PLAIN, 14));
            label.setOpaque(true);
            label.setBackground(Color.WHITE);
            label.setBorder(new EmptyBorder(8, 12, 8, 12));
            label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            if (categoryName.equals(selectedSubCategory)) {
                label.setFont(new Font("맑은 고딕", Font.BOLD, 14));
                label.setForeground(new Color(35, 90, 160));
            } else {
                label.setForeground(Color.DARK_GRAY);
            }

            label.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    selectedSubCategory = categoryName;
                    currentPage = 1;
                    updateSubcategoryButtons();
                    showPage();
                }
            });

            subcategori.add(label);
        }

        subcategori.revalidate();
        subcategori.repaint();
        lblMainCategory.revalidate();
        lblMainCategory.repaint();
    }

    // 현재 페이지 상품만 표시
    public void showPage() {
        centerPanel.removeAll();
        centerPanel.setLayout(new BorderLayout());

        panel_6 = new JPanel(new GridLayout(0, 4, 10, 10));
        panel_6.setBackground(Color.WHITE);
        panel_6.setOpaque(true);

        String selectedCategory = (String) cbCategory.getSelectedItem();
        ArrayList<Product> filteredList = new ArrayList<Product>();

        for (int i = 0; i < productList.size(); i++) {
            Product p = productList.get(i);

            boolean sameMainCategory = isSameCategory(selectedCategory, p.category);
            boolean sameSubCategory = "전체".equals(selectedSubCategory)
                    || selectedSubCategory.equals(getProductType(p));
            boolean containsSearchWord = searchKeyword.length() == 0
                    || (p.pname != null
                        && p.pname.toLowerCase().contains(searchKeyword.toLowerCase()));

            if (sameMainCategory && sameSubCategory && containsSearchWord) {
                filteredList.add(p);
            }
        }

        int totalPage = (int) Math.ceil((double) filteredList.size() / pageSize);
        if (totalPage == 0) {
            totalPage = 1;
        }

        if (currentPage > totalPage) {
            currentPage = totalPage;
        }
        if (currentPage < 1) {
            currentPage = 1;
        }

        int start = (currentPage - 1) * pageSize;
        int end = Math.min(start + pageSize, filteredList.size());

        for (int i = start; i < end; i++) {
            Product p = filteredList.get(i);
            panel_6.add(createProductPanel(p));
        }

        if (filteredList.size() == 0) {
            panel_6.add(new JLabel("등록된 상품이 없습니다.", JLabel.CENTER));
        }

        centerPanel.add(panel_6, BorderLayout.CENTER);

        JPanel pagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btPrev = new JButton("이전");
        JButton btNext = new JButton("다음");
        JLabel pageLabel = new JLabel(currentPage + " / " + totalPage);

        btPrev.setEnabled(currentPage > 1);
        btNext.setEnabled(currentPage < totalPage);

        btPrev.addActionListener(e -> {
            currentPage--;
            showPage();
        });

        btNext.addActionListener(e -> {
            currentPage++;
            showPage();
        });

        pagePanel.add(btPrev);
        pagePanel.add(pageLabel);
        pagePanel.add(btNext);

        centerPanel.add(pagePanel, BorderLayout.SOUTH);
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    public void showAdminView() {
        if (centerPanel != null) {
            centerPanel.removeAll();
            centerPanel.setLayout(new BorderLayout());

            try {
                if (subcategori != null) subcategori.setVisible(false);
                if (cbCategory != null) subcategori.setVisible(false);
                
                // 부모 쇼핑몰을 전달하면서 관리자 화면 생성
                ListView lv = new ListView(this);

                // 기존 상세 검색 패널을 삭제하지 않고 그대로 유지
                centerPanel.add(lv.p_main, BorderLayout.CENTER);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (SQLException e) {
                e.printStackTrace();
            }

            centerPanel.revalidate();
            centerPanel.repaint();
        }
    }

    class Product {
        int pid;
        String pname;
        int price;
        String url;
        String category;
        String subcate;

        public Product(int pid, String pname, int price, String url,
                       String category, String subcate) {
            this.pid = pid;
            this.pname = pname;
            this.price = price;
            this.url = url;
            this.category = category;
            this.subcate = subcate;
        }
    }

    public void setLoginStateToLogout(String name, boolean isAdmin) {

        // 기존 쇼핑몰 화면 복구
        showMallMainView();

        if (lblLoginState != null) {
            lblLoginState.setText("로그아웃");
        }

        if (isAdmin) {

            loginShopno = 0;

            lblAdminPage.setVisible(true);

            // 관리자는 고객 이름 표시하지 않음
            lblCustomerName.setText("");
            lblCustomerName.setVisible(false);

            if (head_3 != null) head_3.setVisible(false);
            if (categoripanel != null) categoripanel.setVisible(false);
            if (subcategori != null) subcategori.setVisible(false);
            if (lblMainCategory != null) lblMainCategory.setVisible(false);
            if (tf_select != null) tf_select.setVisible(false);
            if (bt_select != null) bt_select.setVisible(false);

            showAdminView();

        } else {

            // 고객 이름 표시
            lblCustomerName.setText(name + "님");
            lblCustomerName.setVisible(true);

            lblAdminPage.setVisible(false);

            JOptionPane.showMessageDialog(this, name + "님 환영합니다!");
        }

        revalidate();
        repaint();
    }
    
 // 기존 쇼핑몰 화면으로 복귀
    public void showMallMainView() {

        if (mallMainContent != null) {
            setContentPane(mallMainContent);

            mallMainContent = null;

            revalidate();
            repaint();
        }
    }
    

    public void showAdminCenterPanel(JPanel panel) {
        centerPanel.removeAll();

        if (panel.getParent() != null) {
            panel.getParent().remove(panel);
        }

        centerPanel.add(panel, BorderLayout.CENTER);
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    // 단독 테스트 실행
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    

                    ShopingMallView frame = new ShopingMallView();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "프로그램 실행 실패: " + e.getMessage(),
                            "오류", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
