package oop;

public class User {

    private Long id;

    private String first_name;

    private String last_name;

    private Integer age;

    public User(Long id, String first_name, String last_name, Integer age) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return first_name;
    }

    public String getLastName() {
        return last_name;
    }

    public Integer getAge() {
        return age;
    }
}
