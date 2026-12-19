public non-sealed class Vendedor extends Usuario{

    private final boolean administrador;
    private boolean logado;
    private int quantidadeVendas;
    private double totalVendas;

    public Vendedor(String nome,
                    String email,
                    String senha,
                    boolean administrador,
                    boolean logado,
                    int quantidadeVendas,
                    double totalVendas) {
        super(nome, email, senha);
        this.administrador = administrador;
        this.logado = logado;
        this.quantidadeVendas = quantidadeVendas;
        this.totalVendas = totalVendas;
    }

    public void realizaLogin(String email, String senha){

        if(email.equals(this.email) && this.senha.equals(senha) && (this.administrador)){
            logado=true;
            System.out.print("Login realizado com Sucesso!");
        }else{
            System.out.println("Login ou senha incorretos!");
        }
    }

    public void realizalogoffVend(){
        if(logado){
            logado=false;
            System.out.println("Logoff realizado com sucesso!");
        } else {
            System.out.println("Nenhum vendedor está logado!");
        }
    }
    public void registrarVenda(double valor) {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        quantidadeVendas++;
        totalVendas += valor;

        System.out.println("Venda registrada com sucesso!");
    }
    public void consultarVendas() {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        System.out.println("\n===== CONSULTA DE VENDAS =====");
        System.out.println("Quantidade de vendas: " + quantidadeVendas);
        System.out.printf("Total vendido: R$ %.2f%n", totalVendas);
    }

    public int getQuantidadeVendas() {
        return quantidadeVendas;
    }

    public double getTotalVendas() {
        return totalVendas;
    }

    // Alterar dados
    public void alterarDados(String novoNome, String novoEmail) {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        this.nome = novoNome;
        this.email = novoEmail;

        System.out.println("Dados alterados com sucesso!");
    }

    // Alterar senha
    public void alterarSenha(String senhaAtual, String novaSenha) {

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
}
