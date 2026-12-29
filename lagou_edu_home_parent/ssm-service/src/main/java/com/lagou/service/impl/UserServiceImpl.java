package com.lagou.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lagou.dao.UserMapper;
import com.lagou.domain.*;
import com.lagou.service.UserService;
import com.lagou.utils.Md5;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public PageInfo findAllUserByPage(UserVo userVo) {

        PageHelper.startPage(userVo.getCurrentPage(), userVo.getPageSize());
        List<User> list = userMapper.findAllUserByPage(userVo);
        PageInfo<User> pageInfo = new PageInfo<>(list);

        return pageInfo;
    }

    @Override
    public void updateUserStatus(int id, String status) {

        userMapper.updateUserStatus(id, status);
    }

    @Override
    public User login(User user) throws Exception {

        User u = userMapper.login(user);

        if (u != null && Md5.verify(user.getPassword(), "lagou", u.getPassword())) {
            return u;
        } else {
            return null;
        }
    }

    @Override
    public List<Role> findUserRelationRoleById(Integer id) {

        List<Role> list = userMapper.findUserRelationRoleById(id);
        return list;
    }

    @Override
    public void userContextRole(UserVo userVo) {

        userMapper.deleteUserContextRole(userVo.getUserId());

        User_Role_relation urr = new User_Role_relation();
        Date date = new Date();

        urr.setUserId(userVo.getUserId());
        urr.setCreatedTime(date);
        urr.setUpdatedTime(date);
        urr.setCreatedBy("system");
        urr.setUpdatedby("system");

        for (Integer roleId : userVo.getRoleIdList()) {

            urr.setRoleId(roleId);
            userMapper.userContextRole(urr);
        }
    }

    @Override
    public ResponseResult getUserPermissions(Integer userId) {

        List<Role> roles = userMapper.findUserRelationRoleById(userId);
        List<Integer> roleIds = new ArrayList<>();

        for (Role role : roles) {
            roleIds.add(role.getId());
        }

        List<Menu> parentMenus = userMapper.findParentMenuByRoleId(roleIds);

        for (Menu parentMenu : parentMenus) {

            List<Menu> subMenus = userMapper.findSubMenuByPid(parentMenu.getId());
            parentMenu.setSubMenuList(subMenus);
        }

        List<Resource> resourceList = userMapper.findResourceByRoleId(roleIds);

        Map<String, Object> map = new HashMap<>();
        map.put("menuList", parentMenus);
        map.put("resourceList", resourceList);

        return new ResponseResult(true, 200, "获取用户权限信息成功", map);
    }
}
