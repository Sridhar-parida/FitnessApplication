package com.example.demo.Controller;

import com.example.demo.Entity.Goal;
import com.example.demo.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class GoalController {

    @Autowired
    private GoalRepository goalRepository;

    @GetMapping("/createGoal")
    public String showCreateGoalForm(Model model) {
        model.addAttribute("goal", new Goal());
        return "createGoal";  
    }

    @PostMapping("/createGoal")
    public String createGoal(@ModelAttribute Goal goal) {
        goalRepository.save(goal);
        return "redirect:/viewGoal";
    }

    @GetMapping("/viewGoal")
    public String viewGoals(Model model) {
        List<Goal> goals = goalRepository.findAll();
        model.addAttribute("goals", goals);
        return "viewGoal";
    }

    @GetMapping("/deleteGoal/{id}")
    public String deleteGoal(@PathVariable Long id) { 
        goalRepository.deleteById(id);
        return "redirect:/viewGoal";
    }

    @GetMapping("/editGoal/{id}")
    public String editGoal(@PathVariable Long id, Model model) { 
        Goal goal = goalRepository.findById(id).orElse(null);
        model.addAttribute("goal", goal);
        return "createGoal";   
    }
}
