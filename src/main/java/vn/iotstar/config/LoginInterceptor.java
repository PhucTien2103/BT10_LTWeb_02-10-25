package vn.iotstar.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String uri = req.getRequestURI();
        HttpSession session = req.getSession(false);
        boolean logged = (session != null && session.getAttribute("currentUser") != null);

        if (!logged && (uri.startsWith("/user") || uri.startsWith("/admin"))) {
            res.sendRedirect("/login?error=auth");
            return false;
        }
        return true;
    }
}
