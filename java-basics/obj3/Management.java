package obj3;

import java.util.ArrayList;

public class Management {
    public static void main(String[] args){
        ArrayList<Person> list = new ArrayList<>();

        Secretary s = new Secretary("Sophie", "LMT", 2005, 5000);
        Professor p = new Professor("Mathieu", "LMEP", "PHYS", 1998, 1000);
        Student a = new Student("Yvan", "SYSCOM", 2011, 4.5);
        Student b = new Student("Gaston", "SYSCOM", 2013, 6.0);
        ExchgStudent c = new ExchgStudent("Born", "INFO", 2012, "KTH");

        list.add(a);
        list.add(b);
        list.add(c);
        list.add(s);
        list.add(p);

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

    public void print(){
        System.out.print("Name: " + name + " Section: " + section
                            + " since: " + arrivalYear);
    }
}

class Secretary extends Person{
    private int salary;

    public Secretary (String name, String section, int year, int salary){
        super(name, section, year);
        this.salary = salary;
    }

    public boolean isStudent(){
        return false;
    }

    public void print(){
        super.print();
        System.out.print(" salary: " + salary + "\n");
    }
}

class Professor extends Person{
    private int salary;
    private String teachingSection;

    public Professor(String name, String section, String teachingSection, int year, int salary){
        super(name, section, year);
        this.salary = salary;
        this.teachingSection = teachingSection;
    }

    public boolean isStudent(){
        return false;
    }

    public void print(){
        super.print();
        System.out.print(" teaching at: " + teachingSection + " salary: " + salary + "\n");
    }
}

class ExchgStudent extends Person{
    private String origin;

    public ExchgStudent(String name, String section, int year, String origin){
        super(name, section, year);
        this.origin = origin;
    }

    public boolean isStudent(){
        return true;
    }

    public void print(){
        super.print();
        System.out.print(" original university: " + origin + "\n");
    }
}

class Student extends Person{
    private double average;

    public Student(String name, String section, int year, double average){
        super(name, section, year);
        this.average = average;
    }

    public boolean isStudent(){
        return true;
    }

    public void print(){
        super.print();
        System.out.print(" average: " + average + "\n");
    }
}
