package com.example.foodtrace.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.foodtrace.Dao.FoodDao;
import com.example.foodtrace.Dao.MemberDao;
import com.example.foodtrace.Dao.ProduceDao;
import com.example.foodtrace.Dao.UserDao;
import com.example.foodtrace.Utils.ContractInfo;
import com.example.foodtrace.Utils.SqlUtil;
import com.example.foodtrace.mapper.FoodMapper;
import com.example.foodtrace.mapper.MemberMapper;
import com.example.foodtrace.mapper.ProduceMapper;
import com.example.foodtrace.mapper.UserMapper;
import jdk.nashorn.internal.runtime.JSONListAdapter;
import org.apache.ibatis.session.SqlSession;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;

@Controller

public class UserController {

    private int  totalorder=0;
    public static final String CONTRACT_ABI = "[{\"constant\":false,\"inputs\":[{\"name\":\"userAddress\",\"type\":\"address\"},{\"name\":\"newrole\",\"type\":\"uint256\"}],\"name\":\"changeRole\",\"outputs\":[],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"foodId\",\"type\":\"uint256\"},{\"name\":\"name\",\"type\":\"string\"},{\"name\":\"foodType\",\"type\":\"string\"},{\"name\":\"quality\",\"type\":\"string\"},{\"name\":\"spec\",\"type\":\"string\"},{\"name\":\"other\",\"type\":\"string\"}],\"name\":\"createFood\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"orderNo\",\"type\":\"uint256\"},{\"name\":\"prodNo\",\"type\":\"uint256\"},{\"name\":\"orderType\",\"type\":\"uint256\"},{\"name\":\"foodId\",\"type\":\"uint256\"},{\"name\":\"price\",\"type\":\"uint256\"},{\"name\":\"num\",\"type\":\"uint256\"}],\"name\":\"Produces\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"name\":\"orderMap\",\"outputs\":[{\"name\":\"orderNo\",\"type\":\"uint256\"},{\"name\":\"num\",\"type\":\"uint256\"},{\"name\":\"foodId\",\"type\":\"uint256\"},{\"name\":\"price\",\"type\":\"uint256\"},{\"name\":\"userAddress\",\"type\":\"address\"},{\"name\":\"updateTime\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"id\",\"type\":\"uint256\"}],\"name\":\"getFood\",\"outputs\":[{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"orderNo\",\"type\":\"uint256\"},{\"name\":\"transportNo\",\"type\":\"uint256\"},{\"name\":\"orderType\",\"type\":\"uint256\"},{\"name\":\"num\",\"type\":\"uint256\"},{\"name\":\"from_place\",\"type\":\"string\"},{\"name\":\"to_place\",\"type\":\"string\"}],\"name\":\"Transport\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"userAddress\",\"type\":\"address\"}],\"name\":\"getUserRole\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"userAddress\",\"type\":\"address\"}],\"name\":\"getMember\",\"outputs\":[{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"id\",\"type\":\"uint256\"}],\"name\":\"getProduce\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"address\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"userAddress\",\"type\":\"address\"}],\"name\":\"removeRole\",\"outputs\":[],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"id\",\"type\":\"uint256\"}],\"name\":\"checkid\",\"outputs\":[{\"name\":\"\",\"type\":\"bool\"}],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"orderNo\",\"type\":\"uint256\"},{\"name\":\"buyNo\",\"type\":\"uint256\"},{\"name\":\"orderType\",\"type\":\"uint256\"},{\"name\":\"foodId\",\"type\":\"uint256\"},{\"name\":\"price\",\"type\":\"uint256\"},{\"name\":\"num\",\"type\":\"uint256\"}],\"name\":\"Buy\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"userAddress\",\"type\":\"address\"},{\"name\":\"role\",\"type\":\"uint256\"}],\"name\":\"addRole\",\"outputs\":[],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"orderNo\",\"type\":\"uint256\"},{\"name\":\"num\",\"type\":\"uint256\"},{\"name\":\"foodId\",\"type\":\"uint256\"},{\"name\":\"price\",\"type\":\"uint256\"}],\"name\":\"createOrder\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[],\"name\":\"owner\",\"outputs\":[{\"name\":\"\",\"type\":\"address\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"userAddress\",\"type\":\"address\"},{\"name\":\"company\",\"type\":\"string\"},{\"name\":\"location\",\"type\":\"string\"},{\"name\":\"tel\",\"type\":\"string\"},{\"name\":\"incharge\",\"type\":\"string\"},{\"name\":\"mainBusiness\",\"type\":\"string\"},{\"name\":\"businessType\",\"type\":\"uint256\"}],\"name\":\"createMember\",\"outputs\":[],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"id\",\"type\":\"uint256\"}],\"name\":\"getTransport\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"string\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"address\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[],\"name\":\"getFoodNum\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"orderNo\",\"type\":\"uint256\"}],\"name\":\"getOrder\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"address\"},{\"name\":\"\",\"type\":\"uint256\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":false,\"inputs\":[{\"name\":\"newOwner\",\"type\":\"address\"}],\"name\":\"transferOwnership\",\"outputs\":[],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[{\"name\":\"id\",\"type\":\"uint256\"}],\"name\":\"getBuy\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"uint256\"},{\"name\":\"\",\"type\":\"address\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"constant\":true,\"inputs\":[],\"name\":\"getid\",\"outputs\":[{\"name\":\"\",\"type\":\"uint256[]\"}],\"payable\":false,\"stateMutability\":\"view\",\"type\":\"function\"},{\"inputs\":[],\"payable\":false,\"stateMutability\":\"nonpayable\",\"type\":\"constructor\"},{\"anonymous\":false,\"inputs\":[{\"indexed\":true,\"name\":\"previousOwner\",\"type\":\"address\"},{\"indexed\":true,\"name\":\"newOwner\",\"type\":\"address\"}],\"name\":\"OwnershipTransferred\",\"type\":\"event\"}]";
    UserMapper userMapper;
    FoodMapper foodMapper;
    MemberMapper memberMapper;
    ProduceMapper produceMapper;

