public class Main {
    public static void main(String[] args) {

        Student s1=new Student(12, "Disha");
        Student s2=new Student(s1);
        //Student s2=s1;

        //s1.name="Dishaa";
        //s1.roll_no=10;

        s1.display();
        //s1.name="Disha";

        s2.display();
        }
}