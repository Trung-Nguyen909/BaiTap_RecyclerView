package com.example.myapplication.Model;

public class Hero {
    private String mName, mDes;
    private int mImage;

    public Hero(String mName, int mImage, String mDes) {
        this.mName = mName;
        this.mImage = mImage;
        this.mDes = mDes;
    }

    public String getName() {
        return mName;
    }

    public void setName(String mName) {
        this.mName = mName;
    }

    public int getImage() {
        return mImage;
    }

    public void setImage(int mImage) {
        this.mImage = mImage;
    }

    public String getDescription(){
        return mDes;
    }
    public void setmDescription(String mDes){
        this.mDes = mDes;
    }
}

