import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList();

    public Lecturer(int var1, String var2, String var3) {
        super(var1, var2, var3);
    }

    public Lecturer(int var1, String var2, String var3, String var4) {
        super(var1, var2, var3, var4);
    }

    public void teachCourse(Course var1) {
        if (!this.courses.contains(var1)) {
            this.courses.add(var1);
            var1.setLecturer(this);
        }

    }

    public List<Course> getCourses() {
        return this.courses;
    }

    public void notifyNewStudent(Student var1) {
        String var10001 = this.name;
        System.out.println("Преподаватель " + var10001 + " уведомлён: новый студент " + var1.getName());
    }
}
