
package shopingMall;

import java.awt.BorderLayout;
import java.awt.Color;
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

public class ReviewWriteView extends JFrame {

    private static final long serialVersionUID = 1L;

    private Connection conn;
    private int shopno;
    private int pid;
    private String pname;

    private JComboBox<Double> cbStar;
    private JTextArea taReview;

    public ReviewWriteView(
            Connection conn, int shopno, int pid, String pname) {

        this.conn = conn;
        this.shopno = shopno;
        this.pid = pid;
        this.pname = pname;

        setTitle("리뷰 작성");
        setSize(550, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // 제목
        JLabel title = new JLabel("상품 리뷰 작성", SwingConstants.CENTER);
        title.setFont(new Font("맑은 고딕", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        add(title, BorderLayout.NORTH);

        // 중앙 입력 영역
        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // 상품명
        JPanel productPanel = new JPanel(new BorderLayout(10, 0));

        JLabel productLabel = new JLabel("상품명");
        productLabel.setFont(new Font("맑은 고딕", Font.BOLD, 14));

        JLabel productName = new JLabel(pname);
        productName.setFont(new Font("맑은 고딕", Font.PLAIN, 15));

        productPanel.add(productLabel, BorderLayout.WEST);
        productPanel.add(productName, BorderLayout.CENTER);

        mainPanel.add(productPanel, BorderLayout.NORTH);

        // 별점과 리뷰 내용
        JPanel centerPanel = new JPanel(new BorderLayout(10, 15));

        JPanel starPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JLabel starLabel = new JLabel("별점");
        starLabel.setFont(new Font("맑은 고딕", Font.BOLD, 14));

        Double[] stars = {
            1.0, 2.0, 3.0, 4.0, 5.0
        };

        cbStar = new JComboBox<>(stars);
        cbStar.setSelectedItem(5.0);

        starPanel.add(starLabel);
        starPanel.add(cbStar);

        centerPanel.add(starPanel, BorderLayout.NORTH);

        taReview = new JTextArea();
        taReview.setFont(new Font("맑은 고딕", Font.PLAIN, 14));
        taReview.setLineWrap(true);
        taReview.setWrapStyleWord(true);

        taReview.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        taReview.setText("");

        JScrollPane reviewScroll = new JScrollPane(taReview);
        reviewScroll.setPreferredSize(new Dimension(450, 220));

        centerPanel.add(reviewScroll, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // 하단 버튼
        JButton btnCancel = new JButton("취소");
        JButton btnSubmit = new JButton("리뷰 등록");

        btnCancel.addActionListener(e -> dispose());

        btnSubmit.addActionListener(e -> insertReview());

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(0, 10, 15, 20));

        buttonPanel.add(btnCancel);
        buttonPanel.add(btnSubmit);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // 리뷰 등록
    private void insertReview() {

        String review = taReview.getText().trim();

        double star = (Double) cbStar.getSelectedItem();

        if (review.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "리뷰 내용을 입력해주세요.");

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "리뷰를 등록하시겠습니까?",
                "리뷰 등록",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
            "INSERT INTO REVIEW " +
            "(RID, PID, SHOPNO, REVIEW, STAR) " +
            "SELECT NVL(MAX(RID), 0) + 1, ?, ?, ?, ? " +
            "FROM REVIEW";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pid);
            ps.setInt(2, shopno);
            ps.setString(3, review);
            ps.setDouble(4, star);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "리뷰가 등록되었습니다!");

                dispose();
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "리뷰 등록 실패: " + e.getMessage());
        }
    }
}
