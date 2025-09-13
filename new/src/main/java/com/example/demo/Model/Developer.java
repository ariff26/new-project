package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Developer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dq1;
    private String dq2;
    private String dq3;
    private String dq4;
    private String dq5;
    private String dq6;
    private String dq7;
    private String dq8;
    private String dq9;
    private String dq10;
    private String dq11;
    private String dq12;
    private String dq13;
    private String dq14;
    private String dq15;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDq1() {
        return dq1;
    }

    public void setDq1(String dq1) {
        this.dq1 = dq1;
    }

    public String getDq2() {
        return dq2;
    }

    public void setDq2(String dq2) {
        this.dq2 = dq2;
    }

    public String getDq3() {
        return dq3;
    }

    public void setDq3(String dq3) {
        this.dq3 = dq3;
    }

    public String getDq4() {
        return dq4;
    }

    public void setDq4(String dq4) {
        this.dq4 = dq4;
    }

    public String getDq5() {
        return dq5;
    }

    public void setDq5(String dq5) {
        this.dq5 = dq5;
    }

    public String getDq6() {
        return dq6;
    }

    public void setDq6(String dq6) {
        this.dq6 = dq6;
    }

    public String getDq7() {
        return dq7;
    }

    public void setDq7(String dq7) {
        this.dq7 = dq7;
    }

    public String getDq8() {
        return dq8;
    }

    public void setDq8(String dq8) {
        this.dq8 = dq8;
    }

    public String getDq9() {
        return dq9;
    }

    public void setDq9(String dq9) {
        this.dq9 = dq9;
    }

    public String getDq10() {
        return dq10;
    }

    public void setDq10(String dq10) {
        this.dq10 = dq10;
    }

    public String getDq11() {
        return dq11;
    }

    public void setDq11(String dq11) {
        this.dq11 = dq11;
    }

    public String getDq12() {
        return dq12;
    }

    public void setDq12(String dq12) {
        this.dq12 = dq12;
    }

    public String getDq13() {
        return dq13;
    }

    public void setDq13(String dq13) {
        this.dq13 = dq13;
    }

    public String getDq14() {
        return dq14;
    }

    public void setDq14(String dq14) {
        this.dq14 = dq14;
    }

    public String getDq15() {
        return dq15;
    }

    public void setDq15(String dq15) {
        this.dq15 = dq15;
    }

    public Developer(Long id, String dq1, String dq2, String dq3, String dq4, String dq5, String dq6, String dq7, String dq8, String dq9, String dq10, String dq11, String dq12, String dq13, String dq14, String dq15) {
        this.id = id;
        this.dq1 = dq1;
        this.dq2 = dq2;
        this.dq3 = dq3;
        this.dq4 = dq4;
        this.dq5 = dq5;
        this.dq6 = dq6;
        this.dq7 = dq7;
        this.dq8 = dq8;
        this.dq9 = dq9;
        this.dq10 = dq10;
        this.dq11 = dq11;
        this.dq12 = dq12;
        this.dq13 = dq13;
        this.dq14 = dq14;
        this.dq15 = dq15;
    }

    public Developer() {
    }
}