    @ResponseBody
    @PostMapping(path="/register", produces=MediaType.APPLICATION_JSON_VALUE)
    public String register(@RequestBody JSONObject jsonParam){
        //声明返回对象
        JSONObject _outPut = new JSONObject();

        String username = (String) jsonParam.get("username");
        System.out.println(username);
        String password = (String) jsonParam.get("password");
        System.out.println(password);
        String address = (String) jsonParam.get("address");
        System.out.println(address);
        int role = jsonParam.getIntValue("role");
        System.out.println(role);
        String str = "kong";

//        JSONArray params = JSONArray.parseArray("["+"\""+address+"\","+""+","+""+","+""+","+""+","+""+","+role+"]");
        JSONArray params = JSONArray.parseArray("["+"\""+address+"\","+"\""+str+"\","+"\""+str+"\","+"\""+str+"\","+"\""+str+"\","+"\""+str+"\","+role+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName",ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.DEPLOY_ADDRESS);
        _jsonObj.put("funcName","createMember");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        System.out.println(responseStr);
        JSONObject responseJsonObj = JSON.parseObject(responseStr);
        System.out.println(responseJsonObj.toJSONString());
        String msg = responseJsonObj.getString("message");
        if (msg.equals("Success")){
            SqlSession sqlsion = SqlUtil.getSession();
            memberMapper=sqlsion.getMapper(MemberMapper.class);
            int blocknum = responseJsonObj.getIntValue("blockNumber");
            String blockhash = responseJsonObj.getString("blockHash");
            MemberDao memberDao = new MemberDao();
            memberDao.setUseraddress(address);
            memberDao.setBusinesstype(role);
            memberDao.setBlocknum(blocknum);
            memberDao.setBlockhash(blockhash);
            int count = memberMapper.insert(memberDao);


            userMapper=sqlsion.getMapper(UserMapper.class);
            UserDao userDao = new UserDao();
            userDao.setUsername(username);
            userDao.setPassword(password);
            userDao.setAddress(address);
            userDao.setRole(role);
            int usercount = userMapper.insert(userDao);
            sqlsion.commit();
            if (count>0 && usercount>0){
                _outPut.put("code",200);

            }

        }
        return _outPut.toJSONString();

    }

    @ResponseBody
    @PostMapping(path="/changeinfo", produces=MediaType.APPLICATION_JSON_VALUE)
    public String changeinfo(@RequestBody JSONObject jsonParam){
        JSONObject _outPut=new JSONObject();

        String company = jsonParam.getString("company");
        String location = jsonParam.getString("location");
        String tel= jsonParam.getString("tel");
        String incharge= jsonParam.getString("incharge");
        String mainbusiness = jsonParam.getString("mainbusiness");
        System.out.println(mainbusiness);
        String address= jsonParam.getString("address");

        JSONArray params = JSONArray.parseArray("["+"\""+address+"\","+"\""+company+"\","+"\""+location+"\","+"\""+tel+"\","+"\""+incharge+"\","+"\""+mainbusiness+"\""+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName", ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(ContractInfo.CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.DEPLOY_ADDRESS);
        _jsonObj.put("funcName","changeMember");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        System.out.println(responseStr);
        JSONObject responseJsonObj = JSON.parseObject(responseStr);
        System.out.println(responseJsonObj.toJSONString());
        String msg = responseJsonObj.getString("message");
        if (msg.equals("Success")){
            SqlSession sqlsion = SqlUtil.getSession();
            memberMapper=sqlsion.getMapper(MemberMapper.class);
            MemberDao memberDao=new MemberDao();
            memberDao.setCompany(company);
            memberDao.setLocation(location);
            memberDao.setTel(tel);
            memberDao.setIncharge(incharge);
            memberDao.setMainbusiness(mainbusiness);
            memberDao.setUseraddress(address);
            MemberDao md = getMember(address);
            memberDao.setUpdatetime(md.getUpdatetime());
            int count = memberMapper.update(memberDao);
            sqlsion.commit();
            if (count>0){
                _outPut.put("code",200);
            }
        }
        return _outPut.toJSONString();

    }

    public MemberDao getMember(String address){

        JSONArray params = JSONArray.parseArray("["+"\""+address+"\""+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName", ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(ContractInfo.CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.DEPLOY_ADDRESS);
        _jsonObj.put("funcName","getMember");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        JSONArray respjsonarr = JSONArray.parseArray(responseStr);
        System.out.println(respjsonarr.toJSONString());
        MemberDao memberDao = new MemberDao();
        memberDao.setCompany(respjsonarr.getString(0));
        memberDao.setLocation(respjsonarr.getString(1));
        memberDao.setTel(respjsonarr.getString(2));
        memberDao.setIncharge(respjsonarr.getString(3));
        memberDao.setMainbusiness(respjsonarr.getString(4));
        memberDao.setBusinesstype(respjsonarr.getIntValue(5));
        memberDao.setUseraddress(respjsonarr.getString(7));
        memberDao.setUpdatetime(respjsonarr.getString(6));
        return  memberDao;

    }

    @ResponseBody
    @PostMapping(path="/getAllmember",produces = MediaType.APPLICATION_JSON_VALUE)
    public String getAllmember(){
        JSONObject _outPut = new JSONObject();
        SqlSession sqlsion = SqlUtil.getSession();
        memberMapper=sqlsion.getMapper(MemberMapper.class);
        ArrayList<MemberDao> memberlist =memberMapper.select();
        _outPut.put("code",200);
        JSONObject js = new JSONObject();
        js.put("list",memberlist);
        _outPut.put("data",js);
        return _outPut.toJSONString();
    }



    @ResponseBody
    @PostMapping(path="/login", produces=MediaType.APPLICATION_JSON_VALUE)
    public String login(@RequestBody JSONObject jsonParam){
        JSONObject _outPut=new JSONObject();

        String username = jsonParam.getString("username");
        System.out.println(username);
        String password = jsonParam.getString("password");
        SqlSession sqlsion = SqlUtil.getSession();
        userMapper=sqlsion.getMapper(UserMapper.class);
        UserDao outus=userMapper.select(username);
        if(outus==null){
            _outPut.put("code",201);
        }else if(outus.getPassword().equals(password)){
            _outPut.put("code",200);
            _outPut.put("role",outus.getRole());
            _outPut.put("username",outus.getUsername());
            _outPut.put("token","lp");
        }else {
            _outPut.put("code",202);
        }

        sqlsion.close();
        return _outPut.toJSONString();

    }

    @ResponseBody
    @PostMapping(path="/createfood", produces= MediaType.APPLICATION_JSON_VALUE)
    public String createfood(@RequestBody JSONObject jsonParam){
        //声明返回对象
        JSONObject _outPut = new JSONObject();

        int id = jsonParam.getIntValue("id");
        String name = (String) jsonParam.get("name");
        String food_type = (String) jsonParam.get("food_type");
        String quality = (String) jsonParam.get("quality");
        String spec = (String) jsonParam.get("spec");
        String other = (String) jsonParam.get("other");


        JSONArray params = JSONArray.parseArray("["+id+","+"\""+name+"\","+"\""+food_type+"\","+"\""+quality+"\","+"\""+spec+"\","+"\""+other+"\""+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName", ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(ContractInfo.CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.DEPLOY_ADDRESS);
        _jsonObj.put("funcName","createFood");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        System.out.println(responseStr);
        JSONObject responseJsonObj = JSON.parseObject(responseStr);
        System.out.println(responseJsonObj.toJSONString());
        String msg = responseJsonObj.getString("message");
        if(msg.equals("Success")){
            int blocknum = responseJsonObj.getIntValue("blockNumber");
            System.out.println(blocknum);
            String blockhash = responseJsonObj.getString("blockHash");
            System.out.println(blockhash);
            SqlSession sqlsion = SqlUtil.getSession();
            foodMapper=sqlsion.getMapper(FoodMapper.class);
            FoodDao fd=getonefood(id);
            FoodDao foodDao=new FoodDao(id,name,food_type,quality,spec,other,fd.getUpdatetime(),blocknum,blockhash);
            int count = foodMapper.insert(foodDao);
            sqlsion.commit();
            if (count>0){
                _outPut.put("code",200);
            }
            sqlsion.close();
        }

        return _outPut.toJSONString();

    }

    @ResponseBody
    @PostMapping(path="/getfood", produces= MediaType.APPLICATION_JSON_VALUE)
    public String getfood(@RequestBody JSONObject jsonParam){
        //声明返回对象
        JSONObject _outPut = new JSONObject();

        int id = jsonParam.getIntValue("id");
        FoodDao fd = getonefood(id);
        SqlSession sqlsion = SqlUtil.getSession();
        foodMapper=sqlsion.getMapper(FoodMapper.class);
        FoodDao foodDao=foodMapper.select(id);
        System.out.println(foodDao);
        if(foodDao!=null){
            fd.setBlocknum(foodDao.getBlocknum());
            fd.setBlockhash(foodDao.getBlockhash());
            _outPut.put("code",200);
            _outPut.put("data",fd);
        }




        return _outPut.toJSONString();

    }

    public FoodDao getonefood(int id){

        JSONArray params = JSONArray.parseArray("["+id+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName", ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(ContractInfo.CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.DEPLOY_ADDRESS);
        _jsonObj.put("funcName","getFood");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        JSONArray respjsonarr = JSONArray.parseArray(responseStr);
        System.out.println(respjsonarr.toJSONString());
        FoodDao foodDao=new FoodDao();
        foodDao.setId(respjsonarr.getIntValue(0));
        foodDao.setName(respjsonarr.getString(1));
        foodDao.setFoodtype(respjsonarr.getString(2));
        foodDao.setQuality(respjsonarr.getString(3));
        foodDao.setSpec(respjsonarr.getString(4));
        foodDao.setOther(respjsonarr.getString(5));
        foodDao.setUpdatetime(respjsonarr.getString(6));
        return  foodDao;

    }

    @ResponseBody
    @PostMapping(path="/getAllFood", produces= MediaType.APPLICATION_JSON_VALUE)
    public String getAllFood (){
        JSONObject outPut=new JSONObject();
        SqlSession sqlsion = SqlUtil.getSession();
        foodMapper=sqlsion.getMapper(FoodMapper.class);
        ArrayList<FoodDao> foodlist = foodMapper.selectAll();
        System.out.println(foodlist.size());
        JSONObject js=new JSONObject();
        js.put("list",foodlist);
        outPut.put("code",200);
        outPut.put("data",js);

        return outPut.toJSONString();


    }


    @ResponseBody
    @PostMapping(path="/createProduce", produces= MediaType.APPLICATION_JSON_VALUE)
    public String createProduce(@RequestBody JSONObject jsonParam){
        //声明返回对象
        JSONObject _outPut = new JSONObject();

        int produceno = jsonParam.getIntValue("order_no");
        int ordertype = jsonParam.getIntValue("order_type");
        int foodid = jsonParam.getIntValue("foodid");
        int price = jsonParam.getIntValue("price");
        int num = jsonParam.getIntValue("num");

        totalorder++;
        JSONArray params = JSONArray.parseArray("["+totalorder+","+produceno+","+ordertype+","+foodid+","+price+","+num+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName", ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(ContractInfo.CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.PRODUCER_ADDRESS);
        _jsonObj.put("funcName","Produces");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        System.out.println(responseStr);
        JSONObject responseJsonObj = JSON.parseObject(responseStr);
        System.out.println(responseJsonObj.toJSONString());
        String msg = responseJsonObj.getString("message");
        if(msg.equals("Success")) {
            int blocknum = responseJsonObj.getIntValue("blockNumber");
            System.out.println(blocknum);
            String blockhash = responseJsonObj.getString("blockHash");
            System.out.println(blockhash);
            SqlSession sqlsion = SqlUtil.getSession();
            produceMapper = sqlsion.getMapper(ProduceMapper.class);
            ProduceDao produceDao = new ProduceDao();
            produceDao.setOrderno(totalorder);
            produceDao.setProduceno(produceno);
            produceDao.setOrdertype(ordertype);
            produceDao.setFoodid(foodid);
            produceDao.setPrice(price);
            produceDao.setNum(num);
            produceDao.setBlocknum(blocknum);
            produceDao.setBlockhash(blockhash);
            ProduceDao pd = getProduce(produceno);
            produceDao.setUpdatetime(pd.getUpdatetime());
            produceDao.setCreateuser(pd.getCreateuser());
            int count = produceMapper.insert(produceDao);
            if(count>0){
                _outPut.put("code",200);
            }
            sqlsion.commit();
            sqlsion.close();
        }

        return _outPut.toJSONString();

    }

    public ProduceDao getProduce(int produceno){

        JSONArray params = JSONArray.parseArray("["+produceno+"]");
        JSONObject _jsonObj = new JSONObject();
        _jsonObj.put("contractName", ContractInfo.CONTRACT_NAME);
        _jsonObj.put("contractAddress",ContractInfo.CONTRACT_ADDRESS);
        _jsonObj.put("contractAbi",JSONArray.parseArray(ContractInfo.CONTRACT_ABI));
        _jsonObj.put("user",ContractInfo.DEPLOY_ADDRESS);
        _jsonObj.put("funcName","getProduce");
        _jsonObj.put("funcParam",params);

        String responseStr = ContractInfo.httpPost(ContractInfo.URL,_jsonObj.toJSONString());
        JSONArray respjsonarr = JSONArray.parseArray(responseStr);
        System.out.println(respjsonarr.toJSONString());
        ProduceDao produceDao = new ProduceDao();
        produceDao.setOrderno(respjsonarr.getIntValue(0));
        produceDao.setProduceno(respjsonarr.getIntValue(1));
        produceDao.setOrdertype(respjsonarr.getIntValue(2));
        produceDao.setFoodid(respjsonarr.getIntValue(3));
        produceDao.setPrice(respjsonarr.getIntValue(4));
        produceDao.setNum(respjsonarr.getIntValue(5));
        produceDao.setUpdatetime(respjsonarr.getString(6));
        produceDao.setCreateuser(respjsonarr.getString(7));
        return  produceDao;

    }


    @ResponseBody
    @PostMapping(path="/getProduce", produces= MediaType.APPLICATION_JSON_VALUE)
    public String getProduce(@RequestBody JSONObject jsonParam){
        //声明返回对象
        JSONObject _outPut = new JSONObject();

        int produceno = jsonParam.getIntValue("id");
        ProduceDao produceDao=getProduce(produceno);
        SqlSession sqlsion = SqlUtil.getSession();
        produceMapper=sqlsion.getMapper(ProduceMapper.class);
        ProduceDao pd=produceMapper.select(produceno);
        if(pd!=null){
            _outPut.put("code",200);
            _outPut.put("data",pd);
        }
        return _outPut.toJSONString();

    }


//    @ResponseBody
//    @PostMapping(path="/order_sum", produces=MediaType.APPLICATION_JSON_VALUE)
//    public String order_sum (){
//        JSONObject _outPut=new JSONObject();
//        JSONObject _jsonObj = new JSONObject();
//        _jsonObj.put("contractName",CONTRACT_NAME);
//        _jsonObj.put("contractAddress",CONTRACT_ADDRESS);
//        _jsonObj.put("contractAbi",JSONArray.parseArray(CONTRACT_ABI));
//        _jsonObj.put("user",DEPLOY_ADDRESS);
//        _jsonObj.put("funcName","allOrder");
//
//        String responseStr = httpPost(URL,_jsonObj.toJSONString());
//        JSONArray jsonarr = JSONArray.parseArray(responseStr);
//        _outPut.put("code",200);
//        _outPut.put("order",jsonarr.getIntValue(0));
//        _outPut.put("produce",jsonarr.getIntValue(1));
//        _outPut.put("buy",jsonarr.getIntValue(2));
//        _outPut.put("transport",jsonarr.getIntValue(3));
//        return _outPut.toJSONString();
//    }

//    @ResponseBody
//    @PostMapping(path="/query_member", produces=MediaType.APPLICATION_JSON_VALUE)
//    public String query_member (){
//        JSONObject _outPut=new JSONObject();
//        JSONObject _jsonObj = new JSONObject();
//        _jsonObj.put("contractName",CONTRACT_NAME);
//        _jsonObj.put("contractAddress",CONTRACT_ADDRESS);
//        _jsonObj.put("contractAbi",JSONArray.parseArray(CONTRACT_ABI));
//        _jsonObj.put("user",DEPLOY_ADDRESS);
//        _jsonObj.put("funcName","allOrder");
//
//        String responseStr = httpPost(URL,_jsonObj.toJSONString());
//        JSONArray jsonarr = JSONArray.parseArray(responseStr);
//        _outPut.put("code",200);
//        _outPut.put("order",jsonarr.getIntValue(0));
//        _outPut.put("produce",jsonarr.getIntValue(1));
//        _outPut.put("buy",jsonarr.getIntValue(2));
//        _outPut.put("transport",jsonarr.getIntValue(3));
//        return _outPut.toJSONString();
//    }





}
