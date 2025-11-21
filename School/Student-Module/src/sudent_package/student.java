package sudent_package;

public class student {
    String student_name;
    int age;
    String student_id;

    public student(String student_name, int age, String student_id) {
        this.student_name = student_name;
        this.age = age;
        this.student_id = student_id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public int getAge() {
        return age;
    }

    public String getStudent_id() {
        return student_id;
    }
    public void displayResults(){
        System.out.println();
        System.out.println("The name is: "+getStudent_name());
        System.out.println("The age of "+getStudent_name()+ " is: "+ getAge());
        System.out.println("The ID of "+getStudent_name()+ " is: "+ getStudent_id());
        System.out.println();

    }
}

