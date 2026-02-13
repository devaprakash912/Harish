package com.example.Harish;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
public class EmpController {

    private EmpService empService;

    @PostMapping("/add")
    public EmpEntity add(@RequestBody EmpEntity emp){
        return empService.add(emp);
    }
    @GetMapping("/get/{Id}")
    public EmpEntity get(@PathVariable Long Id){

        return empService.get(Id);
    }
}
