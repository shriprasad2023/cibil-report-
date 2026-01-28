package com.test.test.entity;
public class UserCIBIL {
    private String userName;
    private String userId;
    private int cibilScore;

    // Constructor
    public UserCIBIL(String userName, String userId, int cibilScore) {
        this.userName = userName;
        this.userId = userId;
        this.cibilScore = cibilScore;
    }

    // Getters and Setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getCibilScore() {
        return cibilScore;
    }

    public void setCibilScore(int cibilScore) {
        this.cibilScore = cibilScore;
    }

    @Override
    public String toString() {
        return "UserCIBIL{" +
                "userName='" + userName + '\'' +
                ", userId='" + userId + '\'' +
                ", cibilScore=" + cibilScore +
                '}';
    }}
