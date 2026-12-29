package com.lagou.controller;

import com.lagou.domain.Menu;
import com.lagou.domain.ResponseResult;
import com.lagou.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @RequestMapping("/findAllMenu")
    public ResponseResult findAllMenu() {

        List<Menu> list = menuService.findAllMenu();

        ResponseResult result = new ResponseResult(true, 200, "查询所有菜单列表成功", list);
        return result;
    }

    @RequestMapping("/findMenuInfoById")
    public ResponseResult findMenuInfoById(Integer id) {

        Map<String, Object> map = new HashMap<>();
        ResponseResult result;

        if (id == -1) {

            List<Menu> list = menuService.findSubMenuListByPid(-1);

            map.put("menuInfo", null);
            map.put("parentMenuList", list);
            result = new ResponseResult(true, 200, "添加回显成功", map);
        } else {

            Menu menu = menuService.findMenuById(id);
            List<Menu> list = menuService.findSubMenuListByPid(-1);

            map.put("menuInfo", menu);
            map.put("parentMenuList", list);
            result = new ResponseResult(true, 200, "修改回显成功", map);
        }

        return result;
    }
}
