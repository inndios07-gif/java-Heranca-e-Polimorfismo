public sealed abstract class Ticket permits ticketHalf, ticketFamily{

    protected double valor;
    protected  String nameFilm;
    protected String legend;

    public Ticket(double valor, String nameFilm, String legend) {
        this.valor = valor;
        this.nameFilm = nameFilm;
        this.legend = legend;
    }

    public String getLegend() {
        return legend;
    }

    public void setLegend(String legend) {
        this.legend = legend;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNameFilm() {
        return nameFilm;
    }

    public void setNameFilm(String nameFilm) {
        this.nameFilm = nameFilm;
    }

    public abstract double getvalorTicket();
}
