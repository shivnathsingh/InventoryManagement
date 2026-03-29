package Comparator_Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

class Student implements Comparable<Student>
{
    String name;
    int age;
    Student(String name, int age)
    {
        this.name=name;
        this.age=age;
    }
    void print()
    {
        System.out.println(this.name+" "+this.age);
    }
    @Override public int compareTo(Student student)
    {
        if(this.age<student.age) return -1;
        else if(this.age>student.age) return 1;
        return 0;
    }

    @Override
    public String toString() {
        return this.name+" "+this.age;
    }
}

// Comparator for Age and Name in descending order

class Agecomparator implements Comparator<Student>
{

    @Override public int compare(Student s1, Student s2)
    {
        return Integer.compare(s2.age,s1.age);
    }
}

class Namecomparator implements Comparator<Student>
{

    @Override public int compare(Student s1, Student s2)
    {
        return s2.name.compareTo(s1.name);
    }
}

class AgeNamecomparator implements Comparator<Student>
{

    @Override public int compare(Student s1, Student s2)
    {
        if(s1.age==s2.age)
          return   s1.name.compareTo(s2.name);
        return Integer.compare(s1.age,s2.age);

    }
}






public class Revision {

    public static void main(String args[])
    {
        System.out.println("Hi ");

        List<Integer> lst= new ArrayList<>();
        lst.add(10);
        lst.add(3);
        lst.add(5);
        System.out.println(lst);
        Collections.sort(lst);
        System.out.println(lst);
        Student s1=new Student("Shivnath",29);
        Student s2=new Student("Ram",29);
        Student s3=new Student("Syam",9);
        Student s4=new Student("Pyam",9);
        List<Student> students=new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        System.out.println(students);
//        Collections.sort(students);
//        System.out.println(students);
//        Collections.sort(students,new Agecomparator());
//        System.out.println(students);
//
//        Collections.sort(students,new Namecomparator());
//        System.out.println(students);

// using lemda function

//        Collections.sort(students,(e1,e2)->e2.age-e1.age);
//        System.out.println(students);
//
//        Collections.sort(students,(e1,e2)->e1.name.compareTo(e2.name));
//        System.out.println(students);

//        Collections.sort(students,(e1,e2)->{
//            if(e1.age==e2.age) return e1.name.compareTo(e2.name);
//            return e1.age-e2.age;
//        });

        Collections.sort(students,new AgeNamecomparator());
        System.out.println(students);



    }
}
