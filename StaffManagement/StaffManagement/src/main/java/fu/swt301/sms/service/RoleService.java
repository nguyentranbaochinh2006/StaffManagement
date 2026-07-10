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
      private final RoleDAO dao = new RoleDAO();

    public List<Role> getAllRoles() {
        return dao.getAllRoles();
    }

}
