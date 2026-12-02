
package shopingMall;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class MyPageView extends JPanel {

    private static final long serialVersionUID = 1L;

    private Connection conn;
    private int shopno;
    private ShopingMallView parent;

    private JLabel lblShopno;
    private JTextField tfId;
    private JTextField tfName;
    private JPasswordField tfPw;
    private JTextField tfEmail;
    private JTextField tfTel;
    private JTextField tfBirth;
    private JTextField tfAddr;

    private JTable orderTable;
    private DefaultTableModel orderModel;

    private JTable questTable;
    private DefaultTableModel questModel;

    public MyPageView(Connection conn, int shopno, ShopingMallView parent) {

        this.conn = conn;
        this.shopno = shopno;
        this.parent = parent;

        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // 상단 영역
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);

        JButton btnBack = new JButton("← 쇼핑몰로 돌아가기");
        btnBack.setFocusPainted(false);

        btnBack.addActionListener(e -> {
            if (parent != null) {
                parent.goHome();
            }
        });

        topPanel.add(btnBack, BorderLayout.WEST);

        JLabel title = new JLabel("마이페이지", SwingConstants.CENTER);
        title.setFont(new Font("맑은 고딕", Font.BOLD, 25));

        topPanel.add(title, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // 중앙 영역
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(Color.WHITE);

        JPanel memberPanel = createMemberPanel();
        JPanel orderPanel = createOrderPanel();
        JPanel questPanel = createQuestPanel();

        // 회원정보 / 주문내역 / 문의내역
        JPanel contentPanel = new JPanel(new GridLayout(3, 1, 0, 15));
        contentPanel.setBackground(Color.WHITE);

        contentPanel.add(memberPanel);
        contentPanel.add(orderPanel);
        contentPanel.add(questPanel);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

       

        // 데이터 조회
        loadMemberInfo();
        loadOrders();
        loadQuests();
    }

    // 회원 정보 화면
    private JPanel createMemberPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("회원 정보"));

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lblShopno = new JLabel();

        tfId = new JTextField();
        tfId.setEditable(false);

        tfName = new JTextField();
        tfPw = new JPasswordField();
        tfEmail = new JTextField();
        tfTel = new JTextField();
        tfBirth = new JTextField();
        tfAddr = new JTextField();

        addFormRow(formPanel, "회원번호", lblShopno);
        addFormRow(formPanel, "아이디", tfId);
        addFormRow(formPanel, "이름", tfName);
        addFormRow(formPanel, "새 비밀번호", tfPw);
        addFormRow(formPanel, "이메일", tfEmail);
        addFormRow(formPanel, "전화번호", tfTel);
        addFormRow(formPanel, "생년월일", tfBirth);

        panel.add(formPanel, BorderLayout.CENTER);

        JPanel addressPanel = new JPanel(new BorderLayout(10, 0));
        addressPanel.setBackground(Color.WHITE);
        addressPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        addressPanel.add(new JLabel("주소"), BorderLayout.WEST);
        addressPanel.add(tfAddr, BorderLayout.CENTER);

        JButton btnUpdate = new JButton("회원 정보 수정");
        btnUpdate.addActionListener(e -> updateMemberInfo());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnUpdate);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.add(addressPanel, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void addFormRow(JPanel panel, String title,
            java.awt.Component component) {

        JLabel label = new JLabel(title);
        label.setFont(new Font("맑은 고딕", Font.PLAIN, 13));

        panel.add(label);
        panel.add(component);
    }

    // 회원 정보 조회
    private void loadMemberInfo() {

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "데이터베이스 연결이 없습니다.");
            return;
        }

        String sql =
            "SELECT shopno, id, names, email, tel, birth, addr " +
            "FROM customers WHERE shopno = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, shopno);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    lblShopno.setText(String.valueOf(rs.getInt("shopno")));
                    tfId.setText(rs.getString("id"));
                    tfName.setText(rs.getString("names"));
                    tfEmail.setText(rs.getString("email"));
                    tfTel.setText(rs.getString("tel"));
                    tfBirth.setText(rs.getString("birth"));
                    tfAddr.setText(rs.getString("addr"));

                    tfPw.setText("");

                } else {
                    JOptionPane.showMessageDialog(this,
                            "회원 정보를 찾을 수 없습니다.");
                }
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "회원 정보 조회 실패: " + e.getMessage());
        }
    }

    // 회원 정보 수정
    private void updateMemberInfo() {

        String name = tfName.getText().trim();
        String pw = new String(tfPw.getPassword()).trim();
        String email = tfEmail.getText().trim();
        String tel = tfTel.getText().trim();
        String birth = tfBirth.getText().trim();
        String addr = tfAddr.getText().trim();

        if (name.length() == 0) {
            JOptionPane.showMessageDialog(this, "이름을 입력해주세요.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "회원 정보를 수정하시겠습니까?",
                "회원 정보 수정",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        String sql;

        if (pw.length() == 0) {

            sql =
                "UPDATE customers SET names=?, email=?, tel=?, birth=?, addr=? " +
                "WHERE shopno=?";

        } else {

            sql =
                "UPDATE customers SET names=?, pw=?, email=?, tel=?, birth=?, addr=? " +
                "WHERE shopno=?";
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            int index = 1;

            ps.setString(index++, name);

            if (pw.length() > 0) {
                ps.setString(index++, pw);
            }

            ps.setString(index++, email);
            ps.setString(index++, tel);
            ps.setString(index++, birth);
            ps.setString(index++, addr);
            ps.setInt(index++, shopno);

            int result = ps.executeUpdate();

            if (result > 0) {

                JOptionPane.showMessageDialog(this,
                        "회원 정보가 수정되었습니다.");

                tfPw.setText("");

                if (parent != null && parent.lblCustomerName != null) {
                    parent.lblCustomerName.setText(name + "님");
                }

            } else {

                JOptionPane.showMessageDialog(this,
                        "수정된 정보가 없습니다.");
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "회원 정보 수정 실패: " + e.getMessage());
        }
    }

 // 주문 내역 화면
    private JPanel createOrderPanel() {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("주문 내역"));

        String[] columns = {
        	    "선택", "주문번호", "상품명", "가격",
        	    "수량", "주문상태", "비고", "상품번호"
        	};

        	orderModel = new DefaultTableModel(columns, 0) {

        	    @Override
        	    public boolean isCellEditable(int row, int column) {
        	        return column == 0;
        	    }

        	    @Override
        	    public Class<?> getColumnClass(int column) {
        	        if (column == 0) {
        	            return Boolean.class;
        	        }
        	        return Object.class;
        	    }
        	};

        	orderTable = new JTable(orderModel);
        	// 체크박스 열 너비 고정
        	orderTable.getColumnModel()
        	    .getColumn(0).setPreferredWidth(50);

        	orderTable.getColumnModel()
        	    .getColumn(0).setMinWidth(50);

        	orderTable.getColumnModel()
        	    .getColumn(0).setMaxWidth(60);
        	
        orderTable.setRowHeight(30);
        orderTable.getTableHeader().setReorderingAllowed(false);

        // 상품번호 열 숨기기
        TableColumn pidColumn =
        	    orderTable.getColumnModel().getColumn(7);

        	orderTable.removeColumn(pidColumn);

        JScrollPane tableScroll = new JScrollPane(orderTable);
        tableScroll.setPreferredSize(new Dimension(700, 180));

        panel.add(tableScroll, BorderLayout.CENTER);

        // 리뷰 쓰기 버튼
        JButton btnReview = new JButton("리뷰 쓰기");
        btnReview.setFocusPainted(false);

        btnReview.addActionListener(e -> openReviewWrite());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnReview);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // 주문 내역 조회
 // 주문 내역 조회
    private void loadOrders() {

        if (conn == null) {
            return;
        }

        orderModel.setRowCount(0);

        String sql =
            "SELECT b.bid, b.pid, p.pname, p.price, " +
            "b.count, b.state, b.note " +
            "FROM buy b " +
            "LEFT JOIN product p ON b.pid = p.pid " +
            "WHERE b.shopno = ? " +
            "ORDER BY b.bid DESC";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, shopno);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Object[] row = {
                        false,
                        rs.getInt("bid"),
                        rs.getString("pname"),
                        rs.getInt("price"),
                        rs.getInt("count"),
                        rs.getString("state"),
                        rs.getString("note"),
                        rs.getInt("pid")
                    };

                    orderModel.addRow(row);
                }
            }

            if (orderModel.getRowCount() == 0) {

                orderModel.addRow(new Object[] {
                    false, "-", "주문 내역이 없습니다.",
                    "-", "-", "-", "-", 0
                });
            }

        } catch (SQLException e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(this,
                    "주문 내역 조회 실패: " + e.getMessage());
        }
    }
 // 문의 내역 화면
    private JPanel createQuestPanel() {

        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("문의 내역"));

        String[] columns = {
            "선택", "문의번호", "상품번호", "문의유형", "문의내용", "답변"
        };

        questModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }

            @Override
            public Class<?> getColumnClass(int column) {
                return column == 0 ? Boolean.class : Object.class;
            }
        };

        questTable = new JTable(questModel);
        questTable.setRowHeight(35);
        questTable.getTableHeader().setReorderingAllowed(false);
        questTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        questTable.getColumnModel().getColumn(0).setMinWidth(50);
        questTable.getColumnModel().getColumn(0).setMaxWidth(60);
        questTable.getColumnModel().getColumn(1).setPreferredWidth(70);
        questTable.getColumnModel().getColumn(2).setPreferredWidth(70);
        questTable.getColumnModel().getColumn(3).setPreferredWidth(110);
        questTable.getColumnModel().getColumn(4).setPreferredWidth(300);
        questTable.getColumnModel().getColumn(5).setPreferredWidth(300);
        questTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = questTable.rowAtPoint(e.getPoint());

                    if (row >= 0) {
                        openQuestDetail(row);
                    }
                }
            }
        });

        JScrollPane tableScroll = new JScrollPane(questTable);
        tableScroll.setPreferredSize(new Dimension(700, 180));
        panel.add(tableScroll, BorderLayout.CENTER);

        // 문의 목록 우측 하단 버튼
        JButton btnEdit = new JButton("수정");
        JButton btnDelete = new JButton("삭제");
        JButton btnQuest = new JButton("문의하기");

        btnEdit.setFocusPainted(false);
        btnDelete.setFocusPainted(false);
        btnQuest.setFocusPainted(false);

        btnEdit.addActionListener(e -> editSelectedQuest());
        btnDelete.addActionListener(e -> deleteSelectedQuests());
        btnQuest.addActionListener(e -> openQuestWrite());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnQuest);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    // 문의 내역 조회
    private void loadQuests() {

        if (conn == null) {
            return;
        }

        questModel.setRowCount(0);

        String sql =
            "SELECT QID, PID, QCATE, QUEST, ANSWER " +
            "FROM QUEST " +
            "WHERE SHOPNO = ? " +
            "ORDER BY QID DESC";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, shopno);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String answer = rs.getString("ANSWER");
                    if (answer == null || answer.trim().isEmpty()) {
                        answer = "답변 대기";
                    }

                    Object[] row = {
                        false,
                        rs.getInt("QID"),
                        rs.getInt("PID"),
                        rs.getString("QCATE"),
                        rs.getString("QUEST"),
                        answer
                    };
                    questModel.addRow(row);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "문의 내역 조회 실패: " + e.getMessage());
        }
    }

    // 장바구니 화면 연결
    private void openCart() {

        JFrame cartFrame = new JFrame("장바구니");

        CartView1 cartView = new CartView1(conn, shopno);

        cartFrame.getContentPane().add(cartView.makeCartView());

        cartFrame.setSize(1250, 500);
        cartFrame.setLocationRelativeTo(parent);
        cartFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        cartFrame.setVisible(true);
    }
 // 리뷰 작성 창 열기
    private void openReviewWrite() {

        // 편집 중인 체크박스 값 반영
        if (orderTable.isEditing()) {
            orderTable.getCellEditor().stopCellEditing();
        }

        int selectedRow = -1;
        int count = 0;

        for (int i = 0; i < orderModel.getRowCount(); i++) {

            Boolean checked = (Boolean) orderModel.getValueAt(i, 0);

            if (Boolean.TRUE.equals(checked)) {
                selectedRow = i;
                count++;
            }
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(this,
                    "리뷰를 작성할 주문을 선택해주세요.");
            return;
        }

        if (count > 1) {
            JOptionPane.showMessageDialog(this,
                    "한 번에 하나의 상품만 선택해주세요.");
            return;
        }

        int pid = (int) orderModel.getValueAt(selectedRow, 7);

        String pname = String.valueOf(
                orderModel.getValueAt(selectedRow, 2));

        ReviewWriteView reviewView =
                new ReviewWriteView(conn, shopno, pid, pname);

        reviewView.setLocationRelativeTo(parent);
        reviewView.setVisible(true);
    }
    
 // 문의 작성 창 열기: 주문 체크박스와 별개로 상품을 직접 선택
    private void openQuestWrite() {

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "데이터베이스 연결이 없습니다.");
            return;
        }

        JComboBox<ProductChoice> cbProduct = new JComboBox<>();

        // 현재 로그인한 회원(shopno)이 실제로 주문한 상품만 조회
        // DISTINCT를 사용해 같은 상품을 여러 번 주문했어도 목록에는 한 번만 표시
        String productSql =
            "SELECT DISTINCT p.pid, p.pname " +
            "FROM buy b " +
            "INNER JOIN product p ON b.pid = p.pid " +
            "WHERE b.shopno = ? " +
            "ORDER BY p.pname";

        try (PreparedStatement ps = conn.prepareStatement(productSql)) {
            ps.setInt(1, shopno);
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    cbProduct.addItem(new ProductChoice(
                            rs.getInt("pid"), rs.getString("pname")));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "상품 목록을 불러오지 못했습니다: " + e.getMessage());
            return;
        }

        if (cbProduct.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "문의할 수 있는 상품이 없습니다.");
            return;
        }

        String[] categories = {
        	    "계정", "배송", "주문/결제", "환불"
        	};

        	JComboBox<String> cbCategory = new JComboBox<>(categories);
        JTextArea taContent = new JTextArea(7, 30);
        taContent.setLineWrap(true);
        taContent.setWrapStyleWord(true);
        taContent.setFont(new Font("맑은 고딕", Font.PLAIN, 13));

        JPanel form = new JPanel(new BorderLayout(8, 8));
        JPanel top = new JPanel(new GridLayout(2, 2, 8, 8));
        top.add(new JLabel("문의 상품"));
        top.add(cbProduct);
        top.add(new JLabel("문의 유형"));
        top.add(cbCategory);
        form.add(top, BorderLayout.NORTH);
        form.add(new JScrollPane(taContent), BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(
                this, form, "상품 문의 작성",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        ProductChoice selectedProduct = (ProductChoice) cbProduct.getSelectedItem();
        String content = taContent.getText().trim();

        if (selectedProduct == null) {
            JOptionPane.showMessageDialog(this, "문의할 상품을 선택해주세요.");
            return;
        }
        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "문의 내용을 입력해주세요.");
            return;
        }

        String insertSql =
            "INSERT INTO QUEST (QID, PID, SHOPNO, QCATE, QUEST, ANSWER) " +
            "SELECT NVL(MAX(QID), 0) + 1, ?, ?, ?, ?, NULL FROM QUEST";

        try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
            ps.setInt(1, selectedProduct.pid);
            ps.setInt(2, shopno);
            ps.setString(3, (String) cbCategory.getSelectedItem());
            ps.setString(4, content);

            int inserted = ps.executeUpdate();
            if (inserted > 0) {
                JOptionPane.showMessageDialog(this, "문의가 등록되었습니다.");
                loadQuests();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "문의 등록 실패: " + e.getMessage());
        }
    }

    // 문의 체크박스에서 선택된 행의 모델 인덱스 반환
    private java.util.List<Integer> getSelectedQuestRows() {

        if (questTable.isEditing()) {
            questTable.getCellEditor().stopCellEditing();
        }

        java.util.List<Integer> selectedRows = new java.util.ArrayList<>();
        for (int i = 0; i < questModel.getRowCount(); i++) {
            if (Boolean.TRUE.equals(questModel.getValueAt(i, 0))) {
                selectedRows.add(i);
            }
        }
        return selectedRows;
    }

    // 선택한 문의 수정
    private void editSelectedQuest() {

        java.util.List<Integer> selectedRows = getSelectedQuestRows();
        if (selectedRows.size() != 1) {
            JOptionPane.showMessageDialog(this,
                    "수정할 문의를 하나만 선택해주세요.");
            return;
        }

        int row = selectedRows.get(0);
        int qid = Integer.parseInt(String.valueOf(questModel.getValueAt(row, 1)));
        String oldCategory = String.valueOf(questModel.getValueAt(row, 3));
        String oldContent = String.valueOf(questModel.getValueAt(row, 4));

        String[] categories = {
        	    "계정", "배송", "주문/결제", "환불"
        	};

        	JComboBox<String> cbCategory = new JComboBox<>(categories);
        	cbCategory.setSelectedItem(oldCategory);

        JTextArea taContent = new JTextArea(oldContent, 7, 30);
        taContent.setLineWrap(true);
        taContent.setWrapStyleWord(true);

        JPanel form = new JPanel(new BorderLayout(8, 8));
        form.add(cbCategory, BorderLayout.NORTH);
        form.add(new JScrollPane(taContent), BorderLayout.CENTER);

        int result = JOptionPane.showConfirmDialog(
                this, form, "문의 수정",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String content = taContent.getText().trim();
        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "문의 내용을 입력해주세요.");
            return;
        }

        String sql = "UPDATE QUEST SET QCATE = ?, QUEST = ? WHERE QID = ? AND SHOPNO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, (String) cbCategory.getSelectedItem());
            ps.setString(2, content);
            ps.setInt(3, qid);
            ps.setInt(4, shopno);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "문의가 수정되었습니다.");
                loadQuests();
            } else {
                JOptionPane.showMessageDialog(this, "수정할 문의를 찾을 수 없습니다.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "문의 수정 실패: " + e.getMessage());
        }
    }

    // 선택한 문의 삭제 (여러 건 선택 가능)
    private void deleteSelectedQuests() {

        java.util.List<Integer> selectedRows = getSelectedQuestRows();
        if (selectedRows.isEmpty()) {
            JOptionPane.showMessageDialog(this, "삭제할 문의를 선택해주세요.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "선택한 문의 " + selectedRows.size() + "건을 삭제하시겠습니까?",
                "문의 삭제", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM QUEST WHERE QID = ? AND SHOPNO = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int deleted = 0;
            for (Integer row : selectedRows) {
                int qid = Integer.parseInt(String.valueOf(questModel.getValueAt(row, 1)));
                ps.setInt(1, qid);
                ps.setInt(2, shopno);
                deleted += ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, deleted + "건의 문의가 삭제되었습니다.");
            loadQuests();

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "문의 삭제 실패: " + e.getMessage());
        }
    }

    // 상품 콤보박스에 표시할 상품 정보
    private static class ProductChoice {
        private int pid;
        private String pname;

        ProductChoice(int pid, String pname) {
            this.pid = pid;
            this.pname = pname;
        }

        @Override
        public String toString() {
            return pname + " (상품번호: " + pid + ")";
        }
    }
    private void openQuestDetail(int viewRow) {

        int row = questTable.convertRowIndexToModel(viewRow);

        String category = String.valueOf(questModel.getValueAt(row, 3));
        String question = String.valueOf(questModel.getValueAt(row, 4));
        String answer = String.valueOf(questModel.getValueAt(row, 5));

        JTextArea taQuestion = new JTextArea(question, 5, 40);
        taQuestion.setLineWrap(true);
        taQuestion.setWrapStyleWord(true);
        taQuestion.setEditable(false);

        JTextArea taAnswer = new JTextArea(answer, 5, 40);
        taAnswer.setLineWrap(true);
        taAnswer.setWrapStyleWord(true);
        taAnswer.setEditable(false);

        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 10));

        JPanel questionPanel = new JPanel(new BorderLayout(5, 5));
        questionPanel.add(new JLabel("문의 내용"), BorderLayout.NORTH);
        questionPanel.add(new JScrollPane(taQuestion), BorderLayout.CENTER);

        JPanel answerPanel = new JPanel(new BorderLayout(5, 5));
        answerPanel.add(new JLabel("답변 내용"), BorderLayout.NORTH);
        answerPanel.add(new JScrollPane(taAnswer), BorderLayout.CENTER);

        panel.add(questionPanel);
        panel.add(answerPanel);

        JOptionPane.showMessageDialog(
            this,
            panel,
            "문의 상세보기 - " + category,
            JOptionPane.INFORMATION_MESSAGE
        );
    }

}
