package com.example.userservice.controller;


import com.example.userservice.dto.UserRequest;
import com.example.userservice.dto.UserResponse;
import com.example.userservice.entity.User;
import com.example.userservice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Bu sınıfın HTTP isteklerini karşılayan bir controller olduğunu söyler
@RestController
// Bu controller’daki tüm endpointlerin ana yolu olur
@RequestMapping("/users")
public class UserController {


    public UserService userService;

    // Spring, UserService nesnesini otomatik buraya verir
    //Controller, Service’i kullanabilir hale gelir
    //📌 Buna Dependency Injection denir
    public UserController(UserService userService) {
        this.userService = userService;
    }
  // GET – Tüm User’ları Geti
    @GetMapping
    // 📌 Tüm kullanıcıları döner
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    //📌 GET – ID’ye Göre User
    @GetMapping("/{id}")
    // URL’den id alır
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }
    // 📌 POST – User Ekleme
    @PostMapping
    public UserResponse createUser(@RequestBody UserRequest userREquest) {
        // Gelen user’ı Service’e gönderdik, Kaydedilen user’ı JSON olarak döndürdük
        User user = userService.createUser(userREquest);
        UserResponse userResponse = new UserResponse();
        userResponse.setName(user.getName());
        return userResponse;
    }
    // 📌 PUT – User Güncelleme
    @PutMapping ("/{id}")
    public User updateUser(
            @PathVariable int id,
            @RequestBody User user) {
        // Güncelleme işini Service’e bıraktık.Controller sadece aracı oldu
        return userService.updateUser(id, user);
    }
    @DeleteMapping("/{id}")
    // URL’den silinecek user’ın id’sini alır
    public void deleteUser(@PathVariable int id) {
        // Silme işlemini Service’e gönderdik
        userService.deleteUser(id);

    }
}
