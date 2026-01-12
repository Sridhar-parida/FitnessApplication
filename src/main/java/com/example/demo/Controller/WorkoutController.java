package com.example.demo.Controller;

import com.example.demo.Entity.WorkOut;
import com.example.demo.repository.WorkOutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WorkoutController {

    @Autowired
    private WorkOutRepository workoutRepository;

    @GetMapping("/createWorkout")
    public String showCreateWorkoutForm(Model model) {
        model.addAttribute("workout", new WorkOut());
        return "createWorkout"; 
    }

    @PostMapping("/createWorkout")
    public String createWorkout(@ModelAttribute WorkOut workout) {
        workoutRepository.save(workout);
        return "redirect:/viewWorkouts";
    }

    @GetMapping("/viewWorkouts")
    public String viewWorkouts(Model model) {
        List<WorkOut> workouts = workoutRepository.findAll();
        model.addAttribute("workouts", workouts);
        return "viewWorkouts"; 
    }

    @GetMapping("/deleteWorkout/{id}")
    public String deleteWorkout(@PathVariable Long id) {
        workoutRepository.deleteById(id);
        return "redirect:/viewWorkouts";
    }

    @GetMapping("/editWorkout/{id}")
    public String editWorkout(@PathVariable Long id, Model model) {
        WorkOut workout = workoutRepository.findById(id).orElse(null);
        model.addAttribute("workout", workout);
        return "createWorkout"; 
    }
}
