package obj3;

import java.util.ArrayList;
import java.util.Calendar;

public class Management {
    public static void main(String[] args){
        ArrayList<Person> list = new ArrayList<>();

        Secretary s = new Secretary("Sophie", "LMT", 2005, false, 5000);
        Professor p = new Professor("Mathieu", "LMEP", "PHYS", 1998, false, 1000);
        Student a = new Student("Yvan", "SYSCOM", 2011, true, 4.5);
        Student b = new Student("Gaston", "SYSCOM", 2013, true, 6.0);
        ExchangeStudent c = new ExchangeStudent("Born", "INFO", 2012, true, "KTH");

        list.add(a);
        list.add(b);
        list.add(c);
        list.add(s);
        list.add(p);

        System.out.println("There are " + list.size() + " people in the system");
        for(Person per : list){
            System.out.println("===" + per.getClass().getSimpleName() + "===");
            per.print();
            System.out.println(per.getName() + " Has been registered for "
                                + (Calendar.getInstance().get(Calendar.YEAR) - per.getYear())
                                + " years");
            if(per.isStudent()) System.out.println(per.getName() + " is a STUDENT");
        }
    }
}

class Person{
    private String name, section;
    private int arrivalYear;
    private boolean stud;

    public Person(String name, String section, int year, boolean stud){
        this.name = name;
        this.section = section;
        this.stud = stud;
        arrivalYear = year;
    }

    public String getName(){
        return name;
    }

    public int getYear(){
        return arrivalYear;
    }

    public boolean isStudent(){
        return stud;
    }

    public void print(){
        System.out.print("Name: " + name + " Section: " + section
                            + " since: " + arrivalYear);
    }
}

class Secretary extends Person{
    private int salary;

    public Secretary (String name, String section, int year, boolean stud, int salary){
        super(name, section, year, stud);
        this.salary = salary;
    }

    @Override
    public void print(){
        super.print();
        System.out.print(" salary: " + salary + "\n");
    }
}

class Professor extends Person{
    private int salary;
    private String teachingSection;

    public Professor(String name, String section, String teachingSection, int year
                     , boolean stud, int salary){
        super(name, section, year, stud);
        this.salary = salary;
        this.teachingSection = teachingSection;
    }

    @Override
    public void print(){
        super.print();
        System.out.print(" teaching at: " + teachingSection + " salary: " + salary + "\n");
    }
}

class ExchangeStudent extends Person{
    private String origin;

    public ExchangeStudent(String name, String section, int year, boolean stud, String origin){
        super(name, section, year, stud);
        this.origin = origin;
    }

    @Override
    public void print(){
        super.print();
        System.out.print(" original university: " + origin + "\n");
    }
}

class Student extends Person{
    private double average;

    public Student(String name, String section, int year, boolean stud, double average){
        super(name, section, year, stud);
        this.average = average;
    }

    @Override
    public void print(){
        super.print();
        System.out.print(" average: " + average + "\n");
    }
}
