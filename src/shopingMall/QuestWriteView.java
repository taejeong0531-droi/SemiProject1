
package shopingMall;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

public class QuestWriteView extends JFrame {

    private static final long serialVersionUID = 1L;

    private Connection conn;
    private int shopno;
    private int pid;
    private String pname;

    private JComboBox<String> cbCategory;
    private JTextArea taQuest;

    private Runnable refreshCallback;

    public QuestWriteView(
            Connection conn,
            int shopno,
            int pid,
            String pname,
            Runnable refreshCallback) {

        this.conn = conn;
        this.shopno = shopno;
        this.pid = pid;
        this.pname = pname;
        this.refreshCallback = refreshCallback;

        setTitle("문의하기");
        setSize(550, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // 제목
        JLabel title = new JLabel(
                "1:1 문의하기", SwingConstants.CENTER);

        title.setFont(new Font("맑은 고딕", Font.BOLD, 24));
        title.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 15, 10));

        add(title, BorderLayout.NORTH);

        // 중앙 영역
        JPanel mainPanel = new JPanel(
                new BorderLayout(10, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // 상품 정보
        JPanel productPanel = new JPanel(
                new BorderLayout(10, 5));

        JLabel productLabel = new JLabel("문의 상품");
        productLabel.setFont(
                new Font("맑은 고딕", Font.BOLD, 14));

        JLabel productName = new JLabel(pname);
        productName.setFont(
                new Font("맑은 고딕", Font.PLAIN, 15));

        productPanel.add(productLabel, BorderLayout.WEST);
        productPanel.add(productName, BorderLayout.CENTER);

        // 문의 유형
        JPanel categoryPanel = new JPanel(
                new BorderLayout(10, 5));

        JLabel categoryLabel = new JLabel("문의 유형");
        categoryLabel.setFont(
                new Font("맑은 고딕", Font.BOLD, 14));

        String[] categories = {
            "일반문의",
            "상품문의",
            "배송문의",
            "교환/환불문의"
        };

        cbCategory = new JComboBox<>(categories);

        categoryPanel.add(categoryLabel, BorderLayout.WEST);
        categoryPanel.add(cbCategory, BorderLayout.CENTER);

        // 상단 정보
        JPanel topPanel = new JPanel(
                new BorderLayout(10, 15));

        topPanel.add(productPanel, BorderLayout.NORTH);
        topPanel.add(categoryPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // 문의 내용
        JPanel contentPanel = new JPanel(
                new BorderLayout(5, 5));

        JLabel contentLabel = new JLabel("문의 내용");
        contentLabel.setFont(
                new Font("맑은 고딕", Font.BOLD, 14));

        taQuest = new JTextArea();
        taQuest.setFont(
                new Font("맑은 고딕", Font.PLAIN, 14));

        taQuest.setLineWrap(true);
        taQuest.setWrapStyleWord(true);

        taQuest.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(taQuest);
        scrollPane.setPreferredSize(
                new Dimension(450, 230));

        contentPanel.add(contentLabel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // 버튼
        JButton btnCancel = new JButton("취소");
        JButton btnSubmit = new JButton("문의 등록");

        btnCancel.addActionListener(e -> dispose());
        btnSubmit.addActionListener(e -> insertQuest());

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 15, 20));

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSubmit);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // 문의 등록
    private void insertQuest() {

        String category =
                (String) cbCategory.getSelectedItem();

        String quest = taQuest.getText().trim();

        if (quest.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "문의 내용을 입력해주세요.");
            taQuest.requestFocus();
            return;
        }

        if (quest.length() > 4000) {
            JOptionPane.showMessageDialog(this,
                    "문의 내용은 4000자 이내로 작성해주세요.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "문의 상품: " + pname +
                "\n문의 유형: " + category +
                "\n\n문의를 등록하시겠습니까?",
                "문의 등록",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
            "INSERT INTO QUEST " +
            "(QID, PID, SHOPNO, QCATE, QUEST, ANSWER) " +
            "SELECT NVL(MAX(QID), 0) + 1, ?, ?, ?, ?, NULL " +
            "FROM QUEST";

        try (PreparedStatement ps =
                conn.prepareStatement(sql)) {

            ps.setInt(1, pid);
            ps.setInt(2, shopno);
            ps.setString(3, category);
            ps.setString(4, quest);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "문의가 등록되었습니다.");

                if (refreshCallback != null) {
                    refreshCallback.run();
                }

                dispose();
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "문의 등록 실패: " + e.getMessage());
        }
    }
}
