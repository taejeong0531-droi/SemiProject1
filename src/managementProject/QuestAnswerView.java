
package managementProject;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class QuestAnswerView extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;

    private QuestView parentQV;

    Connection conn;

    JButton btnNewButton_1;

    private JButton btnCancel;

    private int qidNum = 0;

    JTextArea textArea;
    JTextArea textArea_1;

    private final Font koreanFont =
            new Font("맑은 고딕", Font.PLAIN, 13);

    /**
     * 기본 생성자
     */
    public QuestAnswerView() {
        this(null, 0);
    }

    /**
     * 문의 답변 창 생성자
     */
    public QuestAnswerView(QuestView qv, int num) {

        this.qidNum = num;
        this.parentQV = qv;

        // DB 연결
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
                    "데이터베이스 연결에 실패했습니다.\n" + e.getMessage()
            );
        }

        setTitle("문의 답변");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 455, 500);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 10));

        // 상단 제목
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        contentPane.add(panel, BorderLayout.NORTH);

        JLabel lblNewLabel = new JLabel("문의 답변");
        lblNewLabel.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);

        panel.add(lblNewLabel);

        // 문의 내용 및 답변 영역
        JPanel panel_1 = new JPanel();
        contentPane.add(panel_1, BorderLayout.CENTER);
        panel_1.setLayout(new GridLayout(2, 1, 10, 10));

        // 문의 내용
        textArea = new JTextArea();
        textArea.setFont(koreanFont);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);
        textArea.setBackground(new java.awt.Color(245, 245, 245));

        JScrollPane scrollPane = new JScrollPane(textArea);
        panel_1.add(scrollPane);

        // 답변 작성
        textArea_1 = new JTextArea();
        textArea_1.setFont(koreanFont);
        textArea_1.setLineWrap(true);
        textArea_1.setWrapStyleWord(true);

        JScrollPane scrollPane_1 = new JScrollPane(textArea_1);
        panel_1.add(scrollPane_1);

        // 하단 버튼
        JPanel panel_2 = new JPanel();
        panel_2.setLayout(new FlowLayout(FlowLayout.RIGHT));
        contentPane.add(panel_2, BorderLayout.SOUTH);

        btnCancel = new JButton("취소");
        btnCancel.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                closeDB();
                dispose();
            }
        });

        panel_2.add(btnCancel);

        btnNewButton_1 = new JButton("저장");
        btnNewButton_1.addActionListener(this);

        panel_2.add(btnNewButton_1);

        // 문의 데이터 불러오기
        setBaseData();
    }

    /**
     * DB에서 문의 내용과 기존 답변 불러오기
     */
    public void setBaseData() {

        if (conn == null) {
            return;
        }

        String sql = "SELECT quest, answer FROM quest WHERE qid = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, qidNum);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String quest = rs.getString("quest");
                    String answer = rs.getString("answer");

                    textArea.setText(
                            quest == null ? "" : quest
                    );

                    textArea_1.setText(
                            answer == null ? "" : answer
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "해당 문의를 찾을 수 없습니다.",
                            "조회 실패",
                            JOptionPane.WARNING_MESSAGE
                    );
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "문의 내용을 불러오는 중 오류가 발생했습니다.\n"
                            + e.getMessage(),
                    "DB 오류",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * DB 연결 종료
     */
    private void closeDB() {

        if (conn != null) {

            try {
                conn.close();
                conn = null;

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 버튼 이벤트
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == btnNewButton_1) {

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "답변을 저장하시겠습니까?",
                    "저장 확인",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
                
            }

            if (conn == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "데이터베이스 연결을 확인해주세요.",
                        "DB 오류",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            String answer = textArea_1.getText();

            String sql = "UPDATE quest SET answer = ? WHERE qid = ?";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, answer);
                ps.setInt(2, qidNum);

                int count = ps.executeUpdate();

                if (count > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "답변이 성공적으로 저장되었습니다.",
                            "성공",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    // 부모 문의 목록 새로고침
                    if (parentQV != null) {
                        parentQV.getSelect1();
                        parentQV.getSelect2();
                    }

                    closeDB();
                    dispose();

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "답변 저장에 실패했습니다.\n문의 번호를 확인해주세요.",
                            "저장 실패",
                            JOptionPane.WARNING_MESSAGE
                    );
                }

            } catch (SQLException e1) {

                e1.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "답변 저장 중 오류가 발생했습니다.\n"
                                + e1.getMessage(),
                        "DB 오류",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    /**
     * 창 종료 시 DB 연결 정리
     */
    @Override
    public void dispose() {

        closeDB();
        super.dispose();
    }
}
