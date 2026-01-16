package Beans;
public class Sim{
    private String name;
    private String Number;
    Sim(String name,String Number){
        this.name=name;
        this.Number=Number;
    }
    public Sim(){
    }

    public String getNumber() {
        return Number;
    }

    public void setNumber(String number) {
        Number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void Calling(){
        System.out.println("Calling via " +name);
    }
    public void displaySim(){
        System.out.println("The sim is:" +name);
        System.out.println("The number of sim is:" +Number);
    }

}

