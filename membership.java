package club.model;

public abstract class membership {
    private final String id;
    private final String name;
    protected int months;

    private static int counter = 0;
    
    public membership(String name){
        this(name,1);

    }
    public membership(String name,int months){
        if(months<1 || months>24){
            throw new InvalidDurationException(
                "Invalid duration: " + months + " (allowed 1 to 24)");
        }
        this.name = name;
        this.month = month;

        counter++;
        this.id = String.format("fc%03d", counter);
    
    }
    public String getId(){
        return = id;
    }
    public String getname(){
        return = name;
    }

    public static int getCreated(){
    return counter;
    }

    public abstract String type();
    
    protected abstract double monthlyfees();

    public double totalfees(){
        return monthlyfees() * months;
        
    }
    public String receipt() {
        return id + " " + name + " " + type() + " " + months + " month(s) Rs. " + String.format("%.2f", totalFee());


    }


}


