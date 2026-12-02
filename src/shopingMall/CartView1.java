package shopingMall;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class CartView1 implements ActionListener {

	Connection conn;
	int shopno;     // 로그인한 회원 번호
	String custName = "";   // 회원 이름
	String addr = "";       // 배송지 (customers.addr)

	//장바구니 상품 (DB에서 채움, 처음엔 빈 배열)
	int[] pids = {};
	String[] names = {};
	String[] images = {};
	String[] states = {};
	int[] prices = {};
	int[] counts = {};
	boolean[] deleted = {};   // X 누르면 true

	JPanel p_main;

	//목록 컴포넌트 (개수는 DB에서 불러온 뒤 정함)
	JCheckBox[] cb_item;
	JLabel[] lb_count, lb_total;
	JButton[] bt_minus, bt_plus, bt_del;

	//위쪽, 오른쪽 컴포넌트
	JCheckBox cb_all;
	JLabel lb_free, lb_sum, lb_ship, lb_pay, lb_msg;
	JButton bt_order, bt_shop;

	public CartView1(int shopno) {
		this.shopno = shopno;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url="jdbc:oracle:thin:@localhost:1521:xe";
			String user="scott";
			String pwd="1234";
			conn = DriverManager.getConnection(url, user, pwd);
		}catch(ClassNotFoundException e) {
			System.out.println("드라이버 경로 오타남");
		}catch(SQLException e) {
			System.out.println("DB오류:"+e.getMessage());
		}
		loadData();
	}

	// 쇼핑몰 메인에서 전달받은 기존 DB 연결 사용
	public CartView1(Connection conn, int shopno) {
		this.conn = conn;
		this.shopno = shopno;
		loadData();
	}

	//cart + product 에서 내 장바구니 불러오기
	public void loadData() {
		if(conn != null) {
			try {
				//0. 회원 이름, 배송지 가져오기
				String sql0="select names, addr from customers where shopno=?";
				PreparedStatement ps0=conn.prepareStatement(sql0);
				ps0.setInt(1, shopno);
				ResultSet rs0 = ps0.executeQuery();
				if(rs0.next()) {
					custName = rs0.getString("names");
					addr = rs0.getString("addr");
					if(addr == null) addr = "";
				}
				rs0.close();
				ps0.close();

				//1. 담긴 상품 개수 (배열 크기 정하려고)
				String sql1="select count(*) from cart where shopno=?";
				PreparedStatement ps1=conn.prepareStatement(sql1);
				ps1.setInt(1, shopno);
				ResultSet rs1 = ps1.executeQuery();
				rs1.next();
				int n = rs1.getInt(1);
				rs1.close();
				ps1.close();

				pids = new int[n];
				names = new String[n];
				images = new String[n];
				states = new String[n];
				prices = new int[n];
				counts = new int[n];
				deleted = new boolean[n];

				//2. 장바구니와 상품을 pid로 이어서 가져오기
				String sql2="select p.pid, p.pname, p.price, p.url, p.state, c.count "
						+ "from cart c, product p "
						+ "where c.pid=p.pid and c.shopno=? order by p.pid";
				PreparedStatement ps2=conn.prepareStatement(sql2);
				ps2.setInt(1, shopno);
				ResultSet rs2 = ps2.executeQuery();
				int i = 0;
				while(rs2.next()) {
					pids[i] = rs2.getInt("pid");
					names[i] = rs2.getString("pname");
					prices[i] = rs2.getInt("price");
					images[i] = rs2.getString("url");
					states[i] = rs2.getString("state");
					counts[i] = rs2.getInt("count");
					i++;
				}
				rs2.close();
				ps2.close();
			}catch(SQLException e) {
				System.out.println("DB오류:"+e.getMessage());
			}
		}

		//불러온 개수만큼 컴포넌트 배열 만들기
		cb_item = new JCheckBox[names.length];
		lb_count = new JLabel[names.length];
		lb_total = new JLabel[names.length];
		bt_minus = new JButton[names.length];
		bt_plus = new JButton[names.length];
		bt_del = new JButton[names.length];
	}

	//수량 바꾼 걸 DB에 저장
	public void updateCount(int i) {
		try {
			String sql="update cart set count=? where shopno=? and pid=?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setInt(1, counts[i]);
			ps.setInt(2, shopno);
			ps.setInt(3, pids[i]);
			ps.executeUpdate();
			ps.close();
		}catch(SQLException e) {
			System.out.println("DB오류:"+e.getMessage());
		}
	}

	//장바구니에서 지운 걸 DB에 저장
	public void deleteItem(int i) {
		try {
			String sql="delete from cart where shopno=? and pid=?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setInt(1, shopno);
			ps.setInt(2, pids[i]);
			ps.executeUpdate();
			ps.close();
		}catch(SQLException e) {
			System.out.println("DB오류:"+e.getMessage());
		}
	}

    	public void orderItems() {
		//1. 결제할 금액 계산 (체크한 상품 + 배송비)
		int sum = 0;
		for (int i = 0; i < names.length; i++) {
			if (deleted[i] || !cb_item[i].isSelected()) continue;
			sum = sum + prices[i] * counts[i];
		}
		if (sum == 0) {
			lb_msg.setText(" 주문할 상품을 선택해주세요.");
			return;
		}
		int ship = 3000;
		if (sum >= 30000) ship = 0;      //3만원 이상이면 무료배송 (calcTotal이랑 같은 기준)
		int pay = sum + ship;

		boolean oldAutoCommit = true;
		try {
			//2. 은행 잔액 가져오기
			int money = 0;
			String bankSql = "select money from bank where shopno=?";
			PreparedStatement bankPs = conn.prepareStatement(bankSql);
			bankPs.setInt(1, shopno);
			ResultSet rs = bankPs.executeQuery();
			if (!rs.next()) {                 //계좌가 없는 회원
				rs.close();
				bankPs.close();
				JOptionPane.showMessageDialog(p_main, "계좌 정보가 없습니다.");
				return;
			}
			money = rs.getInt("money");
			rs.close();
			bankPs.close();

			//3. 잔액이 부족하면 결제 안 함
			if (money < pay) {
				JOptionPane.showMessageDialog(p_main,
						"잔액이 부족합니다.\n결제 금액 : " + pay + "원\n현재 잔액 : " + money + "원");
				return;
			}

			//4. 여기부터는 한 번에 처리 (중간에 오류 나면 전부 취소)
			oldAutoCommit = conn.getAutoCommit();
			conn.setAutoCommit(false);

			//4-1. 은행에서 돈 빼기
			String paySql = "update bank set money = money - ? where shopno=?";
			PreparedStatement payPs = conn.prepareStatement(paySql);
			payPs.setInt(1, pay);
			payPs.setInt(2, shopno);
			payPs.executeUpdate();
			payPs.close();

			//4-2. 주문 저장 (bid는 시퀀스로) + 장바구니에서 삭제
			String insertSql = "insert into buy (bid, shopno, pid, count, state, note) values (b_id.nextval, ?, ?, ?, '접수', null)";
			String deleteSql = "delete from cart where shopno=? and pid=?";
			PreparedStatement insertPs = conn.prepareStatement(insertSql);
			PreparedStatement deletePs = conn.prepareStatement(deleteSql);

			for (int i = 0; i < names.length; i++) {
				if (deleted[i] || !cb_item[i].isSelected()) continue;

				insertPs.setInt(1, shopno);
				insertPs.setInt(2, pids[i]);
				insertPs.setInt(3, counts[i]);
				insertPs.executeUpdate();

				deletePs.setInt(1, shopno);
				deletePs.setInt(2, pids[i]);
				deletePs.executeUpdate();
			}
			insertPs.close();
			deletePs.close();
			
			//4-3. 누적 구매금액(total) 올리기
			String totalSql = "update customers set total = total + ? where shopno=?";
			PreparedStatement totalPs = conn.prepareStatement(totalSql);
			totalPs.setInt(1, sum);
			totalPs.setInt(2, shopno);
			totalPs.executeUpdate();
			totalPs.close();

			//4-4. 등급 다시 정하기 (팀원 쿼리)
			String gradeSql = "update customers set grade=(select grade from grade where total between low and high) where shopno=?";
			PreparedStatement gradePs = conn.prepareStatement(gradeSql);
			gradePs.setInt(1, shopno);
			gradePs.executeUpdate();
			gradePs.close();

			conn.commit();                    //전부 성공하면 저장
			conn.setAutoCommit(oldAutoCommit);

			loadData();
			changeView(makeCartPanel());
			JOptionPane.showMessageDialog(p_main,
					"결제가 완료되었습니다.\n결제 금액 : " + pay + "원\n남은 잔액 : " + (money - pay) + "원");
			
			//장바구니 창 닫고 메인 화면으로
			Window w = SwingUtilities.getWindowAncestor(p_main);
			if (w != null) w.dispose();

		}catch(SQLException e) {
			try { conn.rollback(); } catch(SQLException e2) { e2.printStackTrace(); }       //실패하면 전부 취소
			try { conn.setAutoCommit(oldAutoCommit); } catch(SQLException e3) { e3.printStackTrace(); }
			JOptionPane.showMessageDialog(p_main, "주문 처리 실패: " + e.getMessage());
			e.printStackTrace();
		}
	}
	
	public static void addToCart(int shopno, int pid) {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			try (Connection connection = DriverManager.getConnection(
					"jdbc:oracle:thin:@localhost:1521:xe", "scott", "1234")) {
				addToCart(connection, shopno, pid);
			}
		}catch(ClassNotFoundException e) {
			throw new RuntimeException("Oracle JDBC 드라이버를 찾을 수 없습니다.", e);
		}catch(SQLException e) {
			throw new RuntimeException("장바구니 저장 실패: " + e.getMessage(), e);
		}
	}

	// 쇼핑몰 메인에서 사용: 전달받은 기존 DB 연결로 장바구니 저장
	public static void addToCart(Connection conn, int shopno, int pid) throws SQLException {
		String selectSql = "SELECT COUNT(*) FROM CART WHERE SHOPNO=? AND PID=?";
		try (PreparedStatement selectPs = conn.prepareStatement(selectSql)) {
			selectPs.setInt(1, shopno);
			selectPs.setInt(2, pid);
			try (ResultSet rs = selectPs.executeQuery()) {
				rs.next();
				if (rs.getInt(1) > 0) {
					String updateSql = "UPDATE CART SET COUNT=COUNT+1 WHERE SHOPNO=? AND PID=?";
					try (PreparedStatement updatePs = conn.prepareStatement(updateSql)) {
						updatePs.setInt(1, shopno);
						updatePs.setInt(2, pid);
						updatePs.executeUpdate();
					}
				} else {
					String insertSql = "INSERT INTO CART (SHOPNO, PID, COUNT) VALUES (?, ?, 1)";
					try (PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
						insertPs.setInt(1, shopno);
						insertPs.setInt(2, pid);
						insertPs.executeUpdate();
					}
				}
			}
		}
	}

	//main에 돌려주는 패널
	public JPanel makeCartView() {
		p_main = new JPanel(new BorderLayout());
		p_main.add(makeCartPanel(), "Center");
		return p_main;
	}

	//패널 안 내용 바꾸기
	public void changeView(JPanel p) {
		p_main.removeAll();
		p_main.add(p, "Center");
		p_main.revalidate();
		p_main.repaint();
	}

	//남은 상품 개수
	public int getItemCount() {
		int cnt = 0;
		for(int i=0; i<names.length; i++) {
			if(!deleted[i]) cnt++;
		}
		return cnt;
	}

	//장바구니 화면 (상품 있을 때)
	public JPanel makeCartPanel() {
		if(getItemCount() == 0) {
			return makeEmptyPanel();     //상품이 없으면 빈 화면
		}

		JPanel p = new JPanel(new BorderLayout(10, 10));
		p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		//상단: 제목 + 무료배송 안내 + 전체선택
		JPanel p_north = new JPanel(new GridLayout(3, 1, 5, 5));
		JLabel lb_title = new JLabel(custName.equals("") ? "장바구니" : custName+"님의 장바구니");
		lb_title.setFont(new Font("Dialog", Font.BOLD, 22));
		lb_free = new JLabel("");
		cb_all = new JCheckBox("전체 선택", true);
		cb_all.addActionListener(this);
		p_north.add(lb_title);
		p_north.add(lb_free);
		p_north.add(cb_all);
		p.add(p_north, "North");

		//중단: 상품 목록 (한 줄 = 상품 하나)
		JPanel p_list = new JPanel(new GridLayout(0, 1, 5, 5));   // 0 = 줄 수 자동

		JPanel p_head = new JPanel(new GridLayout(1, 7));
		p_head.add(new JLabel("선택", JLabel.CENTER));
		p_head.add(new JLabel("이미지", JLabel.CENTER));
		p_head.add(new JLabel("상품정보", JLabel.CENTER));
		p_head.add(new JLabel("상품금액", JLabel.CENTER));
		p_head.add(new JLabel("수량", JLabel.CENTER));
		p_head.add(new JLabel("총 금액", JLabel.CENTER));
		p_head.add(new JLabel("삭제", JLabel.CENTER));
		p_list.add(p_head);

		for(int i=0; i<names.length; i++) {
			if(deleted[i]) continue;    //지운 상품은 건너뛰기

			JPanel p_row = new JPanel(new GridLayout(1, 7, 5, 5));

			cb_item[i] = new JCheckBox("", true);
			cb_item[i].setHorizontalAlignment(JCheckBox.CENTER);
			cb_item[i].addActionListener(this);

			//판매종료 상품은 표시하고 체크 못 하게
			String name = names[i];
			if("판매종료".equals(states[i])) {
				name = "[판매종료] " + names[i];
				cb_item[i].setSelected(false);
				cb_item[i].setEnabled(false);
			}

			//상품 사진 (DB 경로로 불러오기, 파일이 없으면 글자로)
			JLabel lb_img = new JLabel("이미지", JLabel.CENTER);
			if(images[i] != null) {
				ImageIcon icon = new ImageIcon(images[i]);
				if(icon.getIconWidth() > 0) {
					Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
					lb_img = new JLabel(new ImageIcon(img));
				}
			}

			bt_minus[i] = new JButton("-");
			lb_count[i] = new JLabel(" "+counts[i]+" ", JLabel.CENTER);
			bt_plus[i] = new JButton("+");
			bt_minus[i].setMargin(new Insets(0, 0, 0, 0));   // 버튼 여백 없애서 작게
			bt_plus[i].setMargin(new Insets(0, 0, 0, 0));
			JPanel p_cnt = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
			p_cnt.add(bt_minus[i]);
			p_cnt.add(lb_count[i]);
			p_cnt.add(bt_plus[i]);

			lb_total[i] = new JLabel("", JLabel.CENTER);
			bt_del[i] = new JButton("X");
			bt_del[i].setMargin(new Insets(0, 0, 0, 0));
			JPanel p_del = new JPanel(new FlowLayout(FlowLayout.CENTER));
			p_del.add(bt_del[i]);

			p_row.add(cb_item[i]);
			p_row.add(lb_img);
			p_row.add(new JLabel(name));
			p_row.add(new JLabel(prices[i]+"원", JLabel.CENTER));
			p_row.add(p_cnt);
			p_row.add(lb_total[i]);
			p_row.add(p_del);
			p_list.add(p_row);

			bt_minus[i].addActionListener(this);
			bt_plus[i].addActionListener(this);
			bt_del[i].addActionListener(this);
		}
		JPanel p_temp = new JPanel(new BorderLayout());
		p_temp.add(p_list, "North");
		JScrollPane scroll = new JScrollPane(p_temp);   // 상품이 많으면 스크롤
		p.add(scroll, "Center");

		//오른쪽: 결제 요약
		p.add(makeSummaryPanel(), "East");

		calcTotal();    //처음 금액 계산
		return p;
	}

	//오른쪽 결제 요약 (두 화면에서 같이 씀)
	public JPanel makeSummaryPanel() {
		JPanel p_east = new JPanel(new GridLayout(6, 2, 5, 10));
		p_east.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
		lb_sum = new JLabel("0원", JLabel.RIGHT);
		lb_ship = new JLabel("0원", JLabel.RIGHT);
		lb_pay = new JLabel("0원", JLabel.RIGHT);
		lb_pay.setForeground(Color.RED);
		lb_msg = new JLabel("");
		bt_order = new JButton("주문하기");
		p_east.add(new JLabel(" 배송지"));
		if(addr.equals("")) {
			p_east.add(new JLabel("등록해 주세요 ", JLabel.RIGHT));
		}else {
			p_east.add(new JLabel(addr+" ", JLabel.RIGHT));   // 회원 주소
		}
		p_east.add(new JLabel(" 총 상품 금액"));
		p_east.add(lb_sum);
		p_east.add(new JLabel(" 배송비"));
		p_east.add(lb_ship);
		p_east.add(new JLabel(" 결제 예상 금액"));
		p_east.add(lb_pay);
		p_east.add(lb_msg);
		p_east.add(bt_order);
		bt_order.addActionListener(this);

		JPanel p_temp2 = new JPanel(new BorderLayout());
		p_temp2.add(p_east, "North");
		return p_temp2;
	}

	//빈 장바구니 화면 (상품 없을 때)
	public JPanel makeEmptyPanel() {
		JPanel p = new JPanel(new BorderLayout(10, 10));
		p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		JLabel lb_title = new JLabel(custName.equals("") ? "장바구니" : custName+"님의 장바구니");
		lb_title.setFont(new Font("Dialog", Font.BOLD, 22));
		p.add(lb_title, "North");

		JPanel p_center = new JPanel(new GridLayout(2, 1, 10, 10));
		p_center.add(new JLabel("장바구니에 담긴 상품이 없습니다.", JLabel.CENTER));
		JPanel p_btn = new JPanel(new FlowLayout());
		bt_shop = new JButton("쇼핑하러 가기");
		p_btn.add(bt_shop);
		p_center.add(p_btn);
		JPanel p_temp = new JPanel(new BorderLayout());
		p_temp.add(p_center, "North");
		p.add(p_temp, "Center");

		bt_shop.addActionListener(this);

		//오른쪽: 결제 요약 (전부 0원)
		p.add(makeSummaryPanel(), "East");
		bt_order.setEnabled(false);     // 상품이 없으면 주문하기 버튼 회색
		return p;
	}

	//금액 다시 계산
	public void calcTotal() {
		int sum = 0;
		for(int i=0; i<names.length; i++) {
			if(deleted[i]) continue;
			int itemTotal = prices[i] * counts[i];
			lb_total[i].setText(itemTotal+"원");
			if(cb_item[i].isSelected()) {     //체크된 상품만 더하기
				sum = sum + itemTotal;
			}
		}
		int ship = 3000;
		if(sum == 0 || sum >= 30000) {      //3만원 이상이면 무료배송
			ship = 0;
		}
		lb_sum.setText(sum+"원");
		lb_ship.setText(ship+"원");
		lb_pay.setText((sum+ship)+"원");

		if(sum >= 30000) {
			lb_free.setText("무료배송입니다!");
		}else {
			lb_free.setText((30000-sum)+"원 더 담으면 무료배송");
		}
	}

	public void actionPerformed(ActionEvent e) {
		Object obj = e.getSource();

		if(obj == bt_order) {
			if(lb_pay.getText().equals("0원")) {
				lb_msg.setText(" 상품을 선택하세요");
			}else {
				orderItems();          // 주문 처리 (buy에 저장 + 장바구니에서 삭제)
			}
			return;
		}
		if(obj == bt_shop) {
			//장바구니 창을 닫고 회원 메인 화면으로 돌아가기
			Window w = SwingUtilities.getWindowAncestor(p_main);
			if(w != null) w.dispose();
			return;
		}
		if(obj == cb_all) {
			for(int i=0; i<names.length; i++) {
				if(!deleted[i] && cb_item[i].isEnabled()) {
					cb_item[i].setSelected(cb_all.isSelected());
				}
			}
		}

		for(int i=0; i<names.length; i++) {
			if(obj == bt_minus[i]) {
				if(counts[i] > 1) counts[i]--;    //1개 밑으로는 안 줄이기
				lb_count[i].setText(" "+counts[i]+" ");
				updateCount(i);
			}else if(obj == bt_plus[i]) {
				counts[i]++;
				lb_count[i].setText(" "+counts[i]+" ");
				updateCount(i);
			}else if(obj == bt_del[i]) {
				deleted[i] = true;
				deleteItem(i);
				changeView(makeCartPanel());      //목록 다시 그리기
				return;
			}
		}
		calcTotal();
	}

	//테스트용 실행 (실제로는 회원 로그인 후 shopno를 넘겨받아 열림)
	public static void main(String[] args) {
		JFrame f = new JFrame("장바구니");
		CartView1 cv = new CartView1(1);   //테스트용
		f.getContentPane().add(cv.makeCartView());
		f.setSize(1200, 500);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setVisible(true);
	}
}