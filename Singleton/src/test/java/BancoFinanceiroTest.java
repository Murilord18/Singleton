import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class BancoFinanceiroTest {
    @Test
    public void deveRetornarNomeBanco() {
        BancoFinanceiro.getInstance().setNomeBanco("Banco do Brasil");
        assertEquals("Banco do Brasil", BancoFinanceiro.getInstance().getNomeBanco());
    }

    @Test
    public void deveRetornarAgencia() {
        BancoFinanceiro.getInstance().setAgencia("0001-SP");
        assertEquals("0001-SP", BancoFinanceiro.getInstance().getAgencia());
    }

    @Test
    public void deveRetornarUsuarioLogado() {
        BancoFinanceiro.getInstance().setUsuarioLogado("joao.silva");
        assertEquals("joao.silva", BancoFinanceiro.getInstance().getUsuarioLogado());
    }

    @Test
    public void deveRetornarSaldo() {
        BancoFinanceiro.getInstance().setSaldo(1500.00);
        assertEquals(1500.00, BancoFinanceiro.getInstance().getSaldo());
    }

    @Test
    public void deveRetornarMesmaInstancia() {
        BancoFinanceiro instancia1 = BancoFinanceiro.getInstance();
        BancoFinanceiro instancia2 = BancoFinanceiro.getInstance();
        assertSame(instancia1, instancia2);
    }
}
