package org.example.javaweb_ss9_bai4.controller;


import org.example.javaweb_ss9_bai4.model.SellerRegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("sellerForm")
public class SellerRegistrationController {

    @ModelAttribute("sellerForm")
    public SellerRegistrationForm createSellerForm() {
        return new SellerRegistrationForm();
    }

    // =========================
    // BƯỚC 1 - Thông tin cá nhân
    // =========================
    @GetMapping("/register/step1")
    public String showStep1(@ModelAttribute("sellerForm") SellerRegistrationForm sellerForm) {
        return "register-step1";
    }

    @PostMapping("/register/step1")
    public String processStep1(@ModelAttribute("sellerForm") SellerRegistrationForm sellerForm) {
        return "redirect:/register/step2";
    }

    // =========================
    // BƯỚC 2 - Thông tin gian hàng
    // =========================
    @GetMapping("/register/step2")
    public String showStep2(@ModelAttribute("sellerForm") SellerRegistrationForm sellerForm) {
        return "register-step2";
    }

    @PostMapping("/register/step2")
    public String processStep2(@ModelAttribute("sellerForm") SellerRegistrationForm sellerForm) {
        return "redirect:/register/step3";
    }

    // =========================
    // BƯỚC 3 - Xác nhận thông tin
    // =========================
    @GetMapping("/register/step3")
    public String showStep3(@ModelAttribute("sellerForm") SellerRegistrationForm sellerForm, Model model) {
        model.addAttribute("sellerData", sellerForm);
        return "register-step3";
    }

    @PostMapping("/register/complete")
    public String completeRegistration(@ModelAttribute("sellerForm") SellerRegistrationForm sellerForm,
                                       SessionStatus status,
                                       Model model) {

        // Giả lập lưu database
        System.out.println("=== LƯU DATABASE ===");
        System.out.println("Họ tên: " + sellerForm.getFullName());
        System.out.println("Email: " + sellerForm.getEmail());
        System.out.println("SĐT: " + sellerForm.getPhone());
        System.out.println("Tên shop: " + sellerForm.getShopName());
        System.out.println("Địa chỉ shop: " + sellerForm.getShopAddress());
        System.out.println("Loại hình kinh doanh: " + sellerForm.getBusinessType());

        // DỌN DẸP SESSION SAU KHI LƯU THÀNH CÔNG
        status.setComplete();

        model.addAttribute("message", "Đăng ký nhà bán hàng thành công!");
        return "register-success";
    }
}
