package vn.iotstar.controller;

import vn.iotstar.dto.LoginForm;
import vn.iotstar.entity.User;
import vn.iotstar.repo.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
public class AuthController {
    private final UserRepository userRepo;
    public AuthController(UserRepository userRepo) { this.userRepo = userRepo; }

    @GetMapping("/login")
    public String loginPage(Model model, @RequestParam(value="error", required=false) String error) {
        model.addAttribute("loginForm", new LoginForm());
        model.addAttribute("error", error);
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@Valid @ModelAttribute("loginForm") LoginForm form,
                          BindingResult result,
                          HttpServletRequest request) {

        if (result.hasErrors()) return "login";

        Optional<User> userOpt = userRepo.findByEmailAndPassword(form.getEmail(), form.getPassword());
        if (userOpt.isEmpty() || Boolean.FALSE.equals(userOpt.get().getEnabled())) {
            result.reject("auth.failed", "Email hoặc mật khẩu không đúng");
            return "login";
        }

        User user = userOpt.get();
        HttpSession session = request.getSession(true);
        session.setAttribute("currentUser", user);

        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            return "redirect:/admin/home";
        }
        return "redirect:/user/home";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) session.invalidate();
        return "redirect:/login";
    }
}
