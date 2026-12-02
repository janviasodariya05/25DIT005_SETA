package club.model;

public class basicmembership extends membership {

    public basicmembership(String name){
        super(name);

    }

    public basicmembership(String name , int month){
        super(name,month);

    }

    @Override 
    public String type(){
        return "BASIC";

    }

    @Override 
    public double monthlyfees(){
        return 1000;
    }

    
}
