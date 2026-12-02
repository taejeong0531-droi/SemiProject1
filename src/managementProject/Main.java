
package managementProject;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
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

public class Main extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel p_main;

    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_4;
    private JTextField textField_5;
    private JTextField textField_6;
    private JTextField textField_8;

    // Swing 콤보박스
    private JComboBox<String> choice;       // 성별
    private JComboBox<String> cho_yyyy;     // 생년월일 년도
    private JComboBox<String> cho_mm;       // 생년월일 월
    private JComboBox<String> cho_dd;       // 생년월일 일

    private ListView parentListView;

    // 한글 폰트
    private final Font normalFont =
            new Font("맑은 고딕", Font.PLAIN, 14);

    private final Font titleFont =
            new Font("맑은 고딕", Font.BOLD, 20);

    /**
     * 프로그램 실행
     */
    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    Main frame = new Main(null);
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
    public Main() {

        this(null);
    }

    /**
     * ListView에서 사용할 생성자
     */
    public Main(ListView parent) {

        this.parentListView = parent;

        setTitle("고객 정보 추가");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 480, 520);
        setLocationRelativeTo(null);

        // 메인 패널
        p_main = new JPanel();
        p_main.setBackground(Color.PINK);
        p_main.setBorder(new EmptyBorder(10, 10, 10, 10));

        setContentPane(p_main);
        p_main.setLayout(new BorderLayout(0, 0));

        // 제목
        JLabel lblNewLabel = new JLabel("정보 추가");
        lblNewLabel.setFont(titleFont);
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);

        p_main.add(lblNewLabel, BorderLayout.NORTH);

        // 하단 버튼 패널
        JPanel panel = new JPanel();
        panel.setBackground(Color.PINK);

        p_main.add(panel, BorderLayout.SOUTH);

        // 취소 버튼
        JButton btnCancel = new JButton("취소");
        btnCancel.setFont(normalFont);

        panel.add(btnCancel);

        btnCancel.addActionListener(e -> {
            dispose();
        });

        // 추가 버튼
        JButton btnInsert = new JButton("추가");
        btnInsert.setFont(normalFont);

        panel.add(btnInsert);

        // 입력 영역
        JPanel panel_1 = new JPanel();

        panel_1.setBackground(Color.PINK);

        p_main.add(panel_1, BorderLayout.CENTER);

        panel_1.setLayout(new GridLayout(9, 2, 0, 5));

        // ID
        panel_1.add(createLabel("id"));

        textField = new JTextField();
        textField.setFont(normalFont);

        panel_1.add(textField);

        // PW
        panel_1.add(createLabel("pw"));

        textField_1 = new JTextField();
        textField_1.setFont(normalFont);

        panel_1.add(textField_1);

        // 회원명
        panel_1.add(createLabel("회원명"));

        textField_2 = new JTextField();
        textField_2.setFont(normalFont);

        panel_1.add(textField_2);

        // 성별
        panel_1.add(createLabel("성별"));

        choice = new JComboBox<String>();

        choice.addItem("여");
        choice.addItem("남");

        setComboFont(choice);

        panel_1.add(choice);

        // 나이
        panel_1.add(createLabel("나이"));

        textField_4 = new JTextField();
        textField_4.setFont(normalFont);

        panel_1.add(textField_4);

        // 이메일
        panel_1.add(createLabel("이메일"));

        textField_5 = new JTextField();
        textField_5.setFont(normalFont);

        panel_1.add(textField_5);

        // 전화번호
        panel_1.add(createLabel("전화번호"));

        textField_6 = new JTextField();
        textField_6.setFont(normalFont);

        panel_1.add(textField_6);

        // 생년월일
        panel_1.add(createLabel("생년월일"));

        JPanel birthPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 2, 0)
        );

        birthPanel.setBackground(Color.PINK);

        // 년도
        cho_yyyy = new JComboBox<String>();

        SetYear(1900, 2026, cho_yyyy);

        setComboFont(cho_yyyy);

        birthPanel.add(cho_yyyy);

        // 월
        cho_mm = new JComboBox<String>();

        SetDay(1, 12, cho_mm);

        setComboFont(cho_mm);

        birthPanel.add(cho_mm);

        // 일
        cho_dd = new JComboBox<String>();

        SetDay(1, 31, cho_dd);

        setComboFont(cho_dd);

        birthPanel.add(cho_dd);

        panel_1.add(birthPanel);

        // 주소
        panel_1.add(createLabel("주소"));

        textField_8 = new JTextField();
        textField_8.setFont(normalFont);

        panel_1.add(textField_8);

        // 고객 정보 추가 이벤트
        btnInsert.addActionListener(e -> {
            insertDataToDatabase();
        });
    }

    /**
     * JLabel 생성
     */
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(normalFont);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        return label;
    }

    /**
     * JComboBox 폰트 설정
     */
    private void setComboFont(JComboBox<String> combo) {

        combo.setFont(normalFont);
    }

    /**
     * 월 / 일 콤보박스 항목 생성
     */
    public void SetDay(
            int start_,
            int end_,
            JComboBox<String> cho
    ) {

        cho.removeAllItems();

        cho.addItem("");

        for (int i = start_; i <= end_; i++) {

            cho.addItem(String.valueOf(i));
        }
    }

    /**
     * 년도 콤보박스 항목 생성
     */
    public void SetYear(
            int start_,
            int end_,
            JComboBox<String> cho
    ) {

        cho.removeAllItems();

        cho.addItem("");

        for (int i = start_; i <= end_; i++) {

            cho.addItem(String.valueOf(i));
        }
    }

    /**
     * 고객 정보 DB 저장
     */
    private void insertDataToDatabase() {

        String id = textField.getText().trim();
        String pw = textField_1.getText();
        String names = textField_2.getText().trim();

        String gen = String.valueOf(
                choice.getSelectedItem()
        );

        String ageStr = textField_4.getText().trim();
        String email = textField_5.getText().trim();
        String tel = textField_6.getText().trim();

        String y = String.valueOf(
                cho_yyyy.getSelectedItem()
        );

        String m = String.valueOf(
                cho_mm.getSelectedItem()
        );

        String d = String.valueOf(
                cho_dd.getSelectedItem()
        );

        // 생년월일 조합
        String birth = "";

        if (!y.isEmpty() && !m.isEmpty() && !d.isEmpty()) {

            birth = y + "/" + m + "/" + d;
        }

        String addr = textField_8.getText().trim();

        // 필수 입력 확인
        if (id.isEmpty()
                || pw.isEmpty()
                || names.isEmpty()
                || ageStr.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "아이디, 비밀번호, 회원명, 나이는 필수 입력 항목입니다.",
                    "입력 확인",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // 나이 숫자 확인
        int age;

        try {

            age = Integer.parseInt(ageStr);

            if (age < 0 || age > 150) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "나이에는 0~150 사이의 숫자를 입력해주세요.",
                    "입력 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "scott";
        String pwd = "1234";

        String sql =
                "INSERT INTO customers "
                + "(shopno, id, pw, names, gen, age, email, tel, "
                + "birth, addr, total, grade) "
                + "VALUES "
                + "(customers_idx.nextval, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, '브론즈')";

        try {

            Class.forName("oracle.jdbc.driver.OracleDriver");

            try (
                    Connection conn = DriverManager.getConnection(
                            url,
                            user,
                            pwd
                    );

                    PreparedStatement pstmt =
                            conn.prepareStatement(sql)
            ) {

                pstmt.setString(1, id);
                pstmt.setString(2, pw);
                pstmt.setString(3, names);
                pstmt.setString(4, gen);
                pstmt.setInt(5, age);
                pstmt.setString(6, email);
                pstmt.setString(7, tel);
                pstmt.setString(8, birth);
                pstmt.setString(9, addr);

                int result = pstmt.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "고객 정보가 성공적으로 추가되었습니다!",
                            "성공",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    // 고객 목록 새로고침
                    if (parentListView != null) {

                        parentListView.getSelect();
                    }

                    dispose();
                }
            }

        } catch (ClassNotFoundException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Oracle JDBC 드라이버를 찾을 수 없습니다.",
                    "오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "DB 연동 중 오류 발생: " + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }
}
