package com.example.Harish;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmpService implements EmpServiceInter {

    private EmpRepository empRepository;

    @Override
    public EmpEntity add(EmpEntity emp) {
        EmpEntity emp1=new EmpEntity();
        emp1.setName(emp.getName());
        emp1.setSalary(emp.getSalary());
        return empRepository.save(emp1);
    }

    @Override
    public EmpEntity get(Long Id) {
        return empRepository.findById(Id).orElseThrow(()->new RuntimeException("not found"));

    }
}
