public class CollegeStudent1 extends Person{
    public String course;

    public CollegeStudent1(String address, String course) {
        super(address);
        this.course = course;
    }
    public void getCourse(){
        System.out.println("Course "+course);
    }
}
