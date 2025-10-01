import java.io.*;
import java.util.*;

class Person {
    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
}

class Student extends Person {
    String rollNo;
    int attendanceCount;
    Student(String name,int age,String rollNo){
        super(name,age);
        this.rollNo = rollNo;
        this.attendanceCount = 0;
    }
}

class AttendanceManager {
    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student s){
        students.add(s);
    }

    void markAttendance(String rollNo){
        for(Student s: students){
            if(s.rollNo.equals(rollNo)){
                s.attendanceCount++;
                System.out.println("Attendance marked for: "+s.name);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    void viewAttendance(){
        for(Student s: students){
            System.out.println(s.rollNo+" - "+s.name+" : "+s.attendanceCount);
        }
    }

    void saveToCSV() throws IOException{
        FileWriter fw = new FileWriter("students.csv");
        for(Student s: students){
            fw.write(s.rollNo+","+s.name+","+s.age+","+s.attendanceCount+"\n");
        }
        fw.close();
        System.out.println("Data saved to students.csv");
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
        AttendanceManager manager = new AttendanceManager();
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n1.Add Student  2.Mark Attendance  3.View  4.Save & Exit");
            int ch = sc.nextInt();
            sc.nextLine();
            if(ch==1){
                System.out.print("Name: "); String n = sc.nextLine();
                System.out.print("Age: "); int a = sc.nextInt(); sc.nextLine();
                System.out.print("RollNo: "); String r = sc.nextLine();
                manager.addStudent(new Student(n,a,r));
            } else if(ch==2){
                System.out.print("Enter RollNo to mark: "); String r = sc.nextLine();
                manager.markAttendance(r);
            } else if(ch==3){
                manager.viewAttendance();
            } else if(ch==4){
                manager.saveToCSV();
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}
