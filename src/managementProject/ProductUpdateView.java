
package managementProject;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.io.File;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JToggleButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ProductUpdateView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_3;
    private JTextField textField_4;

    private ProductView parentPV;

    // 이미지 미리보기
    private JLabel lblNewLabel_8;

    private JPopupMenu popupMenu;

    // DB 연결
    private Connection conn;

    // 콤보박스
    private JComboBox<String> choice_1; // 카테고리
    private JComboBox<String> choice;   // 판매 상황
    private JComboBox<String> choice_2; // 하위 카테고리

    private JButton btnNewButton_1;

    // DB에 저장된 기존 상품 정보
    private String dbpname = "";
    private String dbdetail = "";
    private String dbstate = "";
    private String dburl = "";
    private String dbcate = "";
    private String dbsubcate = "";

    private int dbprice;
    private int dbstock;

    private int basePid;

    private final Font normalFont =
            new Font("맑은 고딕", Font.PLAIN, 14);

    private final Font titleFont =
            new Font("맑은 고딕", Font.BOLD, 16);

    /**
     * 실행
     */
    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    ProductUpdateView frame =
                            new ProductUpdateView(null);

                    frame.setVisible(true);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * 기본 생성자
     */
    public ProductUpdateView() {
        this(null);
    }

    /**
     * 부모 ProductView를 전달받는 생성자
     */
    public ProductUpdateView(ProductView parent) {

        this.parentPV = parent;

        connectDB();

        setTitle("상품 수정");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setBounds(100, 100, 568, 437);

        setLocationRelativeTo(null);

        contentPane = new JPanel();

        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        setContentPane(contentPane);

        contentPane.setLayout(new BorderLayout(0, 0));

        // 제목
        JLabel lblTitle = new JLabel("상품 수정");

        lblTitle.setFont(titleFont);

        contentPane.add(lblTitle, BorderLayout.NORTH);

        // 상품 입력 패널
        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        contentPane.add(panel, BorderLayout.CENTER);

        panel.setLayout(new GridLayout(9, 2, 10, 10));

        // 상품명
        panel.add(createLabel("상품명"));

        textField = new JTextField();

        textField.setFont(normalFont);
        textField.setColumns(10);

        panel.add(textField);

        // 가격
        panel.add(createLabel("가격"));

        textField_1 = new JTextField();

        textField_1.setFont(normalFont);
        textField_1.setColumns(10);

        panel.add(textField_1);

        // 재고
        panel.add(createLabel("재고(최대:9999)"));

        textField_2 = new JTextField();

        textField_2.setFont(normalFont);
        textField_2.setColumns(10);

        panel.add(textField_2);

        // 상품 상세
        panel.add(createLabel("상품 상세"));

        textField_3 = new JTextField();

        textField_3.setFont(normalFont);
        textField_3.setColumns(10);

        panel.add(textField_3);

        // 판매 상황
        panel.add(createLabel("판매 상황"));

        choice = new JComboBox<String>();

        choice.addItem("판매중");
        choice.addItem("판매종료");

        choice.setFont(normalFont);

        panel.add(choice);

        // 카테고리
        panel.add(createLabel("카테고리"));

        choice_1 = new JComboBox<String>();

        choice_1.addItem("아날로그");
        choice_1.addItem("디지털");

        choice_1.setFont(normalFont);

        panel.add(choice_1);

        // 하위 카테고리
        panel.add(createLabel("하위 카테고리"));

        choice_2 = new JComboBox<String>();

        choice_2.setFont(normalFont);

        panel.add(choice_2);

        // 카테고리 변경 이벤트
        choice_1.addItemListener(e -> {

            if (e.getStateChange() == ItemEvent.SELECTED) {

                setSubCate(choice_1, choice_2);
            }
        });

        // 이미지 경로
        panel.add(createLabel("경로"));

        textField_4 = new JTextField();

        textField_4.setFont(normalFont);
        textField_4.setColumns(10);

        panel.add(textField_4);

        // 이미지 버튼을 넣을 패널
        JPanel panel_2 = new JPanel();

        panel_2.setBackground(Color.WHITE);

        panel.add(panel_2);

        // 이미지 버튼 패널
        JPanel panel_3 = new JPanel();

        panel_3.setBackground(Color.WHITE);

        panel_3.setLayout(new FlowLayout(FlowLayout.RIGHT));

        panel.add(panel_3);

        // 이미지 미리보기 토글 버튼
        JToggleButton tglbtnNewToggleButton =
                new JToggleButton("이미지");

        tglbtnNewToggleButton.setFont(normalFont);

        panel_3.add(tglbtnNewToggleButton);

        // 이미지 팝업
        popupMenu = new JPopupMenu();

        JPanel panel_4 = new JPanel();

        panel_4.setBackground(Color.WHITE);

        panel_4.setPreferredSize(new Dimension(400, 400));

        popupMenu.add(panel_4);

        lblNewLabel_8 = new JLabel("");

        lblNewLabel_8.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        panel_4.add(lblNewLabel_8);

        // 이미지 버튼 이벤트
        tglbtnNewToggleButton.addActionListener(e -> {

            if (tglbtnNewToggleButton.isSelected()) {

                showImagePreview();

                popupMenu.show(
                        tglbtnNewToggleButton,
                        0,
                        tglbtnNewToggleButton.getHeight()
                );

            } else {

                popupMenu.setVisible(false);
            }
        });

        // 하단 버튼 패널
        JPanel panel_1 = new JPanel();

        panel_1.setBackground(Color.WHITE);

        panel_1.setLayout(
                new FlowLayout(FlowLayout.RIGHT)
        );

        contentPane.add(panel_1, BorderLayout.SOUTH);

        // 취소 버튼
        JButton btnNewButton = new JButton("취소");

        btnNewButton.setFont(normalFont);

        panel_1.add(btnNewButton);

        btnNewButton.addActionListener(e -> {

            popupMenu.setVisible(false);

            closeDB();

            dispose();
        });

        // 수정 버튼
        btnNewButton_1 = new JButton("수정");

        btnNewButton_1.setFont(normalFont);

        panel_1.add(btnNewButton_1);

        btnNewButton_1.addActionListener(this);

    }

    /**
     * JLabel 생성
     */
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(normalFont);

        return label;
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

            conn = DriverManager.getConnection(
                    url,
                    user,
                    pwd
            );

        } catch (ClassNotFoundException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Oracle JDBC 드라이버를 찾을 수 없습니다.",
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "DB 연결 실패: " + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    /**
     * 상품 번호 전달
     */
    public void getPid(int num) {

        this.basePid = num;

        getBaseDbData();
    }

    /**
     * 버튼 이벤트
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == btnNewButton_1) {

            popupMenu.setVisible(false);

            updateDB();
        }
    }

    /**
     * 기존 상품 정보 조회
     */
    public void getBaseDbData() {

        if (conn == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "DB 연결이 되어 있지 않습니다.",
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String sql = "SELECT * FROM product WHERE pid = ?";

        try (
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, basePid);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    dbpname = rs.getString("pname");
                    dbprice = rs.getInt("price");
                    dbstock = rs.getInt("stock");

                    dbdetail = rs.getString("detail");
                    dbstate = rs.getString("state");
                    dburl = rs.getString("url");

                    dbcate = rs.getString("category");
                    dbsubcate = rs.getString("subcate");

                    // 상품명
                    textField.setText(dbpname);

                    // 가격
                    textField_1.setText(
                            rs.wasNull() ? "" : String.valueOf(dbprice)
                    );

                    // 재고
                    textField_2.setText(
                            String.valueOf(dbstock)
                    );

                    // 상품 상세
                    textField_3.setText(dbdetail);

                    // 판매 상황
                    choice.setSelectedItem(dbstate);

                    // 이미지 경로
                    textField_4.setText(dburl);

                    // 카테고리
                    choice_1.setSelectedItem(dbcate);

                    // 하위 카테고리 갱신
                    setSubCate(choice_1, choice_2);

                    // 기존 하위 카테고리 선택
                    choice_2.setSelectedItem(dbsubcate);

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "해당 상품을 찾을 수 없습니다.",
                            "조회 실패",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "상품 조회 중 오류 발생: " + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    /**
     * 상품 수정
     */
    public void updateDB() {

        String pname = textField.getText().trim();

        String price = textField_1.getText().trim();

        String stock = textField_2.getText().trim();

        String detail = textField_3.getText().trim();

        String state = String.valueOf(
                choice.getSelectedItem()
        );

        String url = textField_4.getText().trim();

        String cate = String.valueOf(
                choice_1.getSelectedItem()
        );

        String subcate = String.valueOf(
                choice_2.getSelectedItem()
        );

        // 상품명 검사
        if (pname.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "상품명은 비어 있을 수 없습니다.",
                    "입력 오류",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // 가격 검사
        Integer priceValue = null;

        if (!price.isEmpty()) {

            try {

                priceValue = Integer.parseInt(price);

                if (priceValue < 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "가격에는 0 이상의 숫자만 입력해주세요.",
                        "입력 오류",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        // 재고 검사
        Integer stockValue = null;

        if (!stock.isEmpty()) {

            try {

                stockValue = Integer.parseInt(stock);

                if (stockValue < 0 || stockValue > 9999) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "재고는 0~9999 사이의 숫자만 입력해주세요.",
                        "입력 오류",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }
        }

        if (conn == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "DB 연결이 되어 있지 않습니다.",
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String sql =
                "UPDATE product SET "
                + "pname=?, price=?, stock=?, detail=?, "
                + "state=?, url=?, category=?, subcate=? "
                + "WHERE pid=?";

        try (
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, pname);

            if (priceValue != null) {

                ps.setInt(2, priceValue);

            } else {

                ps.setNull(2, java.sql.Types.INTEGER);
            }

            if (stockValue != null) {

                ps.setInt(3, stockValue);

            } else {

                ps.setNull(3, java.sql.Types.INTEGER);
            }

            ps.setString(4, detail);
            ps.setString(5, state);
            ps.setString(6, url);
            ps.setString(7, cate);
            ps.setString(8, subcate);

            ps.setInt(9, basePid);

            int count = ps.executeUpdate();

            if (count > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "데이터 수정 성공!"
                );

                // 부모 상품 목록 갱신
                if (parentPV != null) {

                    parentPV.getSelect();
                }

                closeDB();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "데이터 수정 실패",
                        "수정 실패",
                        JOptionPane.WARNING_MESSAGE
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "상품 수정 중 DB 오류 발생: " + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    /**
     * 이미지 미리보기
     */
    private void showImagePreview() {

        String imagePath = textField_4.getText().trim();

        if (imagePath.isEmpty()) {

            lblNewLabel_8.setIcon(null);
            lblNewLabel_8.setText("이미지 경로를 입력해주세요.");

            return;
        }

        // 기존 경로 형식 유지
        File imageFile = new File("./" + imagePath);

        if (!imageFile.exists()) {

            lblNewLabel_8.setIcon(null);
            lblNewLabel_8.setText("이미지를 찾을 수 없습니다.");

            return;
        }

        ImageIcon originalIcon = new ImageIcon(
                imageFile.getPath()
        );

        if (originalIcon.getIconWidth() <= 0) {

            lblNewLabel_8.setIcon(null);
            lblNewLabel_8.setText("이미지를 불러올 수 없습니다.");

            return;
        }

        // 미리보기 크기에 맞게 이미지 축소
        int width = originalIcon.getIconWidth();
        int height = originalIcon.getIconHeight();

        double ratio = Math.min(
                380.0 / width,
                380.0 / height
        );

        int newWidth = Math.max(1, (int)(width * ratio));
        int newHeight = Math.max(1, (int)(height * ratio));

        java.awt.Image image = originalIcon.getImage()
                .getScaledInstance(
                        newWidth,
                        newHeight,
                        java.awt.Image.SCALE_SMOOTH
                );

        lblNewLabel_8.setText("");

        lblNewLabel_8.setIcon(
                new ImageIcon(image)
        );

        lblNewLabel_8.setPreferredSize(
                new Dimension(400, 400)
        );
    }

    /**
     * 하위 카테고리 변경
     */
    public void setSubCate(
            JComboBox<String> cho1,
            JComboBox<String> cho2
    ) {

        if (cho1 == null || cho2 == null) {
            return;
        }

        String state = String.valueOf(
                cho1.getSelectedItem()
        );

        // 기존 하위 카테고리 제거
        cho2.removeAllItems();

        if (state.equals("아날로그")) {

            cho2.addItem("");
            cho2.addItem("손목시계");
            cho2.addItem("탁상시계");
            cho2.addItem("벽시계");

        } else if (state.equals("디지털")) {

            cho2.addItem("");
            cho2.addItem("스마트워치");
            cho2.addItem("탁상시계");
            cho2.addItem("벽시계");
        }
    }

    /**
     * DB 연결 종료
     */
    private void closeDB() {

        if (conn != null) {

            try {

                if (!conn.isClosed()) {
                    conn.close();
                }

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }
}
