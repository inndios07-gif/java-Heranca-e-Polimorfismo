public non-sealed class ticketFamily extends Ticket{

      private int person;

    public ticketFamily(double valor, String nameFilm, boolean legend, int person) {
        super(valor, nameFilm, String.valueOf(legend));
        this.person = person;
    }

    public double Descont() {
        double desconto = ((getValor() * person) * 5) / 100;
        return desconto;
    }

    @Override
    public double getvalorTicket() {

        double total = getValor() * person;

        if (person > 3) {
            total = total - Descont();
        }else{
            System.out.println("Para desconto maior que três pessoas");
        }

        return total;
    }
}
