package re.bai3ss7it210.controller;

import re.bai3ss7it210.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller
@RequestMapping("/food")
public class FoodController {


    private static final List<Food> foodList = new ArrayList<>();


    @ModelAttribute("categories")
    public List<String> categories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }


    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String addFood(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {

        if (file.isEmpty()) {
            model.addAttribute("error", "Bạn phải chọn ảnh!");
            return "food-add";
        }

        String fileName = file.getOriginalFilename();
        String lower = fileName.toLowerCase();

        if (!(lower.endsWith(".jpg") || lower.endsWith(".jpeg") || lower.endsWith(".png"))) {
            model.addAttribute("error", "Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)");
            return "food-add";
        }


        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "food-add";
        }


        String uploadDir = "C:/RikkeiFood_Temp/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File dest = new File(uploadDir + fileName);

        try {
            file.transferTo(dest);
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload file!");
            return "food-add";
        }


        food.setImagePath(dest.getAbsolutePath());


        foodList.add(food);


        System.out.println("=== MÓN VỪA THÊM ===");
        System.out.println("Tên: " + food.getName());
        System.out.println("Danh mục: " + food.getCategory());
        System.out.println("Giá: " + food.getPrice());
        System.out.println("Ảnh: " + food.getImagePath());

        System.out.println("TỔNG SỐ MÓN: " + foodList.size());

        model.addAttribute("success", "Thêm món thành công!");
        return "food-add";
    }
}