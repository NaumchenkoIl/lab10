public abstract class Employee {
    protected int ssNo;
    protected String name;
    private String email;
    private static int counter = 0;

    public Employee() {
        ++counter;
    }

    public Employee(int var1, String var2, String var3) {
        this.ssNo = var1;
        this.name = var2;
        this.email = var3;
        ++counter;
    }

    public int getSsNo() {
        return this.ssNo;
    }

    public void setSsNo(int var1) {
        this.ssNo = var1;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String var1) {
        this.name = var1;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String var1) {
        this.email = var1;
    }

    public static int getCounter() {
        return counter;
    }

    public String toString() {
        String var10000 = this.getClass().getSimpleName();
        return var10000 + "{ssNo=" + this.ssNo + ", name='" + this.name + "', email='" + this.email + "'}";
    }
}
