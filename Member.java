package com.example;


import jakarta.persistence.*;


@Entity
@Table
public class Member {
    @Id
    private int memberId;
    private String memberName;
    private int phoneNumber;
    public Member() {
    }
    public Member(int memberId, String memberName, int phoneNumber) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.phoneNumber = phoneNumber;
    }
    public int getMemberId() {
        return memberId;
    }
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    public String getMemberName() {
        return memberName;
    }
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
    public int getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    @Override
    public String toString() {
        return "Member [memberId=" + memberId + ", memberName=" + memberName + ", phoneNumber=" + phoneNumber + "]";
    }
    
    
}
