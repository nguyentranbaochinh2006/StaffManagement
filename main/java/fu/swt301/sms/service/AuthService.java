package fu.swt301.sms.service;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */

import fu.swt301.sms.dao.StaffDAO;
import fu.swt301.sms.entity.Staff;


import java.sql.Timestamp;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private final StaffDAO staffDAO;

    public AuthService() {
    this(new StaffDAO());
}

public AuthService(StaffDAO staffDAO) {
    this.staffDAO = staffDAO;
}

    public Staff login(String email, String password) {

    Staff staff = staffDAO.getByEmail(email);

    if (staff == null) {
        return null;
    }

    // Tài khoản đang bị khóa
    if (staff.getLockTime() != null
            && staff.getLockTime().after(new Timestamp(System.currentTimeMillis()))) {
        return null;
    }

    
    // Hết thời gian khóa
if (staff.getLockTime() != null
        && !staff.getLockTime().after(new Timestamp(System.currentTimeMillis()))) {
    staffDAO.resetFailedAttempts(staff.getStaffID());
}
    // Sai mật khẩu
    if (!BCrypt.checkpw(password, staff.getPassword())) {

        staffDAO.increaseFailedAttempts(staff.getStaffID());

        if (staff.getFailedAttempts() + 1 >= 5) {
            staffDAO.lockAccount(staff.getStaffID());
        }

        return null;
    }

    // Đăng nhập thành công
    staffDAO.resetFailedAttempts(staff.getStaffID());

    return staff;
}

}