import java.util.ArrayList;
import java.util.List;

public class Institute {
    private String name;
    private String address;
    private List<ResearchAssociate> employees = new ArrayList();

    public Institute(String var1, String var2) {
        this.name = var1;
        this.address = var2;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String var1) {
        this.address = var1;
    }

    public void addEmployee(ResearchAssociate var1) {
        if (!this.employees.contains(var1)) {
            this.employees.add(var1);
        }

    }

    public List<ResearchAssociate> getEmployees() {
        return this.employees;
    }

    public String toString() {
        return "Institute{name='" + this.name + "', address='" + this.address + "'}";
    }
}
