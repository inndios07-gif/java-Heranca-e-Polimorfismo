public non-sealed class ticketHalf extends Ticket{

        private boolean student;

    public ticketHalf(double valor, String nameFilm, boolean legend, boolean student) {
        super(valor, nameFilm, String.valueOf(legend));
        this.student = student;
    }
    public boolean isStudent() {
        return student;
    }

    @Override
    public double getvalorTicket() {

        if (!isStudent()) {
            System.out.println("Você não tem direito a Meia Entrada");
        } else {
            return getValor() / 2;
        }

    }
}
