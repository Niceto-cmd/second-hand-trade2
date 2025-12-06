package com.ctgu.usedcar.controller;


import com.ctgu.usedcar.dao.UserDao;
import com.ctgu.usedcar.pojo.User;
import com.ctgu.usedcar.util.UserPdfUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Controller
public class UserController {

    @Autowired
    UserDao userDao;

    @RequestMapping("/deleteByTel")
    public String delUserByTel(@RequestParam("telNum") String telNum){
        userDao.deleteById(telNum);
        return "redirect:/userlist";
    }

    @RequestMapping("/updateUserBytel")
    public String updateUserBytel(@RequestParam("telNum") String telNum,
                                  Map<String, Object> map){
        Optional<User> list = userDao.findById(telNum);
        User user = list.get();
        map.put("user", user);
        return "user/index";
    }

    @RequestMapping("/saveUpdate")
    public String saveUpdate(@RequestParam("password") String password,
                             @RequestParam("nickname") String nickname,
                             @RequestParam("balance") String balance,
                             @RequestParam("infoIntegrity") String infoIntegrity,
                             @RequestParam("telenum") String telNum){
        User user = userDao.getOne(telNum);
        user.setPassword(password);
        user.setNickname(nickname);
        user.setBalance(balance);
        user.setInfoIntegrity(Integer.parseInt(infoIntegrity));
        userDao.save(user);
        return "redirect:/userlist";
    }
    
    // 新增：导出用户PDF
    @GetMapping("/export/users/pdf")
    public void exportUsersPdf(HttpServletResponse response) throws Exception {
        // 查询所有用户（可根据需求添加筛选条件）
        Page<User> userPage = userDao.findAll(PageRequest.of(0, Integer.MAX_VALUE));
        List<User> userList = userPage.getContent();
        UserPdfUtil.exportUsers(userList, response);
    }


}
