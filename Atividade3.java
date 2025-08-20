package atividades20do08de2025;

public class Atividade3 {
	int id;
	String nome;
	int password;
	String permissão;
	String usuario;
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
	public int getPassword() {
		return password;
	}
	public void setPassword(int password) {
		this.password = password;
	}
	public String getPermissão() {
		return permissão;
	}
	public void setPermissão(String permissão) {
		this.permissão = permissão;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public void exibirUsuario() {
		System.out.println("O ID é: " + id);
		System.out.println("O nome é: " + nome);
		System.out.println("A senha é: " + password);
		System.out.println("A permissão é: " + permissão);
		System.out.println("O usuário é: " + usuario);


	}
}
		
		
		
		
		
		
		
		
		
