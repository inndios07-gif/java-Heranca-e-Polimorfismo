public non-sealed class Atendente extends Usuario{

    private final boolean administrador = false;

    private boolean logado;

   private double valorcaixa;

   private int quantidadePago;

    public Atendente(String nome, String email, String senha, boolean logado, double valorcaixa, int quantidadePago) {
        super(nome, email, senha);
        this.logado = logado;
        this.valorcaixa = valorcaixa;
        this.quantidadePago=quantidadePago;
    }
    public void realizaLoginAtend(String email, String senha){

        if(email.equals(this.email) && this.senha.equals(senha) && (!this.administrador)){
            logado=true;
            System.out.print("Login realizado com Sucesso!");
        }else{
            System.out.println("Login ou senha incorretos!");
        }
    }

    public void realizalogoffAtend(){
        if(logado){
            logado=false;
            System.out.println("Logoff realizado com sucesso!");
        } else {
            System.out.println("Nenhum atendente está logado!");
        }
    }
    public void alterarDadosAtend(String novoNome, String novoEmail) {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        this.nome = novoNome;
        this.email = novoEmail;

        System.out.println("Dados alterados com sucesso!");
    }

    // Alterar senha
    public void alterarSenhaAtend(String senhaAtual, String novaSenha) {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        if (this.senha.equals(senhaAtual)) {
            this.senha = novaSenha;
            System.out.println("Senha alterada com sucesso!");
        } else {
            System.out.println("Senha atual incorreta!");
        }
    }

    public void receberPagamentos(double valor) {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        this.quantidadePago++;
        this.valorcaixa += valor;

        System.out.println("Pagamento recebido com sucesso!");
        System.out.printf("Valor em caixa: R$ %.2f%n", valorcaixa);
    }

    public void fecharCaixa() {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        System.out.println("\n===== FECHAMENTO DE CAIXA =====");

        System.out.printf("Total em caixa: R$ %.2f%n", valorcaixa);

        this.valorcaixa = 0.0;
        this.quantidadePago= 0;

        System.out.println("Caixa fechado com sucesso!");
    }
    public void consultarPagamentos() {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        System.out.println("\n===== CONSULTA DE PAGAMENTOS =====");
        System.out.println("Quantidade de Pagamentos: " + quantidadePago);
        System.out.printf("Total Pago: R$ %.2f%n", valorcaixa);
    }
}
