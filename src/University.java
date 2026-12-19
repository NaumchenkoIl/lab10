import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private List<Faculty> faculties = new ArrayList();

    public University(String var1) {
        this.name = var1;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public void addFaculty(Faculty var1) {
        if (!this.faculties.contains(var1)) {
            this.faculties.add(var1);
        }

    }

    public List<Faculty> getFaculties() {
        return this.faculties;
    }

    public int getTotalEmployees() {
        return Employee.getCounter();
    }

    public String toString() {
        String var10000 = this.name;
        return "University{name='" + var10000 + "', faculties=" + this.faculties.size() + "}";
    }
}
