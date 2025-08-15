public class Costumer {
    // Declare attributes
    private String name;
    private String cpf;
    private double balance;

    // Constructor Method
    public Costumer(String name, String cpf, double balance){
        this.name = name;
        this.cpf = cpf;
        this.balance = balance;
    }

    // Getter Methods
    public String getName(){
        return name;
    }
    public String getCpf(){
        return cpf;
    }
    public double getBalance(){
        return balance;
    }

    // Setters Methods
    public void setName(String name){
        this.name = name;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

    // Method toString
    @Override
    public String toString() {
        return "Costumer{" +
                "name='" + name + '\'' +
                ", cpf='" + cpf + '\'' +
                ", balance=" + balance +
                '}';
    }
}
