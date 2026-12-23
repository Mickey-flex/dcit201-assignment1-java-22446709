//NAME: MICHAEL GYAMENA
//STUDENT ID: 22446709
//QUESTION3: POLYMORPHISM

public class Intern extends Employee {
    public Intern(String name, String staffId){
        super(name, staffId, 1200.0);
    }
    @Override
    public String getRole(){
        return "Intern";
    }
}
