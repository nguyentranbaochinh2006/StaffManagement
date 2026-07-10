package fu.swt301.sms.servlet;

import fu.swt301.sms.entity.Staff;
import fu.swt301.sms.service.StaffService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/export-staff")
public class ExportStaffServlet extends HttpServlet {

    private final StaffService staffService = new StaffService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition",
                "attachment; filename=staff.csv");

        PrintWriter out = response.getWriter();

        out.println("ID,Code,FullName,Department,Position,Email,Phone,Role,Status");

        List<Staff> list = staffService.getAllStaff();

        for (Staff s : list) {

            out.printf("%d,%s,%s,%s,%s,%s,%s,%s,%s%n",
                    s.getStaffID(),
                    s.getStaffCode(),
                    s.getFullName(),
                    s.getDepartment(),
                    s.getPosition(),
                    s.getEmail(),
                    s.getPhoneNumber(),
                    s.getRole().getRoleName(),
                    s.isIsActive() ? "Active" : "Inactive");
        }

        out.flush();
        out.close();
    }
}