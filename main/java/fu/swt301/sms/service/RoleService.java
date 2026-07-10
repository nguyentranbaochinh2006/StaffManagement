/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.service;

/**
 *
 * @author Lenovo
 */
import fu.swt301.sms.dao.RoleDAO;
import fu.swt301.sms.entity.Role;
import java.util.List;



public class RoleService {

    private final RoleDAO dao;

    public RoleService() {
        this(new RoleDAO());
    }

    public RoleService(RoleDAO dao) {
        this.dao = dao;
    }

    public List<Role> getAllRoles() {
        return dao.getAllRoles();
    }

}
