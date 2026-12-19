import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private List<Institute> institutes = new ArrayList();
    private Employee dean;

    public Faculty(String var1) {
        this.name = var1;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public void addInstitute(Institute var1) {
        if (!this.institutes.contains(var1)) {
            this.institutes.add(var1);
        }

    }

    public List<Institute> getInstitutes() {
        return this.institutes;
    }

    public Employee getDean() {
        return this.dean;
    }

    public void setDean(Employee var1) {
        this.dean = var1;
    }

    public String toString() {
        return "Faculty{name='" + this.name + "'}";
    }
}
