package Course_Package;

public class Course {
    String course_name;
    String course_id;

    public String getCourse_name() {
        return course_name;
    }

    public String getCourse_id() {
        return course_id;
    }

    public Course(String course_name, String course_id) {
        this.course_name = course_name;
        this.course_id = course_id;
    }

        public void courseResults(){
            System.out.println("The course name is: "+getCourse_name());
            System.out.println("The course ID of "+getCourse_name()+" is: "+getCourse_id());


        }

    }


