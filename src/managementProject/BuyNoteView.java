
package managementProject;

import java.awt.EventQueue;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;

public class BuyNoteView extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField textField;

    // DB 연결
    private Connection conn;

    // 구매 번호
    private int Bid;

    // 폰트
    private Font koreanFont = new Font("맑은 고딕", Font.PLAIN, 14);

    /**
     * 프로그램 실행
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    BuyNoteView frame = new BuyNoteView();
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
    public BuyNoteView() {
        this(0);
    }

    /**
     * 구매 번호를 전달받는 생성자
     */
    public BuyNoteView(int num) {

        this.Bid = num;

        // DB 연결
        connectDB();

        // 프레임 설정
        setTitle("구매 비고");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 400, 340);
        setLocationRelativeTo(null);

        // 메인 패널
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // 상단 패널
        JPanel panel = new JPanel();
        FlowLayout flowLayout = (FlowLayout) panel.getLayout();
        flowLayout.setAlignment(FlowLayout.LEFT);
        contentPane.add(panel, BorderLayout.NORTH);

        JLabel lblNewLabel = new JLabel("비고");
        lblNewLabel.setFont(new Font("맑은 고딕", Font.BOLD, 14));
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(lblNewLabel);

        // 중앙 입력 패널
        JPanel panel_1 = new JPanel();
        contentPane.add(panel_1, BorderLayout.CENTER);
        panel_1.setLayout(new BorderLayout(0, 0));

        textField = new JTextField();
        textField.setFont(koreanFont);
        panel_1.add(textField, BorderLayout.CENTER);
        textField.setColumns(10);

        // 하단 버튼 패널
        JPanel panel_2 = new JPanel();
        FlowLayout flowLayout_1 = (FlowLayout) panel_2.getLayout();
        flowLayout_1.setAlignment(FlowLayout.RIGHT);
        contentPane.add(panel_2, BorderLayout.SOUTH);

        // 취소 버튼
        JButton btnCancel = new JButton("취소");
        btnCancel.setFont(koreanFont);

        btnCancel.addActionListener(e -> {
            closeDB();
            dispose();
        });

        panel_2.add(btnCancel);

        // 저장 버튼
        JButton btnSave = new JButton("저장");
        btnSave.setFont(koreanFont);

        btnSave.addActionListener(e -> {
            if (save()) {
                closeDB();
                dispose();
            }
        });

        panel_2.add(btnSave);

        // 기존 비고 내용 불러오기
        setBase();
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
            JOptionPane.showMessageDialog(this, "Oracle JDBC 드라이버를 찾을 수 없습니다.");
            e.printStackTrace();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "데이터베이스 연결에 실패했습니다.");
            e.printStackTrace();
        }
    }

    /**
     * 기존 비고 내용 조회
     */
    public void setBase() {

        if (conn == null) {
            return;
        }

        String sql = "SELECT note FROM buy WHERE bid = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, Bid);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    textField.setText(rs.getString("note"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "비고 내용을 불러오지 못했습니다.");
        }
    }

    /**
     * 비고 내용 저장
     */
    public boolean save() {

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "데이터베이스 연결을 확인해주세요.");
            return false;
        }

        String note = textField.getText();

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "저장하시겠습니까?",
                "저장 확인",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return false;
        }

        String sql = "UPDATE buy SET note = ? WHERE bid = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            if (note.isEmpty()) {
                ps.setNull(1, java.sql.Types.VARCHAR);
            } else {
                ps.setString(1, note);
            }

            ps.setInt(2, Bid);

            int result = ps.executeUpdate();

            if (result > 0) {
                JOptionPane.showMessageDialog(this, "비고가 저장되었습니다.");
                return true;
            } else {
                JOptionPane.showMessageDialog(this, "저장할 구매 내역을 찾을 수 없습니다.");
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "비고 저장에 실패했습니다.");
            return false;
        }
    }

    /**
     * DB 연결 종료
     */
    private void closeDB() {

        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
