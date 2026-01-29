package com.test.test.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import com.test.test.entity.UserCIBIL;

@Component
public class UserCIBILService {
    private List<UserCIBIL> userCIBILList;

    @PostConstruct
    public void init() {
        userCIBILList = new ArrayList<>();
        userCIBILList.add(new UserCIBIL("Alice", "U123", 750));
        userCIBILList.add(new UserCIBIL("Bob", "U124", 680));
        userCIBILList.add(new UserCIBIL("Charlie", "U125", 800));
        userCIBILList.add(new UserCIBIL("David", "U126", 720));
        userCIBILList.add(new UserCIBIL("Eve", "U127", 690));
        userCIBILList.add(new UserCIBIL("Frank", "U128", 780));
        userCIBILList.add(new UserCIBIL("Grace", "U129", 810));
        userCIBILList.add(new UserCIBIL("Hannah", "U130", 760));
        userCIBILList.add(new UserCIBIL("Ivy", "U131", 740));
        userCIBILList.add(new UserCIBIL("Jack", "U132", 770));
        userCIBILList.add(new UserCIBIL("Kathy", "U133", 820));
        userCIBILList.add(new UserCIBIL("Leo", "U134", 650));
        userCIBILList.add(new UserCIBIL("Mia", "U135", 700));

        // Print the list to verify
        userCIBILList.forEach(System.out::println);
    }

    public List<UserCIBIL> getUserCIBILList() {
        return userCIBILList;
    }
    
    public UserCIBIL addUserCIBIL(UserCIBIL userCIBIL) {
        if (userCIBILList == null) {
            userCIBILList = new ArrayList<>();
        }
        userCIBILList.add(userCIBIL);
        return userCIBIL;
    }

}