package com.lagou.service.impl;

import com.lagou.dao.RoleMapper;
import com.lagou.domain.Role;
import com.lagou.domain.RoleMenuVo;
import com.lagou.domain.Role_menu_relation;
import com.lagou.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public List<Role> findAllRole(Role role) {

        List<Role> list = roleMapper.findAllRole(role);

        return list;
    }

    @Override
    public List<Integer> findMenuByRoleId(Integer roleId) {

        List<Integer> list = roleMapper.findMenuByRoleId(roleId);

        return list;
    }

    @Override
    public void roleContextMenu(RoleMenuVo roleMenuVo) {

        roleMapper.deleteRoleContextMenu(roleMenuVo.getRoleId());

        Role_menu_relation rmr = new Role_menu_relation();
        rmr.setRoleId(roleMenuVo.getRoleId());
        Date date = new Date();
        rmr.setCreatedTime(date);
        rmr.setUpdatedTime(date);
        rmr.setCreatedBy("system");
        rmr.setUpdatedby("system");

        for (int mid : roleMenuVo.getMenuIdList()) {

            rmr.setMenuId(mid);
            roleMapper.roleContextMenu(rmr);
        }
    }

    @Override
    public void deleteRole(Integer roleId) {

        roleMapper.deleteRoleContextMenu(roleId);
        roleMapper.deleteRole(roleId);
    }
}
