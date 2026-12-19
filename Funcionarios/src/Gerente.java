public non-sealed class Gerente extends Usuario{
    private final boolean administrador;
    private boolean logado;
    private int quantidadeVendas;
    private double totalVendas;

    public Gerente(String nome,
                   String email,
                   boolean administrador,
                   String senha,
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

    public void realizalogoff(){
        if(logado){
            logado=false;
            System.out.println("Logoff realizado com sucesso!");
        } else {
            System.out.println("Nenhum gerente está logado!");
        }
    }

    public void atualizarVendas(int quantidade, double total) {
        this.quantidadeVendas = quantidade;
        this.totalVendas = total;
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
    public void gerarRelatorioFinanceiro() {

        if (!logado) {
            System.out.println("É necessário realizar login!");
            return;
        }

        System.out.println("\n===== RELATÓRIO FINANCEIRO =====");
        System.out.println("Gerente: " + nome);
        System.out.println("Quantidade de ingressos vendidos: "
                + quantidadeVendas);
        System.out.printf("Faturamento total: R$ %.2f%n", totalVendas);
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
