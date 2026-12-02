package managementProject;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.*;

import shopingMall.ShopingMallView;

public class LoginView implements ActionListener {

    Connection conn;
    public JPanel p_main;

    // 쇼핑몰 메인 화면과 연결하기 위한 변수
    ShopingMallView parentMallView;

    // 로그인 화면 컴포넌트
    public JLabel lb_login_title;
    public JLabel lb_login_msg;
    public JTextField tf_login_id;
    public JPasswordField tf_login_pw;
    public JButton bt_login_join, bt_login_pwchange, bt_login_ok;

    // 회원가입 화면 컴포넌트
    public JLabel lb_join_title, lb_join_msg;
    public JTextField tf_join_id, tf_join_name, tf_join_age;
    public JPasswordField tf_join_pw;
    public JTextField tf_join_email, tf_join_tel, tf_join_addr;
    public JComboBox<String> cho_join_gen;
    public JComboBox<String> cho_join_yyyy;
    public JComboBox<String> cho_join_mm;
    public JComboBox<String> cho_join_dd;
    public JButton bt_join_ok, bt_join_cancel;

    // 아이디/비밀번호 찾기 화면 컴포넌트
    public JLabel lb_pw_title, lb_pw_msg, lb_pw_result;
    public JTextField tf_pw_name, tf_pw_tel, tf_pw_code;
    public JPasswordField tf_pw_new, tf_pw_new2;
    public JButton bt_pw_send, bt_pw_check, bt_pw_change, bt_pw_cancel;

    public String foundId = "";
    public String authCode = "";
    boolean authOk = false;

    // 기본 생성자
    public LoginView() {
        setDefaultFont();
    }

    // 쇼핑몰 메인 화면과 연결
    public LoginView(Connection conn, ShopingMallView parentMallView) {
        this.conn = conn;
        this.parentMallView = parentMallView;
        setDefaultFont();
    }

    // 단독 테스트용
    public LoginView(Connection conn) {
        this.conn = conn;
        this.parentMallView = null;
        setDefaultFont();
    }

    // 기본 폰트 설정
    private void setDefaultFont() {
        Font font = new Font("맑은 고딕", Font.PLAIN, 14);

        UIManager.put("Label.font", font);
        UIManager.put("Button.font", font);
        UIManager.put("TextField.font", font);
        UIManager.put("PasswordField.font", font);
        UIManager.put("ComboBox.font", font);
    }

    // 로그인 화면을 메인에 반환
    public JPanel makeLoginView() {

        p_main = new JPanel(new BorderLayout());

        p_main.add(makeLoginPanel(), BorderLayout.CENTER);

        setKoreanFont(p_main);

        return p_main;
    }

    // 화면 변경
    public void changeView(JPanel p) {

        p_main.removeAll();

        p_main.add(p, BorderLayout.CENTER);

        setKoreanFont(p_main);

        p_main.revalidate();
        p_main.repaint();
    }

    // 창 크기 바꾸기 (화면마다 크기를 다르게)
    public void setWindowSize(int width, int height) {
        Window w = SwingUtilities.getWindowAncestor(p_main);
        if (w != null) {
            w.setSize(width, height);
        }
    }

    // 로그인 화면
    public JPanel makeLoginPanel() {

        JPanel p = new JPanel(new BorderLayout(10, 10));

        lb_login_title = new JLabel("로그인", JLabel.CENTER);
        lb_login_title.setFont(new Font("맑은 고딕", Font.PLAIN, 20));
        p.add(lb_login_title, BorderLayout.NORTH);

        JPanel p_center = new JPanel(new GridLayout(2, 2, 10, 10));

        tf_login_id = new JTextField();
        tf_login_pw = new JPasswordField();

        p_center.add(new JLabel("ID :"));
        p_center.add(tf_login_id);
        p_center.add(new JLabel("PW :"));
        p_center.add(tf_login_pw);

        JPanel p_temp = new JPanel(new BorderLayout());
        p_temp.add(p_center, BorderLayout.NORTH);

        p.add(p_temp, BorderLayout.CENTER);

        JPanel p_south = new JPanel(new BorderLayout(10, 10));
        JPanel p_west = new JPanel(new GridLayout(1, 2, 5, 5));

        bt_login_join = new JButton("회원가입");
        bt_login_pwchange = new JButton("아이디/비밀번호 찾기");

        p_west.add(bt_login_join);
        p_west.add(bt_login_pwchange);

        lb_login_msg = new JLabel("", JLabel.CENTER);
        bt_login_ok = new JButton("로그인");

        p_south.add(p_west, BorderLayout.WEST);
        // p_south.add(lb_login_msg, BorderLayout.CENTER);   //메시지는 팝업으로 띄워서 화면에서 뺌
        p_south.add(bt_login_ok, BorderLayout.EAST);

        p.add(p_south, BorderLayout.SOUTH);

        bt_login_join.addActionListener(this);
        bt_login_pwchange.addActionListener(this);
        bt_login_ok.addActionListener(this);

        setKoreanFont(p);

        return p;
    }

