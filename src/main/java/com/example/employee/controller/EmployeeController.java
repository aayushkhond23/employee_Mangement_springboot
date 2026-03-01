
package com.example.employee.controller;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    @GetMapping("/login")
    public String home(Model model, HttpSession session){
        if(session.getAttribute("user")==null){
            return "redirect:/login";
        }
        model.addAttribute("employees", repo.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String addEmployee(@RequestParam String name,
                              @RequestParam String department,
                              @RequestParam double salary){

        Employee emp = new Employee();
        emp.setName(name);
        emp.setDepartment(department);
        emp.setSalary(salary);
        repo.save(emp);
        return "redirect:/home";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        repo.deleteById(id);
        return "redirect:/home";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model){
        model.addAttribute("emp", repo.findById(id).get());
        return "edit";
    }

    @PostMapping("/update")
    public String update(Employee emp){
        repo.save(emp);
        return "redirect:/home";
    }
}
