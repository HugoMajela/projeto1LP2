package classes;

public class Veterinario {
	private int id;
	private String nome;
	private int idade;
	private String telefone;
	private String usuario;
	private String senha;
	
	public Veterinario(){};
	public Veterinario(int id, String nome, int idade, String telefone, String usuario, String senha){
		this.id = id;
		this.nome = nome;
		this.idade = idade;
		this.telefone = telefone;
		this.usuario = usuario;
		this.senha = senha;
	};
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
}
