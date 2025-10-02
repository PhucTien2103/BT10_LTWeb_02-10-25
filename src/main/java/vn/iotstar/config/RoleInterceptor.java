package vn.iotstar.config;

import vn.iotstar.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class RoleInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String uri = req.getRequestURI();
        HttpSession session = req.getSession(false);
        User u = (session != null) ? (User) session.getAttribute("currentUser") : null;

        if (uri.startsWith("/admin")) {
            if (u == null || !"ADMIN".equalsIgnoreCase(u.getRole())) {
                res.sendRedirect("/login?error=forbidden");
                return false;
            }
        } else if (uri.startsWith("/user")) {
            if (u == null || !( "USER".equalsIgnoreCase(u.getRole()) || "ADMIN".equalsIgnoreCase(u.getRole()) )) {
                res.sendRedirect("/login?error=forbidden");
                return false;
            }
        }
        return true;
    }
}
