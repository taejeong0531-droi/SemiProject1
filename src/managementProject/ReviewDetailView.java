package managementProject;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;

public class ReviewDetailView extends JFrame implements ActionListener{

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtTest;
	
	/**전역 변수 선언*/
	private ReviewView parentrv;
	private int ridNum;
	
	Connection conn;
	JLabel lblNewLabel_1; //리뷰번호
	JLabel lblNewLabel_2; // 상품명
	JLabel lblNewLabel_3; //작성자
	JLabel lblNewLabel_4;
	
	JButton btnNewButton_1;


	/**
	 * Create the frame.
	 */
	public ReviewDetailView() {
		this(null, 0);
	}
	
	public ReviewDetailView(ReviewView parent, int num) {
		
		this.parentrv=parent;
		this.ridNum=num;
		
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url="jdbc:oracle:thin:@localhost:1521:xe";
			String user="scott";
			String pwd="1234";
			conn=DriverManager.getConnection(url, user, pwd);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 568, 437);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.NORTH);
		panel.setLayout(new BorderLayout(0, 0));
		
		JLabel lblNewLabel = new JLabel("리뷰 상세");
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel.setHorizontalAlignment(SwingConstants.LEFT);
		panel.add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		contentPane.add(panel_1, BorderLayout.CENTER);
		panel_1.setLayout(new BorderLayout(0, 0));
		
		JPanel panel_3 = new JPanel();
		panel_1.add(panel_3, BorderLayout.NORTH);
		panel_3.setLayout(new GridLayout(1, 0, 0, 0));
		
		lblNewLabel_1 = new JLabel("리뷰 번호:");
		lblNewLabel_1.setFont(new Font("굴림", Font.PLAIN, 14));
		panel_3.add(lblNewLabel_1);
		
		lblNewLabel_2 = new JLabel("상품명:");
		lblNewLabel_2.setFont(new Font("굴림", Font.PLAIN, 14));
		panel_3.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("작성자:");
		lblNewLabel_3.setFont(new Font("굴림", Font.PLAIN, 14));
		panel_3.add(lblNewLabel_3);
		
		txtTest = new JTextField();
		txtTest.setHorizontalAlignment(SwingConstants.LEFT);
		txtTest.setBackground(new Color(255, 255, 255));
		txtTest.setEditable(false);
		panel_1.add(txtTest, BorderLayout.CENTER);
		txtTest.setColumns(10);
		
		JPanel panel_2 = new JPanel();
		FlowLayout flowLayout = (FlowLayout) panel_2.getLayout();
		flowLayout.setAlignment(FlowLayout.RIGHT);
		contentPane.add(panel_2, BorderLayout.SOUTH);
		
		JButton btnNewButton = new JButton("취소");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
				try {
					conn.close();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		});
		
		lblNewLabel_4 = new JLabel("별점: 0.0");
		lblNewLabel_4.setFont(new Font("굴림", Font.PLAIN, 14));
		panel_2.add(lblNewLabel_4);
		panel_2.add(btnNewButton);
		
		btnNewButton_1 = new JButton("삭제");
		panel_2.add(btnNewButton_1);
		btnNewButton_1.addActionListener(this);
		
		setData();

	}
	
	public void setData() {

	    if (conn == null) {
	        JOptionPane.showMessageDialog(this, "데이터베이스 연결에 실패했습니다.");
	        return;
	    }

	    String sql = "SELECT r.rid, p.pname, c.names, r.review, r.star "
	               + "FROM review r "
	               + "JOIN product p ON r.pid = p.pid "
	               + "JOIN customers c ON r.shopno = c.shopno "
	               + "WHERE r.rid = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, ridNum);

	        try (ResultSet rs = ps.executeQuery()) {

	            if (rs.next()) {
	                lblNewLabel_1.setText("리뷰 번호: " + rs.getInt("rid"));
	                lblNewLabel_2.setText("상품명: " + rs.getString("pname"));
	                lblNewLabel_3.setText("작성자: " + rs.getString("names"));
	                txtTest.setText(rs.getString("review"));
	                lblNewLabel_4.setText("별점: " + rs.getDouble("star"));
	            } else {
	                JOptionPane.showMessageDialog(this, "해당 리뷰를 찾을 수 없습니다.");
	            }
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	        JOptionPane.showMessageDialog(this, "리뷰 조회 중 오류가 발생했습니다.");
	    }
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object obj=e.getSource();
		
		if(obj==btnNewButton_1) {
			int confirm = JOptionPane.showConfirmDialog(this, "정말 삭제하시겠습니까?", "삭제 확인", JOptionPane.YES_NO_OPTION);
			if (confirm == JOptionPane.YES_OPTION) {
				String sql="delete from review where rid= "+ridNum;
				try {
					Statement st=conn.createStatement();
					st.executeUpdate(sql);
					JOptionPane.showMessageDialog(this, "삭제되었습니다.", "성공", JOptionPane.INFORMATION_MESSAGE);
					st.close();
					
					if(parentrv!=null) {
						parentrv.getSelect();
					}
					
					dispose();
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
			}
		}
		
	}
	
}
