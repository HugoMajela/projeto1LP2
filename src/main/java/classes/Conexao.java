package classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	Connection con;
	
	public Connection conectar() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/clinica?useTimezone=true&serverTimezone=UTC", "root", "12345678");
			return con;
		} catch (ClassNotFoundException | SQLException e) {
			System.out.println("Erro: " + e);
			return con;
		}
	}
	
	public void desconectar() {
		try {
			con.close();
			con = null;
		} catch (SQLException e) {
			System.out.println("Erro: " + e);
			con = null;
		}
	}
}
