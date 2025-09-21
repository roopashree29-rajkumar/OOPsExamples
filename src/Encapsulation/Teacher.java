package Encapsulation;

public class Teacher {
    public static void main(String[] args){
        Student s = new Student();
        s.SetName("xyz","ECE");
        System.out.println("Student Name:"+s.getName()+" Student Branch:"+s.getBranch());

    }


}
