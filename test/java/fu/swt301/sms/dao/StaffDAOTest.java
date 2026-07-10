/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.dao;

/**
 *
 * @author Lenovo
 */


import fu.swt301.sms.entity.Staff;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import fu.swt301.sms.entity.Role;
import java.math.BigDecimal;
import java.sql.Date;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StaffDAOTest {
    private StaffDAO staffDAO;

    @BeforeEach
    void setUp() {
        staffDAO = new StaffDAO();
    }

    
    //read
    @Test
    public void testGetByEmail_ExistingEmail() {

        Staff staff = staffDAO.getByEmail("admin@gmail.com");

        assertNotNull(staff);
        assertEquals("Administrator", staff.getFullName());
        assertEquals("admin@gmail.com", staff.getEmail());
        assertNotNull(staff.getRole());
        assertEquals("Admin", staff.getRole().getRoleName());
    }

    @Test
    public void testGetByEmail_NotFound() {

        Staff staff = staffDAO.getByEmail("notfound@gmail.com");

        assertNull(staff);
    }

    @Test
    public void testGetStaffById_Existing() {

        Staff staff = staffDAO.getStaffById(1);

        assertNotNull(staff);
        assertEquals(1, staff.getStaffID());
        assertEquals("Administrator", staff.getFullName());
        assertEquals("admin@gmail.com", staff.getEmail());
    }

    @Test
    public void testGetStaffById_NotFound() {

        Staff staff = staffDAO.getStaffById(99999);

        assertNull(staff);
    }

    @Test
    public void testGetAllStaff() {

        List<Staff> list = staffDAO.getAllStaff();

        assertNotNull(list);

        assertFalse(list.isEmpty());

        assertTrue(list.size() >= 11);
    }

    @Test
    public void testGetTotalStaff_NoFilter() {
 
        int total = staffDAO.getTotalStaff(
                null,
                null,
                null,
                null
        );

        assertTrue(total >= 11);}
    
    
    //filter + validation
    
        @Test
    public void testGetStaffByFilter_Name() {

        List<Staff> list = staffDAO.getStaffByFilter(
                null,
                "Administrator",
                null,
                null
        );

        assertNotNull(list);
        assertFalse(list.isEmpty());

        assertTrue(
                list.stream().allMatch(s ->
                        s.getFullName().contains("Administrator"))
        );
    }

    @Test
    public void testGetStaffByFilter_Department() {

        List<Staff> list = staffDAO.getStaffByFilter(
                null,
                null,
                "IT",
                null
        );

        assertNotNull(list);

        assertTrue(
                list.stream().allMatch(s ->
                        s.getDepartment().contains("IT"))
        );
    }

    @Test
    public void testGetStaffByFilter_StatusActive() {

        List<Staff> list = staffDAO.getStaffByFilter(
                null,
                null,
                null,
                "true"
        );

        assertNotNull(list);

        assertTrue(
                list.stream().allMatch(Staff::isIsActive)
        );
    }

    @Test
    public void testGetStaffByFilter_Code() {

        List<Staff> list = staffDAO.getStaffByFilter(
                "ADM",
                null,
                null,
                null
        );

        assertNotNull(list);

        assertFalse(list.isEmpty());

        assertEquals(
                "ADM001",
                list.get(0).getStaffCode()
        );
    }

    @Test
    public void testIsEmailExists_ExistingEmail() throws Exception {

        assertTrue(
                staffDAO.isEmailExists(
                        "admin@gmail.com",
                        0
                )
        );
    }

    @Test
    public void testIsEmailExists_NewEmail() throws Exception {

        assertFalse(
                staffDAO.isEmailExists(
                        "newemail@gmail.com",
                        0
                )
        );
    }

    @Test
    public void testIsPhoneExists() throws Exception {

        assertTrue(
                staffDAO.isPhoneNumberExists(
                        "0123456789",
                        0
                )
        );

        assertFalse(
                staffDAO.isPhoneNumberExists(
                        "0999999999",
                        0
                )
        );
    }

    @Test
    public void testIsFullNameExists() throws Exception {

        assertTrue(
                staffDAO.isFullNameExists(
                        "Administrator",
                        0
                )
        );

        assertFalse(
                staffDAO.isFullNameExists(
                        "Someone Else",
                        0
                )
        );
    }
   
    
    @Test
public void testCheckLogin_ExistingUser() {

    Staff staff = staffDAO.checkLogin(
            "admin@gmail.com",
            "123"
    );

    assertNotNull(staff);
    assertEquals("Administrator", staff.getFullName());
}

@Test
public void testCheckLogin_UserNotFound() {

    Staff staff = staffDAO.checkLogin(
            "abcxyz@gmail.com",
            "123"
    );

    assertNull(staff);
}

@Test
public void testGetStaffByPage_FirstPage() {

    List<Staff> list = staffDAO.getStaffByPage(
            null,
            null,
            null,
            null,
            1,
            5
    );

    assertNotNull(list);

    assertFalse(list.isEmpty());

    assertTrue(list.size() <= 5);
}

@Test
public void testGetStaffByPage_FilterDepartment() {

    List<Staff> list = staffDAO.getStaffByPage(
            null,
            null,
            "IT",
            null,
            1,
            10
    );

    assertNotNull(list);

    assertTrue(
            list.stream().allMatch(s ->
                    s.getDepartment().contains("IT"))
    );
}

@Test
public void testIncreaseFailedAttempts() {

    Staff before = staffDAO.getStaffById(1);

    staffDAO.increaseFailedAttempts(1);

    Staff after = staffDAO.getStaffById(1);

    assertEquals(
            before.getFailedAttempts() + 1,
            after.getFailedAttempts()
    );

    staffDAO.resetFailedAttempts(1);
}

@Test
public void testResetFailedAttempts() {

    staffDAO.increaseFailedAttempts(1);

    staffDAO.resetFailedAttempts(1);

    Staff staff = staffDAO.getStaffById(1);

    assertEquals(0, staff.getFailedAttempts());

    assertNull(staff.getLockTime());
}

@Test
public void testLockAccount() {

    staffDAO.lockAccount(1);

Staff staff = staffDAO.getStaffById(1);

assertEquals(5, staff.getFailedAttempts());

assertNotNull(staff.getLockTime());

staffDAO.resetFailedAttempts(1);

Staff reset = staffDAO.getStaffById(1);

assertEquals(0, reset.getFailedAttempts());

assertNull(reset.getLockTime());
}






private Staff buildTestStaff() {

    Staff staff = new Staff();

    Role role = new Role();
    role.setRoleID(2);

    long time = System.currentTimeMillis();
String suffix = String.valueOf(System.currentTimeMillis());
    staff.setStaffCode("TEST" + time);
    staff.setFullName("JUnit Test");
    staff.setDateOfBirth(Date.valueOf("2000-01-01"));
    staff.setGender(true);
    

staff.setPhoneNumber(
        "09" + suffix.substring(suffix.length() - 8)
);
    staff.setEmail("test" + time + "@gmail.com");
    staff.setPassword("123456");
    staff.setDepartment("IT");
    staff.setPosition("Tester");
    staff.setSalary(new BigDecimal("1000"));
    staff.setHireDate(Date.valueOf("2024-01-01"));
    staff.setRole(role);
    staff.setIsActive(true);
    
    return staff;
}

@Test
public void testCreateStaff() {

    Staff staff = buildTestStaff();

    staffDAO.createStaff(staff);

    Staff result = staffDAO.getByEmail(staff.getEmail());

    assertNotNull(result);

    assertEquals(
            staff.getEmail(),
            result.getEmail()
    );

    staffDAO.deleteStaff(result.getStaffID());
}


@Test
public void testUpdateStaff() {

    Staff staff = buildTestStaff();

    staffDAO.createStaff(staff);

    Staff created = staffDAO.getByEmail(staff.getEmail());

    assertNotNull(created);

    created.setFullName("Updated Name");

    created.setDepartment("HR");

    staffDAO.updateStaff(created);

    Staff updated =
            staffDAO.getStaffById(created.getStaffID());

    assertEquals(
            "Updated Name",
            updated.getFullName()
    );

    assertEquals(
            "HR",
            updated.getDepartment()
    );

    staffDAO.deleteStaff(updated.getStaffID());
}



@Test
public void testDeleteStaff() {

    Staff staff = buildTestStaff();

    staffDAO.createStaff(staff);

    Staff created = staffDAO.getByEmail(staff.getEmail());

    assertNotNull(created);

    int id = created.getStaffID();

    staffDAO.deleteStaff(id);

    Staff deleted = staffDAO.getStaffById(id);

    assertNull(deleted);
}



}


