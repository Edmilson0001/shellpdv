package pdv;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.SQLException;

import pdv.Conexao;
class Validadorteste {

	@Test
	public void testeCPFValido() {
		assertTrue(validador.isCPFValido("05815691305"));
	}
	
	@Test
	public void testeCPFInvalido() {
		assertFalse(validador.isCPFValido("123"),"Não pode ser curto");
	}
	
	@Test
	public void testeNomeInvalido() {
		String nome = "Denis123";
		assertFalse(nome.matches("^[A-Za-z\\s]+$"));
	}
	@Test
	public void testeConexaoBanco() {
		Connection conn = Conexao.conectar();
		assertNotNull(conn,"A conexao falhou");
		try {
			assertFalse(conn.isClosed());
			conn.close();
		}catch(SQLException e) {
			fail("Erro ao fechar conexão:"+e.getMessage());
		}
		
	}		
		@Test
		public void testCalculoDesconto() {
			double valorCompra = 100;
			double valorComDesconto = CalculadoraVenda.calcular(valorCompra, 5000);
			assertEquals(90.00,valorComDesconto,0.001,"O desconto falhou");
		}
		
	}
