package com.example.foodtrace.Dao;

public class FoodDao {
    private int id;
    private String name;
    private String foodtype;
    private String quality;
    private String spec;
    private String other;
    private String updatetime;
    private int blocknum;
    private String blockhash;

    public FoodDao() {
    }

    public FoodDao(int id, String name, String foodtype, String quality, String spec, String other, String updatetime, int blocknum, String blockhash) {
        this.id = id;
        this.name = name;
        this.foodtype = foodtype;
        this.quality = quality;
        this.spec = spec;
        this.other = other;
        this.updatetime = updatetime;
        this.blocknum = blocknum;
        this.blockhash = blockhash;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFoodtype() {
        return foodtype;
    }

    public void setFoodtype(String foodtype) {
        this.foodtype = foodtype;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getOther() {
        return other;
    }

    public void setOther(String other) {
        this.other = other;
    }

    public String getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(String updatetime) {
        this.updatetime = updatetime;
    }

    public int getBlocknum() {
        return blocknum;
    }

    public void setBlocknum(int blocknum) {
        this.blocknum = blocknum;
    }

    public String getBlockhash() {
        return blockhash;
    }

    public void setBlockhash(String blockhash) {
        this.blockhash = blockhash;
    }
}
