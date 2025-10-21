import java.util.ArrayList;
import java.util.Scanner;

public class Main{
   static ArrayList<Student>student_information=new ArrayList<>();
    public static void main(String[] args){
//This is import for user inputs
  Scanner inputs=new Scanner(System.in);
   boolean looping=true;
//This will display the user inputs in the menu

        while(looping) {
            System.out.println("===STUDENT GRADE SYSTEM===");
            System.out.println("1.Enter Student Details");
            System.out.println("2.Display Grades");
            System.out.println("3.Exit");
            System.out.print("Choose Option: ");
            int choice = inputs.nextInt();


//switch will allow the user to choose if option 1 ,2 or 3
            switch (choice) {
                case 1:
                    add_new_grade(inputs);//entering details for student
                    break;
                case 2:
                    display();//accessing the storage for student details
                    break;
                case 3:
                    exit();//for exiting the program
                    looping = false;
                default:
            }
        }
    }
    //This is the first method for entering student system
  static void add_new_grade(Scanner inputs) {
        //this is for student name
      System.out.print("Enter Student Name: ");
      String name= inputs.next().toUpperCase();
      //this is for student number
      System.out.print("Enter Student Number: ");
      int number= inputs.nextInt();
      //this is for course name
      System.out.print("Enter Course Name: ");
      String course= inputs.next().toUpperCase();
      //this is for marks
      System.out.print("Enter Marks(0-100) : ");
      int marks= inputs.nextInt();
      inputs.nextLine();
      Student s= new Student(name,number,course,marks);
      student_information.add(s);
     //this is for displaying the grades e.t.c
      System.out.println("\nGrade Added successfully✅" );
       }
       //Another method for displaying the grades which was entered
       static void display() {
           System.out.println("\n ----All Student Grades---");
           System.out.println("NAME "+" |STUDENT NUMBER "+"|GRADE ");
           if (student_information.isEmpty()) {
               System.out.println("No Grades is Recorded.🤣🤣");
           }
           else {
               for (int i = 0; i < student_information.size(); i++) {
                   Student s = student_information.get(i);
                   System.out.println((i + 1) + " " + s.name + "  " + s.number + "   " + "  "+s.grades);
               }
           }
       }
    //This is the third method for exiting the options
    static void exit () {
        System.out.println("Exiting... Goodbye!👌");
    }

}