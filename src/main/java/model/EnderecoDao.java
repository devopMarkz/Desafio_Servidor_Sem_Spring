package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EnderecoDao {
	
	private Connection connection = db.ConnectionDb.getConnection();
	
	public void save(Endereco endereco) throws SQLException {
		String sql = "INSERT INTO tb_endereco (cep, logradouro, complemento, unidade, bairro, localidade, uf, estado, regiao, ibge, gia, ddd, siafi) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
		try (PreparedStatement statement = connection.prepareStatement(sql)){
			connection.setAutoCommit(false);
			statement.setString(1, endereco.getCep());
			statement.setString(2, endereco.getLogradouro());
			statement.setString(3, endereco.getComplemento());
			statement.setString(4, endereco.getUnidade());
			statement.setString(5, endereco.getBairro());
			statement.setString(6,  endereco.getLocalidade());
			statement.setString(7,  endereco.getUf());
			statement.setString(8,  endereco.getEstado());
			statement.setString(9,  endereco.getRegiao());
			statement.setString(10,  endereco.getIbge());
			statement.setString(11,  endereco.getGia());
			statement.setString(12,  endereco.getDdd());
			statement.setString(13,  endereco.getSiafi());
			
			statement.executeUpdate();
			connection.commit();
		} catch (Exception e) {
			connection.rollback();
			System.out.println("Query não executada");
		}
	}

}
