public class Main {
    public static void main(String[] args) {
        Clock brlclock = new BRLclock();
        brlclock.setSecond(0);
        brlclock.setMinute(0);
        brlclock.setHour(6);

        System.out.println(brlclock.getTime());
        System.out.println("=================");
        System.out.println(new USclock().convert(brlclock).getTime());

   }
}