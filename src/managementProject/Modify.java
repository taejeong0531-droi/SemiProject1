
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
import java.sql.ResultSet;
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

public class Modify extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel p_main;

    private int targetShopNo;
    private ListView parentListView;

    // 입력 컴포넌트
    private JTextField tfId;
    private JTextField tfPw;
    private JTextField tfName;
    private JComboBox<String> choGen;
    private JComboBox<String> choGrade;
    private JTextField tfAge;
    private JTextField tfEmail;
    private JTextField tfTel;
    private JTextField tfAddr;

    // 생년월일 콤보박스
    private JComboBox<String> cho_yyyy;
    private JComboBox<String> cho_mm;
    private JComboBox<String> cho_dd;

    private JTextField tfTotal;

    // 한글 폰트
    private final Font normalFont =
            new Font("맑은 고딕", Font.PLAIN, 14);

    private final Font titleFont =
            new Font("맑은 고딕", Font.BOLD, 20);

    /**
     * 기본 생성자
     */
    public Modify() {
        this(null);
    }

    /**
     * 부모 ListView를 받는 생성자
     */
    public Modify(ListView parent) {

        this.parentListView = parent;

        setTitle("고객 정보 수정");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 480, 565);
        setLocationRelativeTo(null);

        // 메인 패널
        p_main = new JPanel();

        p_main.setBackground(Color.PINK);
        p_main.setBorder(new EmptyBorder(10, 10, 10, 10));

        setContentPane(p_main);
        p_main.setLayout(new BorderLayout(0, 0));

        // 제목
        JLabel lblTitle = new JLabel("고객 정보 수정");

        lblTitle.setFont(titleFont);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        p_main.add(lblTitle, BorderLayout.NORTH);

        // 하단 버튼 패널
        JPanel panelSouth = new JPanel();

        panelSouth.setBackground(Color.PINK);

        p_main.add(panelSouth, BorderLayout.SOUTH);

        // 취소 버튼
        JButton btnCancel = new JButton("취소");

        btnCancel.setFont(normalFont);

        panelSouth.add(btnCancel);

        btnCancel.addActionListener(e -> {
            dispose();
        });

        // 수정 완료 버튼
        JButton btnUpdate = new JButton("수정 완료");

        btnUpdate.setFont(normalFont);

        panelSouth.add(btnUpdate);

        // 중앙 입력 패널
        JPanel panelCenter = new JPanel();

        panelCenter.setBackground(Color.PINK);

        p_main.add(panelCenter, BorderLayout.CENTER);

        panelCenter.setLayout(new GridLayout(11, 2, 0, 5));

        // ID
        panelCenter.add(createLabel("id"));

        tfId = new JTextField();
        tfId.setFont(normalFont);

        panelCenter.add(tfId);

        // PW
        panelCenter.add(createLabel("pw"));

        tfPw = new JTextField();
        tfPw.setFont(normalFont);

        panelCenter.add(tfPw);

        // 회원명
        panelCenter.add(createLabel("회원명"));

        tfName = new JTextField();
        tfName.setFont(normalFont);

        panelCenter.add(tfName);

        // 성별
        panelCenter.add(createLabel("성별"));

        choGen = new JComboBox<String>();

        choGen.addItem("여");
        choGen.addItem("남");

        setComboFont(choGen);

        panelCenter.add(choGen);

        // 나이
        panelCenter.add(createLabel("나이"));

        tfAge = new JTextField();
        tfAge.setFont(normalFont);

        panelCenter.add(tfAge);

        // 이메일
        panelCenter.add(createLabel("이메일"));

        tfEmail = new JTextField();
        tfEmail.setFont(normalFont);

        panelCenter.add(tfEmail);

        // 전화번호
        panelCenter.add(createLabel("전화번호"));

        tfTel = new JTextField();
        tfTel.setFont(normalFont);

        panelCenter.add(tfTel);

        // 생년월일
        panelCenter.add(createLabel("생년월일"));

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

        panelCenter.add(birthPanel);

        // 주소
        panelCenter.add(createLabel("주소"));

        tfAddr = new JTextField();
        tfAddr.setFont(normalFont);

        panelCenter.add(tfAddr);

        // Total
        panelCenter.add(createLabel("Total"));

        tfTotal = new JTextField();
        tfTotal.setFont(normalFont);

        panelCenter.add(tfTotal);

        // 등급
        panelCenter.add(createLabel("등급"));

        choGrade = new JComboBox<String>();

        choGrade.addItem("브론즈");
        choGrade.addItem("실버");
        choGrade.addItem("골드");
        choGrade.addItem("다이아");

        setComboFont(choGrade);

        panelCenter.add(choGrade);

        // 수정 완료 이벤트
        btnUpdate.addActionListener(e -> {
            updateDataInDatabase();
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
     * 수정할 고객 번호 설정
     */
    public void getNum(int shopno) {

        this.targetShopNo = shopno;

        loadCustomerData();
    }

    /**
     * 콤보박스 선택값 설정
     */
    private void selectComboItem(
            JComboBox<String> combo,
            String value
    ) {

        if (value != null) {

            combo.setSelectedItem(value.trim());
        }
    }

    /**
     * 기존 고객 정보 조회
     */
    private void loadCustomerData() {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "scott";
        String pwd = "1234";

        String sql =
                "SELECT * FROM customers WHERE shopno = ?";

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

                pstmt.setInt(1, targetShopNo);

                try (ResultSet rs = pstmt.executeQuery()) {

                    if (rs.next()) {

                        // ID
                        tfId.setText(rs.getString("id"));

                        // PW
                        tfPw.setText(rs.getString("pw"));

                        // 회원명
                        tfName.setText(rs.getString("names"));

                        // 성별
                        selectComboItem(
                                choGen,
                                rs.getString("gen")
                        );

                        // 나이
                        int age = rs.getInt("age");

                        if (rs.wasNull()) {
                            tfAge.setText("");
                        } else {
                            tfAge.setText(String.valueOf(age));
                        }

                        // 이메일
                        tfEmail.setText(rs.getString("email"));

                        // 전화번호
                        tfTel.setText(rs.getString("tel"));

                        // 생년월일
                        String birth = rs.getString("birth");

                        if (birth != null && !birth.trim().isEmpty()) {

                            String[] parts = birth.split("[-/]");

                            if (parts.length >= 3) {

                                selectComboItem(
                                        cho_yyyy,
                                        parts[0]
                                );

                                selectComboItem(
                                        cho_mm,
                                        String.valueOf(
                                                Integer.parseInt(parts[1].trim())
                                        )
                                );

                                selectComboItem(
                                        cho_dd,
                                        String.valueOf(
                                                Integer.parseInt(parts[2].trim())
                                        )
                                );
                            }
                        }

                        // 주소
                        tfAddr.setText(rs.getString("addr"));

                        // Total
                        tfTotal.setText(rs.getString("total"));

                        // 등급
                        selectComboItem(
                                choGrade,
                                rs.getString("grade")
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "해당 고객 정보를 찾을 수 없습니다.",
                                "조회 결과",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "기존 데이터를 불러오는 중 오류 발생: "
                            + e.getMessage(),
                    "오류",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * 고객 정보 수정 및 DB 업데이트
     */
    private void updateDataInDatabase() {

        String id = tfId.getText().trim();
        String pw = tfPw.getText();
        String names = tfName.getText().trim();

        String gen = String.valueOf(
                choGen.getSelectedItem()
        );

        String ageStr = tfAge.getText().trim();

        String email = tfEmail.getText().trim();
        String tel = tfTel.getText().trim();

        // 생년월일
        String y = String.valueOf(
                cho_yyyy.getSelectedItem()
        );

        String m = String.valueOf(
                cho_mm.getSelectedItem()
        );

        String d = String.valueOf(
                cho_dd.getSelectedItem()
        );

        String birth = "";

        if (!y.isEmpty() && !m.isEmpty() && !d.isEmpty()) {

            birth = y + "/" + m + "/" + d;
        }

        String addr = tfAddr.getText().trim();

        String total = tfTotal.getText().trim();

        String grade = String.valueOf(
                choGrade.getSelectedItem()
        );

        // 필수 항목 확인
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
                "UPDATE customers SET "
                + "id=?, pw=?, names=?, gen=?, age=?, "
                + "email=?, tel=?, birth=?, addr=?, "
                + "total=?, grade=? "
                + "WHERE shopno=?";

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
                pstmt.setString(10, total);
                pstmt.setString(11, grade);
                pstmt.setInt(12, targetShopNo);

                int result = pstmt.executeUpdate();

                if (result > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "고객 정보가 성공적으로 수정되었습니다!",
                            "성공",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    // 고객 목록 새로고침
                    if (parentListView != null) {

                        parentListView.getSelect();
                    }

                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "수정할 고객 정보를 찾을 수 없습니다.",
                            "수정 실패",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "수정 중 DB 오류 발생: " + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (ClassNotFoundException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Oracle JDBC 드라이버를 찾을 수 없습니다.",
                    "오류",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * 화면 실행
     */
    public void main() {

        EventQueue.invokeLater(new Runnable() {

            public void run() {

                try {

                    setVisible(true);

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        });
    }
}
