package com.lagou.controller;

import com.github.pagehelper.PageInfo;
import com.lagou.domain.ResponseResult;
import com.lagou.domain.Role;
import com.lagou.domain.User;
import com.lagou.domain.UserVo;
import com.lagou.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @RequestMapping("/findAllUserByPage")
    public ResponseResult findAllUserByPage(@RequestBody UserVo userVo) {

        PageInfo pageInfo = userService.findAllUserByPage(userVo);
        ResponseResult result = new ResponseResult(true, 200, "分页多条件查询成功", pageInfo);

        return result;
    }

    @RequestMapping("/updateUserStatus")
    public ResponseResult updateUserStatus(Integer id, String status) {

        if("ENABLE".equalsIgnoreCase(status)){
            status = "DISABLE";
        }else{
            status = "ENABLE";
        }
        userService.updateUserStatus(id, status);

        return new ResponseResult(true, 200, "修改用户状态成功", status);
    }

    @RequestMapping("/login")
    public ResponseResult login(User user, HttpServletRequest request) throws Exception {

        User u = userService.login(user);

        if (u != null) {

            HttpSession session = request.getSession();
            String access_token = UUID.randomUUID().toString();
            session.setAttribute("access_token", access_token);
            session.setAttribute("user_id", u.getId());

            Map<String, Object> map = new HashMap<>();
            map.put("access_token", access_token);
            map.put("user_id", u.getId());

            return new ResponseResult(true, 200, "登录成功", map);

        } else {
            return new ResponseResult(true, 400, "用户名或密码错误", null);
        }
    }

    @RequestMapping("/findUserRoleById")
    public ResponseResult findUserRoleById(Integer id) {

        List<Role> list = userService.findUserRelationRoleById(id);

        return new ResponseResult(true, 200, "分配角色回显成功", list);
    }

    @RequestMapping("/userContextRole")
    public ResponseResult userContextRole(@RequestBody UserVo userVo) {

        userService.userContextRole(userVo);

        return new ResponseResult(true, 200, "分配角色成功", null);
    }

    @RequestMapping("/getUserPermissions")
    public ResponseResult getUserPermissions(HttpServletRequest request) {

        String header_token = request.getHeader("Authorization");
        String session_token = (String) request.getSession().getAttribute("access_token");

        if (header_token.equals(session_token)) {

            Integer user_id = (Integer) request.getSession().getAttribute("user_id");

            ResponseResult result = userService.getUserPermissions(user_id);
            return result;
        } else {
            return new ResponseResult(false, 400, "获取菜单信息失败", null);
        }
    }
}
