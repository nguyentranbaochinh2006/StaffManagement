/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.service;

import fu.swt301.sms.dao.StaffDAO;
import fu.swt301.sms.entity.Staff;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author Lenovo
 */
@ExtendWith(MockitoExtension.class)
public class AuthServiceTest {
    @Mock
    private StaffDAO staffDAO;

    private AuthService authService;

    @BeforeEach
    void setUp() {
        authService = new AuthService(staffDAO);
    }
    
    
    @Test
void loginSuccess() {

    Staff staff = new Staff();
    staff.setStaffID(1);
    staff.setEmail("admin@gmail.com");
    staff.setPassword(BCrypt.hashpw("123456", BCrypt.gensalt()));

    when(staffDAO.getByEmail("admin@gmail.com")).thenReturn(staff);

    Staff result = authService.login("admin@gmail.com", "123456");

    assertNotNull(result);
    assertEquals(1, result.getStaffID());

    verify(staffDAO).resetFailedAttempts(1);
    verify(staffDAO, never()).increaseFailedAttempts(anyInt());
    verify(staffDAO, never()).lockAccount(anyInt());
}

@Test
void loginWrongEmail() {

    when(staffDAO.getByEmail("abc@gmail.com")).thenReturn(null);

    Staff result = authService.login("abc@gmail.com", "123456");

    assertNull(result);

    verify(staffDAO, never()).resetFailedAttempts(anyInt());
    verify(staffDAO, never()).increaseFailedAttempts(anyInt());
    verify(staffDAO, never()).lockAccount(anyInt());
}

@Test
void loginLockedAccount() {

    Staff staff = new Staff();
    staff.setStaffID(1);
    staff.setPassword(BCrypt.hashpw("123456", BCrypt.gensalt()));
    staff.setLockTime(new java.sql.Timestamp(System.currentTimeMillis() + 60000));

    when(staffDAO.getByEmail("admin@gmail.com")).thenReturn(staff);

    Staff result = authService.login("admin@gmail.com", "123456");

    assertNull(result);

    verify(staffDAO, never()).resetFailedAttempts(anyInt());
    verify(staffDAO, never()).increaseFailedAttempts(anyInt());
    verify(staffDAO, never()).lockAccount(anyInt());
}

@Test
void loginExpiredLockSuccess() {

    Staff staff = new Staff();
    staff.setStaffID(1);
    staff.setPassword(BCrypt.hashpw("123456", BCrypt.gensalt()));
    staff.setLockTime(new java.sql.Timestamp(System.currentTimeMillis() - 60000));

    when(staffDAO.getByEmail("admin@gmail.com")).thenReturn(staff);

    Staff result = authService.login("admin@gmail.com", "123456");

    assertNotNull(result);

    verify(staffDAO, times(2)).resetFailedAttempts(1);
}

@Test
void loginWrongPassword() {

    Staff staff = new Staff();
    staff.setStaffID(1);
    staff.setFailedAttempts(2);
    staff.setPassword(BCrypt.hashpw("123456", BCrypt.gensalt()));

    when(staffDAO.getByEmail("admin@gmail.com")).thenReturn(staff);

    Staff result = authService.login("admin@gmail.com", "111111");

    assertNull(result);

    verify(staffDAO).increaseFailedAttempts(1);
    verify(staffDAO, never()).lockAccount(anyInt());
}

@Test
void loginWrongPasswordLockAccount() {

    Staff staff = new Staff();
    staff.setStaffID(1);
    staff.setFailedAttempts(4);
    staff.setPassword(BCrypt.hashpw("123456", BCrypt.gensalt()));

    when(staffDAO.getByEmail("admin@gmail.com")).thenReturn(staff);

    Staff result = authService.login("admin@gmail.com", "111111");

    assertNull(result);

    verify(staffDAO).increaseFailedAttempts(1);
    verify(staffDAO).lockAccount(1);
}
}
