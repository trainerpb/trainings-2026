package demo.model;

public class Student {
    private String roll;
    private String name;
    private String stream;
    private String email;
    private String mobile;

    public Student() {

    }

    public Student(String roll, String name, String stream, String email, String mobile) {
        this.roll = roll;
        this.name = name;
        this.stream = stream;
        this.email = email;
        this.mobile = mobile;
    }

    public String getRoll() {
        return roll;
    }

    public void setRoll(String roll) {
        this.roll = roll;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStream() {
        return stream;
    }

    public void setStream(String stream) {
        this.stream = stream;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
