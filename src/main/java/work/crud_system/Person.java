package work.crud_system;

public class Person {
    //Atributos
    private int id;
    private String name;
    private String address;

    //Construir
    public Person(int id, String name, String address){
        this.id = id;
        this.name = name;
        this.address = address;
    }

    //Getters
    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getAddress(){
        return address;
    }
}