import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private List<Course> enrolledCourses;

    public Student(String var1) {
        this.name = var1;
        this.enrolledCourses = new ArrayList();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public void enrollToCourse(Course var1) {
        if (var1 != null && !this.enrolledCourses.contains(var1)) {
            this.enrolledCourses.add(var1);
            var1.addStudent(this);
            String var10001 = this.name;
            System.out.println("Студент " + var10001 + " успешно записан на курс: " + var1.getName());
        } else {
            System.out.println("Студент " + this.name + " уже записан на этот курс или курс не существует.");
        }

    }

    public List<Course> getEnrolledCourses() {
        return this.enrolledCourses;
    }

    public String toString() {
        String var10000 = this.name;
        return "Student{name='" + var10000 + "', courses=" + this.enrolledCourses.size() + "}";
    }
}
