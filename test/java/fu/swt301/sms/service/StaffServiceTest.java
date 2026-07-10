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

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Lenovo
 */
@ExtendWith(MockitoExtension.class)
public class StaffServiceTest {
    @Mock
    private StaffDAO dao;

    private StaffService service;

    @BeforeEach
    void setUp() {
        service = new StaffService(dao);
    }

    @Test
    void getAllStaff() {
        List<Staff> list = new ArrayList<>();
        list.add(new Staff());

        when(dao.getAllStaff()).thenReturn(list);

        assertEquals(1, service.getAllStaff().size());

        verify(dao).getAllStaff();
    }

    @Test
    void getStaffById() {

        Staff staff = new Staff();
        staff.setStaffID(1);

        when(dao.getStaffById(1)).thenReturn(staff);

        assertEquals(1, service.getStaffById(1).getStaffID());

        verify(dao).getStaffById(1);
    }

    @Test
    void createStaff() {

        Staff staff = new Staff();

        service.createStaff(staff);

        verify(dao).createStaff(staff);
    }

    @Test
    void updateStaff() {

        Staff staff = new Staff();

        service.updateStaff(staff);

        verify(dao).updateStaff(staff);
    }

    @Test
    void deleteStaff() {

        service.deleteStaff(1);

        verify(dao).deleteStaff(1);
    }

    @Test
    void isEmailExists() throws SQLException, ClassNotFoundException {

        when(dao.isEmailExists("a@gmail.com", 1)).thenReturn(true);

        assertTrue(service.isEmailExists("a@gmail.com", 1));
    }

    @Test
    void isFullNameExists() throws SQLException, ClassNotFoundException {

        when(dao.isFullNameExists("Nguyen Van A", 1)).thenReturn(true);

        assertTrue(service.isFullNameExists("Nguyen Van A", 1));
    }

    @Test
    void isPhoneNumberExists() throws SQLException, ClassNotFoundException {

        when(dao.isPhoneNumberExists("0123456789", 1)).thenReturn(true);

        assertTrue(service.isPhoneNumberExists("0123456789", 1));
    }

    @Test
    void getStaffByFilter() {

        List<Staff> list = new ArrayList<>();

        when(dao.getStaffByFilter("", "", "", ""))
                .thenReturn(list);

        assertNotNull(service.getStaffByFilter("", "", "", ""));
    }

    @Test
    void getStaffByPage() {

        List<Staff> list = new ArrayList<>();

        when(dao.getStaffByPage("", "", "", "", 1, 5))
                .thenReturn(list);

        assertNotNull(service.getStaffByPage("", "", "", "", 1, 5));
    }

    @Test
    void getTotalStaff() {

        when(dao.getTotalStaff("", "", "", ""))
                .thenReturn(100);

        assertEquals(100,
                service.getTotalStaff("", "", "", ""));
    }

}
