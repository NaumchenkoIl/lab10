public class Participation {
    private ResearchAssociate researcher;
    private Project project;
    private int hours;

    public Participation(ResearchAssociate var1, Project var2, int var3) {
        this.researcher = var1;
        this.project = var2;
        this.hours = var3;
    }

    public ResearchAssociate getResearcher() {
        return this.researcher;
    }

    public Project getProject() {
        return this.project;
    }

    public int getHours() {
        return this.hours;
    }

    public void setHours(int var1) {
        this.hours = var1;
    }

    public String toString() {
        String var10000 = this.researcher.getName();
        return var10000 + " → " + this.project.getName() + " (" + this.hours + " ч)";
    }
}
