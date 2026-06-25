package com.ecommerce.productcatalog.controller.web;

import com.ecommerce.productcatalog.dto.CategoryRequestDto;
import com.ecommerce.productcatalog.dto.CategoryResponseDto;
import com.ecommerce.productcatalog.exception.ResourceNotFoundException;
import com.ecommerce.productcatalog.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryWebController {

    private final CategoryService categoryService;

    @GetMapping
    public String list(Model model) {
        List<CategoryResponseDto> categories = categoryService.getAll();
        model.addAttribute("categories", categories);
        return "categories/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new CategoryRequestDto());
        model.addAttribute("formAction", "/categories");
        model.addAttribute("pageTitle", "Yeni Kategori");
        return "categories/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("category") CategoryRequestDto category,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/categories");
            model.addAttribute("pageTitle", "Yeni Kategori");
            return "categories/form";
        }

        categoryService.create(category);
        redirectAttributes.addFlashAttribute("successMessage", "Kategori basariyla eklendi.");
        return "redirect:/categories";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        CategoryResponseDto existing = categoryService.getById(id);
        CategoryRequestDto category = CategoryRequestDto.builder()
                .name(existing.getName())
                .description(existing.getDescription())
                .build();

        model.addAttribute("category", category);
        model.addAttribute("formAction", "/categories/" + id);
        model.addAttribute("pageTitle", "Kategori Guncelle");
        return "categories/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("category") CategoryRequestDto category,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formAction", "/categories/" + id);
            model.addAttribute("pageTitle", "Kategori Guncelle");
            return "categories/form";
        }

        categoryService.update(id, category);
        redirectAttributes.addFlashAttribute("successMessage", "Kategori basariyla guncellendi.");
        return "redirect:/categories";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        categoryService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Kategori basariyla silindi.");
        return "redirect:/categories";
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        return "redirect:/categories";
    }

}

