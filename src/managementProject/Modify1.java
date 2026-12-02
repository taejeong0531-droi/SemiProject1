
package managementProject;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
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

public class Modify1 extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    // 입력 컴포넌트
    private JTextField textField;   // id
    private JTextField textField_1; // pw
    private JTextField textField_2; // names
    private JTextField textField_3; // age
    private JTextField textField_4; // email
    private JTextField textField_5; // tel
    private JTextField textField_6; // birth
    private JTextField textField_7; // addr

    // 성별 및 등급 콤보박스
    private JComboBox<String> choice;
    private JComboBox<String> choice_1;

    // 폰트
    private final Font normalFont =
            new Font("맑은 고딕", Font.PLAIN, 14);

    private final Font titleFont =
            new Font("맑은 고딕", Font.BOLD, 20);

    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    Modify1 frame = new Modify1();
                    frame.setVisible(true);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });
    }

    public Modify1() {

        setTitle("정보 수정");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setBounds(100, 100, 450, 500);

        setLocationRelativeTo(null);

        // 메인 패널
        contentPane = new JPanel();

        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        setContentPane(contentPane);

        contentPane.setLayout(new BorderLayout(0, 0));

        // 하단 버튼 패널
        JPanel panel = new JPanel();

        panel.setBackground(Color.WHITE);

        contentPane.add(panel, BorderLayout.SOUTH);

        // 취소 버튼
        JButton btnCancel = new JButton("취소");

        btnCancel.setFont(normalFont);

        panel.add(btnCancel);

        btnCancel.addActionListener(e -> {
            dispose();
        });

        // 수정 버튼
        JButton btnUpdate = new JButton("수정");

        btnUpdate.setFont(normalFont);

        panel.add(btnUpdate);

        btnUpdate.addActionListener(e -> {
            updateDataToDatabase();
        });

        // 제목
        JLabel lblTitle = new JLabel("정보 수정");

        lblTitle.setFont(titleFont);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        contentPane.add(lblTitle, BorderLayout.NORTH);

        // 중앙 입력 패널
        JPanel panel_1 = new JPanel();

        panel_1.setBackground(Color.WHITE);

        contentPane.add(panel_1, BorderLayout.CENTER);

        panel_1.setLayout(new GridLayout(10, 2, 0, 5));

        // ID
        panel_1.add(createLabel("id (수정 기준)"));

        textField = new JTextField();

        textField.setFont(normalFont);
        textField.setColumns(10);

        panel_1.add(textField);

        // PW
        panel_1.add(createLabel("pw"));

        textField_1 = new JTextField();

        textField_1.setFont(normalFont);
        textField_1.setColumns(10);

        panel_1.add(textField_1);

        // 회원명
        panel_1.add(createLabel("회원명"));

        textField_2 = new JTextField();

        textField_2.setFont(normalFont);
        textField_2.setColumns(10);

        panel_1.add(textField_2);

        // 성별
        panel_1.add(createLabel("성별"));

        choice = new JComboBox<String>();

        choice.addItem("남");
        choice.addItem("여");

        choice.setFont(normalFont);

        panel_1.add(choice);

        // 나이
        panel_1.add(createLabel("나이"));

        textField_3 = new JTextField();

        textField_3.setFont(normalFont);
        textField_3.setColumns(10);

        panel_1.add(textField_3);

        // 이메일
        panel_1.add(createLabel("이메일"));

        textField_4 = new JTextField();

        textField_4.setFont(normalFont);
        textField_4.setColumns(10);

        panel_1.add(textField_4);

        // 전화번호
        panel_1.add(createLabel("전화번호"));

        textField_5 = new JTextField();

        textField_5.setFont(normalFont);
        textField_5.setColumns(10);

        panel_1.add(textField_5);

        // 생년월일
        panel_1.add(createLabel("생년월일"));

        textField_6 = new JTextField();

        textField_6.setFont(normalFont);
        textField_6.setColumns(10);

        panel_1.add(textField_6);

        // 주소
        panel_1.add(createLabel("주소"));

        textField_7 = new JTextField();

        textField_7.setFont(normalFont);
        textField_7.setColumns(10);

        panel_1.add(textField_7);

        // 등급
        panel_1.add(createLabel("등급"));

        choice_1 = new JComboBox<String>();

        choice_1.addItem("VIP");
        choice_1.addItem("Gold");
        choice_1.addItem("Silver");
        choice_1.addItem("General");

        choice_1.setFont(normalFont);

        panel_1.add(choice_1);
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
     * DB 고객 정보 수정
     */
    private void updateDataToDatabase() {

        String id = textField.getText().trim();
        String pw = textField_1.getText().trim();
        String names = textField_2.getText().trim();

        String gen = String.valueOf(
                choice.getSelectedItem()
        );

        String ageStr = textField_3.getText().trim();

        String email = textField_4.getText().trim();
        String tel = textField_5.getText().trim();
        String birth = textField_6.getText().trim();
        String addr = textField_7.getText().trim();

        String grade = String.valueOf(
                choice_1.getSelectedItem()
        );

        // ID 확인
        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "수정할 회원의 ID를 입력해주세요.",
                    "입력 오류",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // 나이 확인
        Integer age = null;

        if (!ageStr.isEmpty()) {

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
        }

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "scott";
        String pwd = "1234";

        String sql =
                "UPDATE customers SET "
                + "pw=?, names=?, gen=?, age=?, "
                + "email=?, tel=?, birth=?, addr=?, grade=? "
                + "WHERE id=?";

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

                pstmt.setString(1, pw);
                pstmt.setString(2, names);
                pstmt.setString(3, gen);

                if (age != null) {

                    pstmt.setInt(4, age);

                } else {

                    pstmt.setNull(
                            4,
                            java.sql.Types.INTEGER
                    );
                }

                pstmt.setString(5, email);
                pstmt.setString(6, tel);
                pstmt.setString(7, birth);
                pstmt.setString(8, addr);
                pstmt.setString(9, grade);
                pstmt.setString(10, id);

                int result = pstmt.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "고객 정보가 성공적으로 수정되었습니다!",
                            "성공",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "일치하는 ID의 고객이 존재하지 않습니다.",
                            "수정 실패",
                            JOptionPane.WARNING_MESSAGE
                    );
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

    /**
     * 입력 필드 초기화
     */
    private void clearFields() {

        textField.setText("");
        textField_1.setText("");
        textField_2.setText("");
        textField_3.setText("");
        textField_4.setText("");
        textField_5.setText("");
        textField_6.setText("");
        textField_7.setText("");

        choice.setSelectedIndex(0);
        choice_1.setSelectedIndex(0);
    }
}
