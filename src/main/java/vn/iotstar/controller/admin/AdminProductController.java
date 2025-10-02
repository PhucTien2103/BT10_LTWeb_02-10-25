package vn.iotstar.controller.admin;

import vn.iotstar.entity.Product;
import vn.iotstar.repo.CategoryRepository;
import vn.iotstar.repo.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/product")
@RequiredArgsConstructor
public class AdminProductController {
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", productRepo.findAll());
        return "admin/product/index";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("item", new Product());
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/product/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("item") Product item, BindingResult rs, Model model) {
        if (rs.hasErrors()) {
            model.addAttribute("categories", categoryRepo.findAll());
            return "admin/product/form";
        }
        productRepo.save(item);
        return "redirect:/admin/product";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", productRepo.findById(id).orElseThrow());
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/product/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("item") Product item, BindingResult rs, Model model) {
        if (rs.hasErrors()) {
            model.addAttribute("categories", categoryRepo.findAll());
            return "admin/product/form";
        }
        item.setId(id);
        productRepo.save(item);
        return "redirect:/admin/product";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        productRepo.deleteById(id);
        return "redirect:/admin/product";
    }
}
