package work.crud_system;

public class Phone {
    //Atributos
    private int id;
    private int personalID;
    private String number;

    //Construir
    public Phone(int id, int personalID, String number){
        this.id = id;
        this.personalID = personalID;
        this.number = number;
    }

    //Getters
    public int getId(){
        return id;
    }

    public int getPersonalID(){
        return personalID;
    }

    public String getNumber(){
        return number;
    }
}