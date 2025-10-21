public class Student {
    String name;
    int number;
    String course;
    int marks;
    String grades;

    Student(String name,int number,String course,int marks){
        this.name=name;
        this.number=number;
        this.course=course;
        this.marks=marks;
        this.grades=getGrade(marks);
    }
   public void display(){
        System.out.println("Name: "+name+"|Student Number: "+number+"|Course: "+course+"|Grade: "+grades);
    }

    public String getGrade(int marks) {
        if (marks>= 86) {
            return "A+";
        }
        else if (marks>=85){
            return "A";
        }
        else if (marks>=74){
            return "B+";
        }
        else if (marks>=64) {
            return "B";
        }
        else if (marks>= 59) {
            return "C+";
        }
        else if (marks>= 54){
            return "C";
        }
        else if (marks>=49){
            return "D+";
        }
        else if (marks>= 44){
            return "D";
        }
        else {
            return "F";
        }
    }

}
