package fu.swt301.sms.filter;

import fu.swt301.sms.entity.Staff;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/*")
public class AuthFilter extends HttpFilter {

    @Override
    protected void doFilter(HttpServletRequest request,
                            HttpServletResponse response,
                            FilterChain chain)
            throws IOException, ServletException {

        String uri = request.getRequestURI();

        // Các trang public
        if (uri.endsWith("login")
                || uri.endsWith("login.jsp")
                || uri.contains("/css/")
                || uri.contains("/js/")
                || uri.contains("/images/")) {

            chain.doFilter(request, response);
            return;
        }

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect("login");
            return;
        }

        Staff user = (Staff) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        // Chỉ Admin mới được CRUD
        if (uri.contains("staff-crud")
                && user.getRole().getRoleID() != 1) {

            response.sendRedirect("staff-list");
            return;
        }

        chain.doFilter(request, response);
    }
}