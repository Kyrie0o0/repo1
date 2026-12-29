package com.lagou.controller;

import com.lagou.domain.Menu;
import com.lagou.domain.ResponseResult;
import com.lagou.domain.Role;
import com.lagou.domain.RoleMenuVo;
import com.lagou.service.MenuService;
import com.lagou.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private MenuService menuService;

    @RequestMapping("/findAllRole")
    public ResponseResult findAllRole(@RequestBody Role role) {

        List<Role> list = roleService.findAllRole(role);
        ResponseResult result = new ResponseResult(true, 200, "查询角色列表成功", list);

        return result;
    }

    @RequestMapping("/findAllMenu")
    public ResponseResult findSubMenuListByPid() {

        List<Menu> list = menuService.findSubMenuListByPid(-1);
        Map<String, Object> map = new HashMap<>();
        map.put("parentMenuList", list);
        ResponseResult result = new ResponseResult(true, 200, "", map);

        return result;
    }

    @RequestMapping("/findMenuByRoleId")
    public ResponseResult findMenuByRoleId(Integer roleId) {

        List<Integer> list = roleService.findMenuByRoleId(roleId);

        ResponseResult result = new ResponseResult(true, 200, "查询关联菜单成功", list);

        return result;
    }

    @RequestMapping("/RoleContextMenu")
    public ResponseResult roleContextMenu(@RequestBody RoleMenuVo roleMenuVo) {

        roleService.roleContextMenu(roleMenuVo);

        ResponseResult result = new ResponseResult(true, 200, "为角色分配菜单列表成功", null);

        return result;
    }


    @RequestMapping("/deleteRole")
    public ResponseResult deleteRole(Integer id) {

        roleService.deleteRole(id);

        ResponseResult result = new ResponseResult(true, 200, "删除角色成功", null);
        return result;
    }
}
