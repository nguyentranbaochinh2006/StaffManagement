/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.service;

/**
 *
 * @author Lenovo
 */

import fu.swt301.sms.dao.StaffDAO;
import fu.swt301.sms.entity.Staff;
import java.sql.SQLException;

import java.util.List;

public class StaffService {

    private final StaffDAO dao;

    public StaffService() {
        this(new StaffDAO());
    }

    public StaffService(StaffDAO dao) {
        this.dao = dao;
    }

    public List<Staff> getAllStaff() {
        return dao.getAllStaff();
    }

    
    public Staff getStaffById(int id) {
    return dao.getStaffById(id);
}

public void createStaff(Staff staff) {
    dao.createStaff(staff);
}

public void updateStaff(Staff staff) {
    dao.updateStaff(staff);
}

public void deleteStaff(int id) {
    dao.deleteStaff(id);
}

public boolean isEmailExists(String email, int id)
        throws SQLException, ClassNotFoundException {
    return dao.isEmailExists(email, id);
}

public boolean isFullNameExists(String fullName, int id)
        throws SQLException, ClassNotFoundException {
    return dao.isFullNameExists(fullName, id);
}

public boolean isPhoneNumberExists(String phone, int id)
        throws SQLException, ClassNotFoundException {
    return dao.isPhoneNumberExists(phone, id);
}

    public List<Staff> getStaffByFilter(
        String searchCode,
        String searchName,
        String searchDepartment,
        String searchStatus) {

    return dao.getStaffByFilter(
            searchCode,
            searchName,
            searchDepartment,
            searchStatus);
}
    
    
    public List<Staff> getStaffByPage(String code,
                                  String name,
                                  String department,
                                  String status,
                                  int page,
                                  int pageSize) {

    return dao.getStaffByPage(
            code,
            name,
            department,
            status,
            page,
            pageSize);
}

public int getTotalStaff(String code,
                         String name,
                         String department,
                         String status) {

    return dao.getTotalStaff(
            code,
            name,
            department,
            status);
}
    
    
}