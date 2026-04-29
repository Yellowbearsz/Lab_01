package com.example.myapplication;

public class TextNote extends Note {
    public String fontStyle;
    public String textAlignment;

    public void getFormatText() {
        System.out.println("Font style: " + fontStyle);
    }

    public void setFormateText(String fontStyle) {
        this.fontStyle = fontStyle;
    }

    public void getAlignText() {
        System.out.println("Alignment: " + textAlignment);
    }

    public void setAlignText(String textAlignment) {
        this.textAlignment = textAlignment;
    }
}
