package com.onrender.pjmugilan.builder.design.without;

public class User {
    private String name;
    private int age;
    private String email;
    private String phone;
    private String address;
    private String gender;
    private String company;
    private String designation;


    public User(String name,
                int age,
                String email,
                String phone,
                String address,
                String gender,
                String company,
                String designation) {
        this.name = name;
        this.age = age;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.gender = gender;
        this.company = company;
        this.designation = designation;
    }


    /**
     * multiple constructor
     * like telescoping constructor problems
     * writing many constructors
     */
    public User(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public User(String gender, String company, String designation) {
        this.gender = gender;
        this.company = company;
        this.designation = designation;
    }

    /**
     * problems
     * Hard to remember the order
     * Easy to pass the wrong value
     * constructor becomes very long
     * difficult to read
     *
     * imagine if the class as more than 20+ fields
     */

    User user = new User(
            "Surya",
            51,
            "surya@gmail.com",
            "9876543210",
            "Chennai",
            "Male",
            "Google",
            "Software Engineer"
    );


}
