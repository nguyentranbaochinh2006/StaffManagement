/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.dao;

/**
 *
 * @author Lenovo
 */
import fu.swt301.sms.entity.Role;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RoleDAOTest {
    private final RoleDAO roleDAO = new RoleDAO();

    @Test
    public void testGetAllRoles() {

        List<Role> roles = roleDAO.getAllRoles();

        assertNotNull(roles);
        assertFalse(roles.isEmpty());

        assertTrue(
                roles.stream().anyMatch(r ->
                        r.getRoleName().equalsIgnoreCase("Admin"))
        );

        assertTrue(
                roles.stream().anyMatch(r ->
                        r.getRoleName().equalsIgnoreCase("User"))
        );
    }
}
