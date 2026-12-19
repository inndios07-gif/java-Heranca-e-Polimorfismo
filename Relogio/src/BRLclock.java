public non-sealed class BRLclock  extends Clock{

    @Override
    Clock convert(final Clock clock){
        this.minute = clock.getMinute();
        this.second = clock.getSecond();

        switch (clock){
            case USclock usclock -> this.hour = (usclock.getPeriodIndicator().equals("PM")) ?
                    usclock.getHour() + 12 :
                    usclock.getHour();
            case BRLclock brlclock -> this.hour = brlclock.getHour();

        }
        return this;
    }


}
