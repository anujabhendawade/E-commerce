package com.aadiandjava.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.aadiandjava.entity.Product;
import com.aadiandjava.entity.AdminUser;
import com.aadiandjava.service.ProductService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@GetMapping("/admin/products/delete/{id}")
	public String deleteProduct(@PathVariable Integer id,RedirectAttributes redirectAttributes) {
		productService.deleteProductById(id);
		redirectAttributes.addFlashAttribute("successMessage", "Product deleted successfully!");
		return "redirect:/admin/products";
	}

	@GetMapping("/admin/products/update")
	public String updateForm(Model model,HttpSession httpSession,@RequestParam("id") Integer id) {
//		Product product = new Product();
		Product product  = productService.getProductById(id);
		AdminUser user  = (AdminUser)httpSession.getAttribute("loggedInUser");
		if(user == null) {
			return "redirect:/admin-login";
		}
		model.addAttribute("product", product);
		return "product/updateForm";
	}

	@GetMapping("/admin/products/add")
	public String showProductForm(Model model,HttpSession httpSession) {
		Product product = new Product();
		AdminUser user  = (AdminUser)httpSession.getAttribute("loggedInUser");
		if(user == null) {
			return "redirect:/admin-login";
		}
		model.addAttribute("product", product);
		return "product/productForm";
	}
	
	@PostMapping("/product/save")
	public String saveProduct(@Valid Product product,BindingResult result,Model model,HttpSession httpSession,RedirectAttributes redirectAttributes,@RequestParam(required = false) Integer id) {
		//logic to save product
//		System.out.println("Product Id: "+id);
		

		if(result.hasErrors()) {
			return "product/productForm";
		}
		Product p = null;
		if(id!=null) {
			 p = productService.getProductById(id); //null
		}
      
		
		if(p!=null) {
			productService.saveProduct(product);//update
			redirectAttributes.addFlashAttribute("successMessage", "Product Updated successfully!");

		}
		else {
		productService.saveProduct(product); //insert
		
		redirectAttributes.addFlashAttribute("successMessage", "Product saved successfully!");
		}
		return "redirect:/admin/products";
	}
	@GetMapping("/admin/products")
	public String showProductList(Model model,HttpSession httpSession) {
		AdminUser user  = (AdminUser)httpSession.getAttribute("loggedInUser");
		if(user == null) {
			return "redirect:/admin-login";
		}
		//logic to get product list
		 List<Product> products= productService.getAllProducts();
		 model.addAttribute("totalProducts", products.size());
		 model.addAttribute("products", products);
		return "product/allproducts";
	}
}
