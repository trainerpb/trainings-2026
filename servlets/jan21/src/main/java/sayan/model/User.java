package sayan.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
    String email;
    String password;
    String mobile;
    int balance;
    String accNo;



    public User(String email, String password, String mobile, int balance, String accNo) {
        this.email = email;
        this.password = password;
        this.mobile = mobile;
        this.balance = balance;
        this.accNo = accNo;
    }


    void dummy(){
        Student s=new Student("A","1","abc@gmail.com");

    }
}
