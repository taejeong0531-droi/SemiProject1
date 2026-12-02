package managementProject;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.JPanel;

public class LoginTest extends Frame {

	JPanel p_main;
	Connection conn;

	public LoginTest() {
		super("관리 프로그램");

		//DB 연결은 main에서 한 번만
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url="jdbc:oracle:thin:@localhost:1521:xe";
			String user="scott";
			String pwd="1234";
			conn = DriverManager.getConnection(url,user,pwd);
		}catch(ClassNotFoundException e) {
			System.out.println("드라이버 경로 오타남");
		}catch(SQLException e) {
			System.out.println("DB오류:"+e.getMessage());
		}

		//패널받기
		LoginView lv = new LoginView(conn);
		p_main = lv.makeLoginView();
		this.add(p_main);

		this.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});
	}
	public Insets getInsets() {
		return new  Insets(40,30,10,10);
		
	}

	public void main() {
		LoginTest lt = new LoginTest();
		lt.setSize(500, 500);
		lt.setVisible(true);
	}
}
