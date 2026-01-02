package com.emp.emp_management.controller;

import com.emp.emp_management.model.Emp;
import com.emp.emp_management.service.EmpService;
import jakarta.persistence.Entity;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmpController {

    @Autowired
    private EmpService service;

    @GetMapping("/")
    public String loginPage()
    {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model)
    {
        model.addAttribute("emp",new Emp());

        return "register";
    }

   //saving registration data
    @PostMapping("/register")
    public String registerEmp(@ModelAttribute Emp e)
    {
        service.register(e);
        return "redirect:/";
    }

    //login logic
    @PostMapping("/login")
    public String login(@RequestParam String email , @RequestParam String password ,
                        HttpSession session , Model model)
    {
        Emp e = service.login(email,password);
        if(e!=null)
        {
            session.setAttribute("emplogged",e);
            return "redirect:/dashboard";
        }
        else{
            //login failed
            model.addAttribute("error","invalid email or password");
            return "login";
        }

    }
    //dashboard
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model){

        Emp e = (Emp) session.getAttribute("emplogged");


        if (e==null)
        {
            return "redirect:/";
        }
        model.addAttribute("emp",e);
        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session)
    {
        session.invalidate();
        return "redirect:/";
    }



}
