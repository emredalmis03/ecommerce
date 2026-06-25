package com.ecommerce.productcatalog.controller.web;

import com.ecommerce.productcatalog.dto.CategoryResponseDto;
import com.ecommerce.productcatalog.dto.ProductRequestDto;
import com.ecommerce.productcatalog.dto.ProductResponseDto;
import com.ecommerce.productcatalog.exception.ResourceNotFoundException;
import com.ecommerce.productcatalog.service.CategoryService;
import com.ecommerce.productcatalog.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductWebController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.getAll());
        return "products/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new ProductRequestDto());
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("formAction", "/products");
        model.addAttribute("pageTitle", "Yeni Urun");
        return "products/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("product") ProductRequestDto product,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareFormModel(model, "/products", "Yeni Urun");
            return "products/form";
        }

        productService.create(product);
        redirectAttributes.addFlashAttribute("successMessage", "Urun basariyla eklendi.");
        return "redirect:/products";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        ProductResponseDto existing = productService.getById(id);
        ProductRequestDto product = ProductRequestDto.builder()
                .name(existing.getName())
                .description(existing.getDescription())
                .price(existing.getPrice())
                .stockQuantity(existing.getStockQuantity())
                .categoryId(existing.getCategory() != null ? existing.getCategory().getId() : null)
                .build();

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAll());
        model.addAttribute("formAction", "/products/" + id);
        model.addAttribute("pageTitle", "Urun Guncelle");
        return "products/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("product") ProductRequestDto product,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareFormModel(model, "/products/" + id, "Urun Guncelle");
            return "products/form";
        }

        productService.update(id, product);
        redirectAttributes.addFlashAttribute("successMessage", "Urun basariyla guncellendi.");
        return "redirect:/products";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        productService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Urun basariyla silindi.");
        return "redirect:/products";
    }

    @ExceptionHandler({ResourceNotFoundException.class, IllegalArgumentException.class})
    public String handleWebExceptions(RuntimeException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        return "redirect:/products";
    }

    private void prepareFormModel(Model model, String formAction, String pageTitle) {
        List<CategoryResponseDto> categories = categoryService.getAll();
        model.addAttribute("categories", categories);
        model.addAttribute("formAction", formAction);
        model.addAttribute("pageTitle", pageTitle);
    }
}

