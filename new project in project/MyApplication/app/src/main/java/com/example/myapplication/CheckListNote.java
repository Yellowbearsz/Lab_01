package com.example.myapplication;

public class CheckListNote extends Note {
    public String items;
    public Boolean checkedStatus;
    public int checkedCount;

    public void addItem(String item) {
        this.items = item;
    }

    public void checkItem(int index) {
        this.checkedStatus = true;
        checkedCount++;
    }

    public void uncheckItem(int index) {
        this.checkedStatus = false;
        checkedCount--;
    }

    public void getCheckCount() {
        System.out.println("Checked: " + checkedCount);
    }
}