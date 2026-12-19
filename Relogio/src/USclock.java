public non-sealed class USclock extends Clock{

    private String periodIndicator;

    public String getPeriodIndicator() {
        return periodIndicator;
    }

    public void setAfterMidday(){
        this.periodIndicator = "AM";
    }

    public void setBeforeMidday(){
        this.periodIndicator = "PM";
    }

    public void setHour(int hour){
        setAfterMidday();
        if((hour > 12) && (hour <= 23)) {
            setBeforeMidday();
            this.hour = hour - 12;
        }else if(hour >= 24) {
            this.hour = 0;
        }else {
            this.hour = hour;

        }

    }

    @Override
    Clock convert(final Clock clock){
        this.minute = clock.getMinute();
        this.second = clock.getSecond();

        switch (clock) {
            case USclock usclock -> {
                this.hour = usclock.getHour();
                this.periodIndicator = usclock.getPeriodIndicator();
            }
            case BRLclock brlclock -> this.setHour(brlclock.getHour());

        }
        return this;
    }

    @Override
    public String getTime(){
       return super.getTime() + " " + this.periodIndicator;
    }
}
