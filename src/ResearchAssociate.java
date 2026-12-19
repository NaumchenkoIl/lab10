import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Participation> participations = new ArrayList();
    private List<Institute> institutes = new ArrayList();

    public ResearchAssociate(int var1, String var2, String var3) {
        super(var1, var2, (String)null);
        this.fieldOfStudy = var3;
    }

    public ResearchAssociate(int var1, String var2, String var3, String var4) {
        super(var1, var2, var3);
        this.fieldOfStudy = var4;
    }

    public String getFieldOfStudy() {
        return this.fieldOfStudy;
    }

    public void setFieldOfStudy(String var1) {
        this.fieldOfStudy = var1;
    }

    public String toString() {
        return "ResearchAssociate{ssNo=" + this.ssNo + ", name='" + this.name + "', fieldOfStudy='" + this.fieldOfStudy + "'}";
    }

    public void joinProject(Project var1, int var2) {
        Participation var3 = new Participation(this, var1, var2);
        this.participations.add(var3);
        var1.addParticipation(var3);
    }

    public List<Participation> getParticipations() {
        return this.participations;
    }

    public void attachToInstitute(Institute var1) {
        this.institutes.add(var1);
        var1.addEmployee(this);
    }
}
