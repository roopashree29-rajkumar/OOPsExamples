package Encapsulation;

public class Student {
    private String studentName;
    private String studentBranch;
    public void SetName(String student_name, String student_branch){
        studentName=student_name;
        studentBranch=student_branch;
    }
    public String getName()
    {
        return studentName;
    }
    public String getBranch()
    {
        return studentBranch;
    }
}
