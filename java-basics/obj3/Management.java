package obj3;

public class Management {
    public static void main(String[] args){

    }
}

class Person{
    private String name, section;
    private int arrivalYear;

    public Person(String name, String section, int year){
        this.name = name;
        this.section = section;
        arrivalYear = year;
    }
}

class Professor extends Person{
    private int salary;

    public Professor(String name, String section, int year, int salary){
        super(name, section, year);
        this.salary = salary;
    }
}

class ExchgStudent extends Person{
    private String origin;

    public ExchgStudent(String name, String section, int year, String origin){
        super(name, section, year);
        this.origin = origin;
    }
}

class Student extends Person{
    private double average;

    public Student(String name, String section, int year, double average){
        super(name, section, year);
        this.average = average;
    }
}
