
import java.util.ArrayList;
import java.util.List;

public class Course {
    private static final int MAX_STUDENTS = 30;
    private Lecturer lecturer;
    private int id;
    private String name;
    private float hours;
    private List<Student> students = new ArrayList();

    public Course(int var1, String var2, float var3) {
        this.id = var1;
        this.name = var2;
        this.hours = var3;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int var1) {
        this.id = var1;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public float getHours() {
        return this.hours;
    }

    public void setHours(float var1) {
        this.hours = var1;
    }

    public boolean isAvailable() {
        return this.students.size() < 30;
    }

    public void addStudent(Student var1) {
        if (!this.students.contains(var1)) {
            this.students.add(var1);
        }

    }

    public List<Student> getStudents() {
        return this.students;
    }

    public String toString() {
        return "Course{id=" + this.id + ", name='" + this.name + "', hours=" + this.hours + "}";
    }

    public Lecturer getLecturer() {
        return this.lecturer;
    }

    public void setLecturer(Lecturer var1) {
        this.lecturer = var1;
    }
}
