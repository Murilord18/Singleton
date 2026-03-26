public class BancoFinanceiro {

    private BancoFinanceiro() {}

    private static BancoFinanceiro instance = new BancoFinanceiro();

    public static BancoFinanceiro getInstance() {
        return instance;
    }

    private String nomeBanco;
    private String agencia;
    private String usuarioLogado;
    private double saldo;

    public String getNomeBanco() {
        return nomeBanco;
    }

    public void setNomeBanco(String nomeBanco) {
        this.nomeBanco = nomeBanco;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getUsuarioLogado() {
        return usuarioLogado;
    }

    public void setUsuarioLogado(String usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}