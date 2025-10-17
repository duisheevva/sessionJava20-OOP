import java.time.LocalDate;
import java.time.Period;

public class Student {
    String name;
    String phoneNumber;
    String nationality;
    LocalDate dateOfBirth;

    // bez param
    public Student (){

    }

    // s param
    public Student(String name,String phoneNumber,String nationality,LocalDate dateOfBirth){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.nationality = nationality;
        this.dateOfBirth = dateOfBirth;
    }

    // getInfo kajdyi polege kairylyp dannyilardy chygarat
    public void getInfo(){
        System.out.println(
                "Name: " + name + "\n"+
                "PhoneNumber: " + phoneNumber + "\n"+
                "Nationality: " + nationality + "\n"+
                "Date of birth: " + dateOfBirth + "\n"+
                "Age: " + getAge()

        );
    }

    public int getAge(){
       Period age = Period.between(dateOfBirth,LocalDate.now());
       return age.getYears();
    }


}
