import java.time.LocalDate;
import java.util.Arrays;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

//        Student student1 = new Student("Aidana","+996708554433","Kyrgyz",
//                LocalDate.of(2007,5,11));
//        Student student2 = new Student("Adina","+996705554453","Kyrgyz",
//                LocalDate.of(2006,9,16));
//        Student student3 = new Student("Sapargul","+996705554453","Kyrgyz",
//                LocalDate.of(2008,2,24));
//        Student student4 = new Student("Munar","+996705554453","Kyrgyz",
//                LocalDate.of(2007,6,18));
//        Student student5 = new Student("Bekzat","+996705554453","Kyrgyz",
//                LocalDate.of(2006,7,18));
//        Student student6 = new Student("Muhammad","+996705554453","Kyrgyz",
//                LocalDate.of(2009,11,26));
//        Student student7 = new Student("Daniel","+996705554453","Kyrgyz",
//                LocalDate.of(2007,10,30));
//        Student student8 = new Student("Arslan","+996705554453","Kyrgyz",
//                LocalDate.of(2007,7,27));
//
//
//
//        Student [] students ={student1,student2,student3,student4,student5,student6,student7,student8};
//
//        for (Student student: students) {
//            student.getInfo();
//        }
//    }

        Group group1 = new Group();
        group1.groupName ="Java 19";
        group1.startDate = LocalDate.of(2025,7,1);
        group1.mentor = "Urmat";

        Group group2 = new Group();
        group2.groupName ="Java 20";
        group2.startDate = LocalDate.of(2025,9,8);
        group2.mentor = "Aizat";
        System.out.println("Test git");


        Group[] groups = {group1,group2};

        Company company = new Company("Peaksoft","KG",2020,"Esen Niazov",groups);

        System.out.println(company.companyName+ "\n " + company.country+"\n " +company.founder+"\n " +company.yearOfFoundation+ "\n " +Arrays.toString(company.groups));

    }


}