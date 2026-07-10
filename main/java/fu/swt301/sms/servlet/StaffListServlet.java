package fu.swt301.sms.servlet;

import fu.swt301.sms.entity.Staff;
import fu.swt301.sms.service.StaffService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/staff-list")
public class StaffListServlet extends HttpServlet {

    private final StaffService staffService = new StaffService();

    @Override
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    String searchCode = request.getParameter("searchCode");
    String searchName = request.getParameter("searchName");
    String searchDepartment = request.getParameter("searchDepartment");
    String searchStatus = request.getParameter("searchStatus");

    int page = 1;
int pageSize = 5;

try {
    page = Integer.parseInt(request.getParameter("page"));
} catch (NumberFormatException e) {
    page = 1;
}
    
    List<Staff> staffList = staffService.getStaffByPage(
        searchCode,
        searchName,
        searchDepartment,
        searchStatus,
        page,
        pageSize);
    
    int totalStaff = staffService.getTotalStaff(
        searchCode,
        searchName,
        searchDepartment,
        searchStatus);

int totalPage = (int) Math.ceil((double) totalStaff / pageSize);

request.setAttribute("currentPage", page);
request.setAttribute("totalPage", totalPage);

    request.setAttribute("staffList", staffList);

    request.getRequestDispatcher("staff-list.jsp")
            .forward(request, response);
}
}