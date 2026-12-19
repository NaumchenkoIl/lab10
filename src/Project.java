import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Project {
    private String name;
    private Date start;
    private Date end;
    private List<Participation> participations = new ArrayList();

    public Project(String var1, Date var2, Date var3) {
        this.name = var1;
        this.start = var2;
        this.end = var3;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public Date getStart() {
        return this.start;
    }

    public void setStart(Date var1) {
        this.start = var1;
    }

    public Date getEnd() {
        return this.end;
    }

    public void setEnd(Date var1) {
        this.end = var1;
    }

    public void addParticipation(Participation var1) {
        this.participations.add(var1);
    }

    public List<Participation> getParticipations() {
        return this.participations;
    }

    public String toString() {
        String var10000 = this.name;
        return "Project{name='" + var10000 + "', start=" + String.valueOf(this.start) + ", end=" + String.valueOf(this.end) + "}";
    }
}
