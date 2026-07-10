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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RoleServiceTest {

    @Mock
    private RoleDAO dao;

    private RoleService service;

    @BeforeEach
    void setUp() {
        service = new RoleService(dao);
    }

    @Test
    void getAllRoles() {

        List<Role> list = new ArrayList<>();

        Role role = new Role();
        role.setRoleID(1);
        role.setRoleName("ADMIN");

        list.add(role);

        when(dao.getAllRoles()).thenReturn(list);

        List<Role> result = service.getAllRoles();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("ADMIN", result.get(0).getRoleName());

        verify(dao).getAllRoles();
    }

}
