package classes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VeterinarioDAO {
	Connection con;
	PreparedStatement pst;
	ResultSet rs;
	Conexao banco = new Conexao();
	
	public void inserir(Veterinario veterinario) {
		con = banco.conectar();
		String sql = "insert into veterinarios (id, nome, idade, telefone, usuario, senha) values (null, ?, ?, ?, ?, md5(?))";
		try {
			pst = con.prepareStatement(sql);
			pst.setString(1, veterinario.getNome());
			pst.setInt(2, veterinario.getIdade());
			pst.setString(3, veterinario.getTelefone());
			pst.setString(4, veterinario.getUsuario());
			pst.setString(5, veterinario.getSenha());
			pst.executeUpdate();
		} catch (SQLException e) {
			System.out.println("Erro ao inserir dados no banco: " + e);
		}
	}
	
	public void atualizar(Veterinario veterinario) {
		con = banco.conectar();
		String sql = "update veterinarios set nome=?, idade=?, telefone=? where id=?";
		try {
			pst = con.prepareStatement(sql);
			pst.setString(1, veterinario.getNome());
			pst.setInt(2, veterinario.getIdade());
			pst.setString(3, veterinario.getTelefone());
			pst.setInt(4, veterinario.getId());
			pst.executeUpdate();
		} catch(SQLException e) {
			System.out.println("Erro ao atualizar dados no banco: " + e);
		}
	}
	
	public void deletar(Veterinario veterinario) {
		con = banco.conectar();
		String sql = "delete from veterinarios where id=?";
		try {
			pst = con.prepareStatement(sql);
			pst.setInt(1, veterinario.getId());
			pst.executeUpdate();
		} catch(SQLException e){
			System.out.println("Erro ao deletar dados no banco: " + e);
		}
	}
	
	public ArrayList<Veterinario> getAll() {
		ArrayList<Veterinario> veterinarios = new ArrayList<>();
		con = banco.conectar();
		String sql = "select * from veterinarios";
		try {
			pst = con.prepareStatement(sql);
			rs = pst.executeQuery();
			
			while(rs.next()) {
				Veterinario veterinario = new Veterinario(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getString(5), rs.getString(6));
				veterinarios.add(veterinario);
			}
			
			return veterinarios;
		} catch (SQLException e) {
			System.out.println("Erro ao inserir dados no banco: " + e);
			veterinarios = null;
			return veterinarios;
		}
	}
	
	public Veterinario selecionarPorId(int id) {
		con = banco.conectar();
		Veterinario veterinario = new Veterinario();
		String sql = "select * from veterinarios where id=?";
		try {
			pst = con.prepareStatement(sql);
			pst.setInt(1, id);
			rs = pst.executeQuery();
			
			while(rs.next()) {
				veterinario = new Veterinario(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getString(4), rs.getString(5), rs.getString(6));
			}
			
			return veterinario;
		} catch (SQLException e) {
			System.out.println("Erro ao inserir dados no banco: " + e);
			veterinario = null;
			return veterinario;
		}
	}
	
	public Veterinario autenticar(String usuario, String senha) {
		con = banco.conectar();
	    String sql = "select * from veterinarios where usuario=? and senha=md5(?)";
	    try {
	        pst = con.prepareStatement(sql);
	        pst.setString(1, usuario);
	        pst.setString(2, senha);
	        ResultSet rs = pst.executeQuery();
	        if (rs.next()) {
	            return new Veterinario(rs.getInt("id"), rs.getString("nome"), rs.getInt("idade"), rs.getString("telefone"), rs.getString("usuario"), rs.getString("senha"));
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}

}
