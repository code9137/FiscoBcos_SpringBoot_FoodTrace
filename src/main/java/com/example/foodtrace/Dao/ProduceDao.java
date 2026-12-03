package com.example.foodtrace.Dao;

public class ProduceDao {
    private int orderno;
    private int produceno;
    private int ordertype;
    private int foodid;
    private int price;
    private int num;
    private String updatetime;
    private String  createuser;
    private int blocknum;
    private String blockhash;

    public ProduceDao() {
    }

    public ProduceDao(int orderno, int produceno, int ordertype, int foodid, int price, int num, String updatetime, String createuser,int blocknum,String blockhash) {
        this.orderno = orderno;
        this.produceno = produceno;
        this.ordertype = ordertype;
        this.foodid = foodid;
        this.price = price;
        this.num = num;
        this.updatetime = updatetime;
        this.createuser = createuser;
        this.blocknum = blocknum;
        this.blockhash = blockhash;
    }

    public int getOrderno() {
        return orderno;
    }

    public void setOrderno(int orderno) {
        this.orderno = orderno;
    }

    public int getProduceno() {
        return produceno;
    }

    public void setProduceno(int produceno) {
        this.produceno = produceno;
    }

    public int getOrdertype() {
        return ordertype;
    }

    public void setOrdertype(int ordertype) {
        this.ordertype = ordertype;
    }

    public int getFoodid() {
        return foodid;
    }

    public void setFoodid(int foodid) {
        this.foodid = foodid;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public String getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(String updatetime) {
        this.updatetime = updatetime;
    }

    public String getCreateuser() {
        return createuser;
    }

    public void setCreateuser(String createuser) {
        this.createuser = createuser;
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