    // 회원가입 화면
    public JPanel makeJoinPanel() {

        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));   // 위, 왼쪽, 아래, 오른쪽 여백

        lb_join_title = new JLabel("회원가입", JLabel.CENTER);
        p.add(lb_join_title, BorderLayout.NORTH);

        JPanel p_center = new JPanel(new GridLayout(9, 2, 10, 10));

        tf_join_id = new JTextField();
        tf_join_pw = new JPasswordField();

        tf_join_name = new JTextField();
        tf_join_age = new JTextField();
        tf_join_email = new JTextField();
        tf_join_tel = new JTextField();
        tf_join_addr = new JTextField();

        cho_join_gen = new JComboBox<>();
        cho_join_gen.addItem("여");
        cho_join_gen.addItem("남");

        cho_join_yyyy = new JComboBox<>();
        cho_join_mm = new JComboBox<>();
        cho_join_dd = new JComboBox<>();

        for (int i = 2026; i >= 1900; i--) {
            cho_join_yyyy.addItem("" + i);
        }

        for (int i = 1; i <= 12; i++) {
            cho_join_mm.addItem("" + i);
        }

        for (int i = 1; i <= 31; i++) {
            cho_join_dd.addItem("" + i);
        }

        JPanel p_birth = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 2, 0)
        );

        p_birth.add(cho_join_yyyy);
        p_birth.add(cho_join_mm);
        p_birth.add(cho_join_dd);

        p_center.add(new JLabel("ID :"));
        p_center.add(tf_join_id);

        p_center.add(new JLabel("PW :"));
        p_center.add(tf_join_pw);

        p_center.add(new JLabel("회원명 :"));
        p_center.add(tf_join_name);

        p_center.add(new JLabel("성별 :"));
        p_center.add(cho_join_gen);

        p_center.add(new JLabel("나이 :"));
        p_center.add(tf_join_age);

        p_center.add(new JLabel("이메일 :"));
        p_center.add(tf_join_email);

        p_center.add(new JLabel("전화번호 :"));
        p_center.add(tf_join_tel);

        p_center.add(new JLabel("생년월일 :"));
        p_center.add(p_birth);

        p_center.add(new JLabel("주소 :"));
        p_center.add(tf_join_addr);

        JPanel p_temp = new JPanel(new BorderLayout());
        p_temp.add(p_center, BorderLayout.NORTH);

        p.add(p_temp, BorderLayout.CENTER);

        JPanel p_south = new JPanel(new BorderLayout(10, 10));

        bt_join_cancel = new JButton("취소");
        lb_join_msg = new JLabel("", JLabel.CENTER);
        bt_join_ok = new JButton("가입");

        p_south.add(bt_join_cancel, BorderLayout.WEST);
        p_south.add(lb_join_msg, BorderLayout.CENTER);
        p_south.add(bt_join_ok, BorderLayout.EAST);

        p.add(p_south, BorderLayout.SOUTH);

        bt_join_ok.addActionListener(this);
        bt_join_cancel.addActionListener(this);

        setKoreanFont(p);

        return p;
    }

    // 아이디/비밀번호 찾기 화면
    public JPanel makePwPanel() {

        foundId = "";
        authCode = "";
        authOk = false;

        JPanel p = new JPanel(new BorderLayout(10, 10));

        lb_pw_title = new JLabel("아이디/비밀번호 찾기", JLabel.CENTER);
        p.add(lb_pw_title, BorderLayout.NORTH);

        JPanel p_center = new JPanel(new GridLayout(5, 1, 10, 10));

        tf_pw_name = new JTextField();
        tf_pw_tel = new JTextField();
        tf_pw_code = new JTextField();

        tf_pw_new = new JPasswordField();
        tf_pw_new2 = new JPasswordField();

        tf_pw_new.setEnabled(false);
        tf_pw_new2.setEnabled(false);

        bt_pw_send = new JButton("인증번호 받기");
        bt_pw_check = new JButton("확인");

        JPanel row1 = new JPanel(new BorderLayout(5, 5));
        row1.add(new JLabel("회원명 :"), BorderLayout.WEST);
        row1.add(tf_pw_name, BorderLayout.CENTER);

        JPanel row2 = new JPanel(new BorderLayout(5, 5));
        row2.add(new JLabel("전화번호 :"), BorderLayout.WEST);
        row2.add(tf_pw_tel, BorderLayout.CENTER);
        row2.add(bt_pw_send, BorderLayout.EAST);

        JPanel row3 = new JPanel(new BorderLayout(5, 5));
        row3.add(new JLabel("인증번호 :"), BorderLayout.WEST);
        row3.add(tf_pw_code, BorderLayout.CENTER);
        row3.add(bt_pw_check, BorderLayout.EAST);

        JPanel row4 = new JPanel(new BorderLayout(5, 5));
        row4.add(new JLabel("새 비밀번호 :"), BorderLayout.WEST);
        row4.add(tf_pw_new, BorderLayout.CENTER);

        JPanel row5 = new JPanel(new BorderLayout(5, 5));
        row5.add(new JLabel("비밀번호 확인 :"), BorderLayout.WEST);
        row5.add(tf_pw_new2, BorderLayout.CENTER);

        p_center.add(row1);
        p_center.add(row2);
        p_center.add(row3);
        p_center.add(row4);
        p_center.add(row5);

        lb_pw_result = new JLabel("", JLabel.CENTER);

        JPanel p_temp = new JPanel(new BorderLayout(10, 10));
        p_temp.add(p_center, BorderLayout.NORTH);
        p_temp.add(lb_pw_result, BorderLayout.CENTER);

        p.add(p_temp, BorderLayout.CENTER);

        JPanel p_south = new JPanel(new BorderLayout(10, 10));

        bt_pw_cancel = new JButton("돌아가기");
        lb_pw_msg = new JLabel("", JLabel.CENTER);
        bt_pw_change = new JButton("비밀번호 변경");

        p_south.add(bt_pw_cancel, BorderLayout.WEST);
        p_south.add(lb_pw_msg, BorderLayout.CENTER);
        p_south.add(bt_pw_change, BorderLayout.EAST);

        p.add(p_south, BorderLayout.SOUTH);

        bt_pw_send.addActionListener(this);
        bt_pw_check.addActionListener(this);
        bt_pw_change.addActionListener(this);
        bt_pw_cancel.addActionListener(this);

        setKoreanFont(p);

        return p;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object obj = e.getSource();

        if (obj == bt_login_join) {

            changeView(makeJoinPanel());
            setWindowSize(600, 530);      // 회원가입: 가로 넓히고 세로 줄임

        } else if (obj == bt_login_pwchange) {

            changeView(makePwPanel());
            setWindowSize(550, 450);      // 아이디/비밀번호 찾기

        } else if (obj == bt_join_cancel || obj == bt_pw_cancel) {

            changeView(makeLoginPanel());
            setWindowSize(450, 300);      // 로그인: 원래 크기

        } else if (obj == bt_login_ok) {

            try {

                String id = tf_login_id.getText().trim();
                String pw = new String(tf_login_pw.getPassword());

                if (id.equals("") || pw.equals("")) {
                    JOptionPane.showMessageDialog(p_main, "아이디와 비밀번호를 입력해주세요.");
                    return;
                }

                boolean isLoginSuccess = false;
                String name = "";
                boolean isAdmin = false;
                int shopno = 0;

                // 관리자 테이블 조회
                String sqlManager =
                    "select * from manager where id=? and password=?";

                PreparedStatement psManager =
                    conn.prepareStatement(sqlManager);

                psManager.setString(1, id);
                psManager.setString(2, pw);

                ResultSet rsManager = psManager.executeQuery();

                if (rsManager.next()) {

                    name = rsManager.getString("names");

                    String position = rsManager.getString("position");

                    isAdmin = "관리자".equals(
                        position == null ? "" : position.trim()
                    );

                    isLoginSuccess = true;
                }

                rsManager.close();
                psManager.close();

                // 관리자 테이블에 없으면 고객 테이블 조회
                if (!isLoginSuccess) {

                    String sqlCustomer =
                        "select * from customers where id=? and pw=?";

                    PreparedStatement psCustomer =
                        conn.prepareStatement(sqlCustomer);

                    psCustomer.setString(1, id);
                    psCustomer.setString(2, pw);

                    ResultSet rsCustomer = psCustomer.executeQuery();

                    if (rsCustomer.next()) {

                        name = rsCustomer.getString("names");
                        shopno = rsCustomer.getInt("shopno");

                        isAdmin = false;
                        isLoginSuccess = true;
                    }

                    rsCustomer.close();
                    psCustomer.close();
                }

                // 로그인 성공 여부 처리
                if (isLoginSuccess) {

                    lb_login_msg.setText(name + "님 환영합니다!");

                    System.out.println(name + "님 로그인되었습니다.");

                    try {

                        if (parentMallView != null) {

                            parentMallView.loginShopno = shopno;

                            parentMallView.setLoginStateToLogout(
                                name,
                                isAdmin
                            );
                            SwingUtilities.getWindowAncestor(p_main).dispose();

                        } else {

                            System.out.println(
                                "안내: 단독 실행(LoginTest) 모드입니다."
                            );
                        }

                    } catch (Exception ex) {

                        System.out.println(
                            "화면 연동 중 경고: " + ex.getMessage()
                        );
                    }

                    

                } else {

                    JOptionPane.showMessageDialog(p_main, "ID 또는 PW가 틀렸습니다.");  
                }

            } catch (SQLException e1) {

                JOptionPane.showMessageDialog(p_main, "DB 오류: " + e1.getMessage()); 
                e1.printStackTrace();
            }

        } else if (obj == bt_join_ok) {

            try {

                String id = tf_join_id.getText();
                String pw = new String(tf_join_pw.getPassword());
                String name = tf_join_name.getText();
                String gen = (String) cho_join_gen.getSelectedItem();

                int age = Integer.parseInt(tf_join_age.getText());

                String email = tf_join_email.getText();
                String tel = tf_join_tel.getText();

                String birth =
                    cho_join_yyyy.getSelectedItem() + "/"
                    + cho_join_mm.getSelectedItem() + "/"
                    + cho_join_dd.getSelectedItem();

                String addr = tf_join_addr.getText();

                if (id.equals("") || pw.equals("") || name.equals("")) {

                    lb_join_msg.setText(
                        "ID, PW, 회원명은 필수입니다."
                    );
                    return;
                }

                // 고객 테이블 아이디 중복 검사
                String sql1 =
                    "select * from customers where id=?";

                PreparedStatement ps1 = conn.prepareStatement(sql1);
                ps1.setString(1, id);

                ResultSet rs1 = ps1.executeQuery();

                if (rs1.next()) {

                    lb_join_msg.setText("이미 사용 중인 아이디입니다.");

                } else {

                    // 고객 등록
                    String sql2 =
                        "insert into customers "
                        + "(shopno, id, pw, names, gen, age, email, tel, birth, addr, total, grade) "
                        + "values "
                        + "(customers_idx.nextval, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, '브론즈')";

                    PreparedStatement ps2 = conn.prepareStatement(sql2);

                    ps2.setString(1, id);
                    ps2.setString(2, pw);
                    ps2.setString(3, name);
                    ps2.setString(4, gen);
                    ps2.setInt(5, age);
                    ps2.setString(6, email);
                    ps2.setString(7, tel);
                    ps2.setString(8, birth);
                    ps2.setString(9, addr);

                    ps2.executeUpdate();
                    ps2.close();

                    changeView(makeLoginPanel());
                    setWindowSize(450, 300);      // 가입 끝나면 로그인 크기로

                    JOptionPane.showMessageDialog(p_main, "가입 완료! 로그인 해주세요.");   
                }

                rs1.close();
                ps1.close();

            } catch (NumberFormatException e2) {

                lb_join_msg.setText("나이는 숫자로 입력해주세요.");

            } catch (SQLException e2) {

                lb_join_msg.setText("DB 오류: " + e2.getMessage());
            }

        } else if (obj == bt_pw_send) {

            try {

                String name = tf_pw_name.getText();
                String tel = tf_pw_tel.getText();

                if (name.equals("") || tel.equals("")) {

                    lb_pw_msg.setText("회원명과 전화번호를 입력해주세요.");
                    return;
                }

                String sql =
                    "select id from customers where names=? and tel=?";

                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, tel);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    foundId = rs.getString("id");
                    authOk = false;

                    int num = (int) (Math.random() * 900000) + 100000;
                    authCode = "" + num;

                    JOptionPane.showMessageDialog(
                        null,
                        "[쇼핑몰] 인증번호 [" + authCode + "]를 입력해주세요.",
                        "문자 메시지 (" + tel + ")",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    lb_pw_msg.setText("인증번호가 발송되었습니다.");

                } else {

                    foundId = "";
                    authCode = "";

                    lb_pw_msg.setText("일치하는 회원 정보가 없습니다.");
                }

                rs.close();
                ps.close();

            } catch (SQLException e3) {

                lb_pw_msg.setText("DB 오류: " + e3.getMessage());
            }

        } else if (obj == bt_pw_check) {

            if (authCode.equals("")) {

                lb_pw_msg.setText("먼저 인증번호를 받아주세요.");

            } else if (tf_pw_code.getText().equals(authCode)) {

                authOk = true;

                lb_pw_result.setText(
                    "인증 완료! 회원님의 아이디는 "
                    + foundId + " 입니다."
                );

                lb_pw_msg.setText("새 비밀번호를 입력하세요.");

                tf_pw_new.setEnabled(true);
                tf_pw_new2.setEnabled(true);

            } else {

                lb_pw_msg.setText("인증번호가 틀렸습니다.");
            }

        } else if (obj == bt_pw_change) {

            try {

                if (!authOk) {

                    lb_pw_msg.setText("먼저 전화번호 인증을 해주세요.");
                    return;
                }

                String newPw =
                    new String(tf_pw_new.getPassword());

                String newPw2 =
                    new String(tf_pw_new2.getPassword());

                if (newPw.equals("") || newPw2.equals("")) {

                    lb_pw_msg.setText("새 비밀번호를 입력해주세요.");
                    return;
                }

                if (!newPw.equals(newPw2)) {

                    lb_pw_msg.setText("비밀번호가 일치하지 않습니다.");
                    return;
                }

                // 인증된 아이디의 비밀번호 변경
                String sql =
                    "update customers set pw=? where id=?";

                PreparedStatement ps = conn.prepareStatement(sql);

                ps.setString(1, newPw);
                ps.setString(2, foundId);

                ps.executeUpdate();
                ps.close();

                changeView(makeLoginPanel());
                setWindowSize(450, 300);      // 비밀번호 바꾸면 로그인 크기로

                JOptionPane.showMessageDialog(p_main, "비밀번호가 변경되었습니다.");   

            } catch (SQLException e4) {

                lb_pw_msg.setText("DB 오류: " + e4.getMessage());
            }
        }
    }

    // Swing 컴포넌트 전체에 한글 폰트 적용
    public void setKoreanFont(Component component) {

        Font font = new Font("맑은 고딕", Font.PLAIN, 14);

        component.setFont(font);

        if (component instanceof Container) {

            Container container = (Container) component;

            for (Component c : container.getComponents()) {
                setKoreanFont(c);
            }
        }

        // 화면 제목은 20pt 유지
        if (component == lb_login_title
                || component == lb_join_title
                || component == lb_pw_title) {

            component.setFont(
                new Font("맑은 고딕", Font.PLAIN, 20)
            );
        }
    }
}