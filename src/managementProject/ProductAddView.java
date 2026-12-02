
package managementProject;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ProductAddView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private JTextField textField;   // 상품명
    private JTextField textField_1; // 가격
    private JTextField textField_2; // 재고
    private JTextField textField_3; // 상품 상세
    private JTextField textField_4; // 경로

    private ProductView parentPV;

    // DB 연결
    private Connection conn;

    // 콤보박스
    private JComboBox<String> choice;   // 판매 상황
    private JComboBox<String> choice_1; // 카테고리
    private JComboBox<String> choice_2; // 하위 카테고리

    private JButton btnNewButton;   // 취소
    private JButton btnNewButton_1; // 추가

    // 폰트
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

                    ProductAddView frame = new ProductAddView(null);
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
    public ProductAddView() {
        this(null);
    }

    /**
     * 부모 ProductView를 전달받는 생성자
     */
    public ProductAddView(ProductView parent) {

        this.parentPV = parent;

        connectDB();

        setTitle("상품 추가");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setBounds(100, 100, 568, 437);

        setLocationRelativeTo(null);

        contentPane = new JPanel();

        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        setContentPane(contentPane);

        contentPane.setLayout(new BorderLayout(0, 0));

        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        contentPane.add(panel, BorderLayout.CENTER);

        panel.setLayout(new BorderLayout(0, 0));

        // 제목
        JLabel lblTitle = new JLabel("상품 추가");

        lblTitle.setFont(titleFont);
        lblTitle.setHorizontalAlignment(SwingConstants.LEFT);

        panel.add(lblTitle, BorderLayout.NORTH);

        // 입력 패널
        JPanel panel_1 = new JPanel();

        panel_1.setBackground(Color.WHITE);

        panel.add(panel_1, BorderLayout.CENTER);

        panel_1.setLayout(new GridLayout(8, 2, 10, 10));

        // 상품명
        panel_1.add(createLabel("상품명"));

        textField = new JTextField();

        textField.setFont(normalFont);
        textField.setColumns(10);

        panel_1.add(textField);

        // 가격
        panel_1.add(createLabel("가격"));

        textField_1 = new JTextField();

        textField_1.setFont(normalFont);
        textField_1.setColumns(10);

        panel_1.add(textField_1);

        // 재고
        panel_1.add(createLabel("재고(최대:9999)"));

        textField_2 = new JTextField();

        textField_2.setFont(normalFont);
        textField_2.setColumns(10);

        panel_1.add(textField_2);

        // 상품 상세
        panel_1.add(createLabel("상품 상세"));

        textField_3 = new JTextField();

        textField_3.setFont(normalFont);
        textField_3.setColumns(10);

        panel_1.add(textField_3);

        // 판매 상황
        panel_1.add(createLabel("판매 상황"));

        choice = new JComboBox<String>();

        choice.addItem("판매중");
        choice.addItem("판매종료");

        choice.setFont(normalFont);

        panel_1.add(choice);

        // 카테고리
        panel_1.add(createLabel("카테고리"));

        choice_1 = new JComboBox<String>();

        choice_1.addItem("아날로그");
        choice_1.addItem("디지털");

        choice_1.setFont(normalFont);

        // 카테고리 변경 시 하위 카테고리 변경
        choice_1.addItemListener(e -> {

            if (e.getStateChange() == ItemEvent.SELECTED) {

                setSubCate(choice_1, choice_2);
            }
        });

        panel_1.add(choice_1);

        // 하위 카테고리
        panel_1.add(createLabel("하위 카테고리"));

        choice_2 = new JComboBox<String>();

        choice_2.setFont(normalFont);

        panel_1.add(choice_2);

        // 이미지 경로
        panel_1.add(createLabel("경로"));

        textField_4 = new JTextField();

        textField_4.setFont(normalFont);
        textField_4.setColumns(10);

        panel_1.add(textField_4);

        // 하단 버튼 패널
        JPanel panel_2 = new JPanel();

        panel_2.setBackground(Color.WHITE);

        panel.add(panel_2, BorderLayout.SOUTH);

        // 취소 버튼
        btnNewButton = new JButton("취소");

        btnNewButton.setFont(normalFont);

        panel_2.add(btnNewButton);

        btnNewButton.addActionListener(this);

        // 추가 버튼
        btnNewButton_1 = new JButton("추가");

        btnNewButton_1.setFont(normalFont);

        panel_2.add(btnNewButton_1);

        btnNewButton_1.addActionListener(this);

        // 초기 하위 카테고리 설정
        setSubCate(choice_1, choice_2);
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

            conn = DriverManager.getConnection(url, user, pwd);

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
     * DB에 상품 추가
     */
    public void addDataInDB() {

        String pname = textField.getText().trim();
        String price = textField_1.getText().trim();
        String stock = textField_2.getText().trim();
        String detail = textField_3.getText().trim();

        String state = String.valueOf(choice.getSelectedItem());

        String url = textField_4.getText().trim();

        String cate = String.valueOf(choice_1.getSelectedItem());

        String subcate = String.valueOf(choice_2.getSelectedItem());

        // 상품명 검사
        if (pname.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "상품 이름은 비어있을 수 없습니다.",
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

        // DB 연결 확인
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
        "INSERT INTO product "
        + "VALUES (p_id.nextval, ?, ?, ?, ?, ?, ?, ?, ?)";

try (PreparedStatement ps = conn.prepareStatement(sql)) {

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

    int count = ps.executeUpdate();

    if (count > 0) {

        JOptionPane.showMessageDialog(
                this,
                "상품이 성공적으로 추가되었습니다."
        );

        // 현재 관리자 상품목록 다시 조회
        if (parentPV != null) {
            parentPV.refreshShopingMall();
        }

        closeDB();
        dispose();

    } else {
        JOptionPane.showMessageDialog(
                this,
                "상품 추가에 실패했습니다."
        );
    }

} catch (SQLException e) {

    JOptionPane.showMessageDialog(
            this,
            "상품 추가 중 DB 오류가 발생했습니다.\n" + e.getMessage(),
            "DB 오류",
            JOptionPane.ERROR_MESSAGE
    );

    e.printStackTrace();
}

    }

    /**
     * 버튼 이벤트
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == btnNewButton) {

            // 취소
            closeDB();

            dispose();

        } else if (obj == btnNewButton_1) {

            // 추가
            addDataInDB();
        }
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

        String state = String.valueOf(cho1.getSelectedItem());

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
