package vn.iotstar.controller.admin;

import vn.iotstar.entity.Category;
import vn.iotstar.repo.CategoryRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/category")
@RequiredArgsConstructor
public class AdminCategoryController {
    private final CategoryRepository repo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", repo.findAll());
        model.addAttribute("item", new Category());
        return "admin/category/index";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("item") Category item, BindingResult rs, Model model) {
        if (rs.hasErrors()) {
            model.addAttribute("items", repo.findAll());
            return "admin/category/index";
        }
        repo.save(item);
        return "redirect:/admin/category";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("item", repo.findById(id).orElseThrow());
        model.addAttribute("items", repo.findAll());
        return "admin/category/index";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("item") Category item, BindingResult rs, Model model) {
        if (rs.hasErrors()) {
            model.addAttribute("items", repo.findAll());
            return "admin/category/index";
        }
        item.setId(id);
        repo.save(item);
        return "redirect:/admin/category";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/admin/category";
    }
}
