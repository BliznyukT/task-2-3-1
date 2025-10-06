package com.bliznyuk.controller;

import com.bliznyuk.model.User;
import com.bliznyuk.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String showUsers(Model model) {
        model.addAttribute("listUsers", userService.getUsers());
        return "users/listUsers";
    }

    @GetMapping("/show_user")
    public String showUserById(@RequestParam ("id") int id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "users/showUser";
    }

    @GetMapping("/new")
    public String addUser(@ModelAttribute("user") User user) {
        return "users/newUser";
    }

    @PostMapping
    public String saveUser(User newUser) {
        userService.addUser(newUser);
        return "redirect:/users";
    }

    @DeleteMapping("/delete")
    public String deleteUser(@RequestParam ("id") int id) {
        userService.deleteUserById(id);
        return "redirect:/users";
    }

    @GetMapping("/update")
    public String editUser(@RequestParam ("id") int id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "users/editUser";
    }

    @PatchMapping("/")
    public String updateUser(User user) {
        userService.updateUser(user);
        return "redirect:/users";
    }
}