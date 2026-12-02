package club.model;

public class premiumMembership extends membership 
implements  freezable {

    private int frozendays = 0;

    public premiumMembership(String name){
        super(name);
    }

    public premiumMembership(String name, int month){
        super(name,month);

    }

    @Override 
    public String Type(){
        return "PREMIUM";
    }

    @Override 
    protected double monthlyfees(){
        return 2500;
    }

    @Override 
    public double totalfees(){
        double total = super.totalfees();

        if(months >= 6){
            total = total - (total * 0.10);
        }
    return total;

    }

    @Override
    public void freeze(int days)
    throws FreezeLimitException {

    if (frozenDays + days <= MAX_FREEZE_DAYS) {
        frozenDays += days;
        } 

        else {
            int left = MAX_FREEZE_DAYS - frozenDays;

            throw new FreezeLimitException(
                "Freeze limit exceeded: only " +
                left + " day(s) left");
        }
    }

    @Override 
    public int getfrozenDays(){
        return frozenDays;
    }

    
}
