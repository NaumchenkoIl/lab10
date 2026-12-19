import java.io.PrintStream;
import java.util.Date;
import java.util.Iterator;

public class Main {
    public Main() {
    }

    public static void main(String[] var0) {
        System.out.println("=== Университетская информационная система ===\n");
        University var1 = new University("ВГУ");
        Faculty var2 = new Faculty("ФКН");
        var1.addFaculty(var2);
        Institute var3 = new Institute("ТОиЗИ", "297");
        Institute var4 = new Institute("ИС", "387");
        Institute var5 = new Institute("ЦТ", "311п");
        Institute var6 = new Institute("ИТУ", "312п");
        Institute var7 = new Institute("ПиИТ", "380");
        Institute var8 = new Institute("ЦИС", "291");
        var2.addInstitute(var3);
        var2.addInstitute(var4);
        var2.addInstitute(var5);
        var2.addInstitute(var6);
        var2.addInstitute(var7);
        var2.addInstitute(var8);
        Dean var9 = new Dean(1001, "Крыловецкий А. А.", "akryl@cs.vsu.ru");
        var2.setDean(var9);
        ResearchAssociate var10 = new ResearchAssociate(1234, "Сирота Александр Анатольевич", "sirota@cs.vsu.ru", "информационная безопасность");
        ResearchAssociate var11 = new ResearchAssociate(1235, "Гаршина Вероника Викторовна", "garshina@cs.vsu.ru", "системы ИИ в информационной безопасности");
        ResearchAssociate var12 = new ResearchAssociate(1236, "Акимов Алексей Викторович", "akimov@cs.vsu.ru", "распознавание образов");
        var10.attachToInstitute(var3);
        var11.attachToInstitute(var3);
        var12.attachToInstitute(var3);
        Lecturer var13 = new Lecturer(2001, "Малыхин А. Ю.", "malylkin@cs.vsu.ru", "информационные системы и технологии");
        Course var14 = new Course(101, "Методы и средства проектирования информационных систем и технологий", 2.0F);
        var13.teachCourse(var14);
        Project var15 = new Project("Анализ уязвимости программного обеспечения", new Date(), new Date());
        var10.joinProject(var15, 15);
        Student var16 = new Student("Наумченко И.Ю.");
        PrintStream var17;
        String var18;
        if (var14.isAvailable()) {
            var14.addStudent(var16);
            var13.notifyNewStudent(var16);
            var17 = System.out;
            var18 = var16.getName();
            var17.println("Студент " + var18 + " записан на курс: " + var14.getName());
        }

        System.out.println("\nУниверситет: " + var1.getName());
        System.out.println("Факультетов: " + var1.getFaculties().size());
        System.out.println("\nКафедры на факультете " + var2.getName() + ":\n");
        Iterator var19 = var2.getInstitutes().iterator();

        while(var19.hasNext()) {
            Institute var20 = (Institute)var19.next();
            var17 = System.out;
            var18 = var20.getName();
            var17.println(var18 + " (ауд. " + var20.getAddress() + ")");
        }

        System.out.println("\nСотрудники кафедры " + var3.getName() + ":\n");
        var19 = var3.getEmployees().iterator();

        while(var19.hasNext()) {
            ResearchAssociate var21 = (ResearchAssociate)var19.next();
            var17 = System.out;
            var18 = var21.getName();
            var17.println(var18 + " [" + var21.getFieldOfStudy() + "]");
        }

        System.out.println("\n--- Дополнительная информация ---");
        System.out.println("Декан факультета: " + var2.getDean().getName());
        var17 = System.out;
        var18 = var13.getName();
        var17.println("Преподаватель: " + var18 + " (" + var13.getFieldOfStudy() + ")");
        var17 = System.out;
        var18 = var14.getName();
        var17.println("Курс: " + var18 + " (ID=" + var14.getId() + ", " + var14.getHours() + " ч/нед)");
        System.out.println("Проект: " + var15.getName());
        System.out.println("Участие в проекте: " + String.valueOf(var10.getParticipations()));
        System.out.println("Студент: " + var16.getName());
        System.out.println("Всего сотрудников (counter): " + Employee.getCounter());
        System.out.println("\nProcess finished with exit code 0");
    }
}
