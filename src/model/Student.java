package model;

public class Student {

   private int id;
   private String name;
   private int age;
   private String email;
   private String phone;
   private String course;

    public Student(int id, String name, int age,String email,String phone,String course) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.email=email;
        this.phone=phone;
        this.course=course;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

     public String getPhone() {
        return phone;
    }

    public String getCourse() {
        return course;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone=phone;
    }
    
    public void setCourse(String course) {
        this.course=course;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

}