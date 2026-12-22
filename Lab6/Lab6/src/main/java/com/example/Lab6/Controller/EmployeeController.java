package com.example.Lab6.Controller;


import com.example.Lab6.API.ApiResponse;
import com.example.Lab6.Model.Employee;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
        @RequestMapping("/api/v1/employee")
        public class EmployeeController {


            ArrayList<Employee> employees = new ArrayList<>();


            @GetMapping("/get")
            public ResponseEntity<?> getEmployees(){

                return ResponseEntity.status(200).body(employees);
            }





            @PostMapping("/add")
            public ResponseEntity<?> addEmployee(@RequestBody @Valid Employee employee, Errors errors){

            if(errors.hasErrors()){
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }


            // review
                if (employee.isOnLeave() == true ) {
                    return ResponseEntity.status(400).body(new ApiResponse("onLeave status should be false initially"));
                }

            employees.add(employee);

            return ResponseEntity.status(200).body(new ApiResponse("Employee added successfully"));

            } // end post



            @PutMapping("/update/{ID}")
            public ResponseEntity<?> updateEmployee(@PathVariable String ID, @RequestBody@Valid Employee employee,Errors errors){

            if(errors.hasErrors()){
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            for(int i=0;i<employees.size();i++) {
                if (employees.get(i).getID().equals(ID)) {
                    employees.set(i,employee); //


                    return ResponseEntity.status(200).body(new ApiResponse("Employee updated successfully"));
                }
            }
                return ResponseEntity.status(400).body(new ApiResponse("Employee ID not found"));
             }





            @DeleteMapping("/delete/{ID}")
            public ResponseEntity<?> deleteEmployee(@PathVariable String ID) {
                for (int i = 0; i < employees.size(); i++) {
                    if (employees.get(i).getID().equalsIgnoreCase(ID)) {
                        employees.remove(employees.get(i));
                        return ResponseEntity.status(200).body(new ApiResponse("employee deleted successfully"));

                    }

                }
                return ResponseEntity.status(400).body(new ApiResponse("ID not found"));

            }

        // extra end point


            @GetMapping("/get-by-position/{position}")
            public ResponseEntity<?> searchEmployeeByPosition(@PathVariable String position){

                ArrayList<Employee> supervisors = new ArrayList<>();
                ArrayList<Employee> coordinators = new ArrayList<>();

                for(int i =0; i<employees.size();i++){
                if(employees.get(i).getPosition().equalsIgnoreCase(position)){
                    supervisors.add(employees.get(i));
                    coordinators.add(employees.get(i));
                        }
                    }

                if(position.equalsIgnoreCase("supervisor")) {
                    return ResponseEntity.status(200).body(supervisors);
                }
                if(position.equalsIgnoreCase("coordinator")) {
                    return ResponseEntity.status(200).body(coordinators);
                }
                 return ResponseEntity.status(400).body(new ApiResponse("no title matches"));

                } // end end point search by title




    @GetMapping("/get-by-range-age/{min}/{max}")
    public ResponseEntity<?> getByRangeAge(@PathVariable int min,@PathVariable int max){

        ArrayList<Employee> ageRange = new ArrayList<>();


              for(int i=0;i<employees.size();i++){

                  if(employees.get(i).getAge() >= min && employees.get(i).getAge() <= max){

                      ageRange.add(employees.get(i));
                  }
              }
              return ResponseEntity.status(200).body(ageRange);
    }


    @PutMapping("/apply-annual-leave/{ID}")
    public ResponseEntity<?> applyForAnnualLeave(@PathVariable String ID) {

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getID().equals(ID)) {
                if (employees.get(i).isOnLeave()) { // review
                    return ResponseEntity.status(400).body(new ApiResponse("employee in leave"));
                }
                if (employees.get(i).getAnnualLeave() <= 0) {
                    return ResponseEntity.status(400).body("you dont have days to take annual leave");
                }

                employees.get(i).setOnLeave(true);
                employees.get(i).setAnnualLeave(employees.get(i).getAnnualLeave() - 1);

                return ResponseEntity.status(200).body(new ApiResponse("Annual leave accepted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee ID not found"));
    }




            @GetMapping("/get-no-annual-leave-days")
            public ResponseEntity<?> getNoAnnualLeave() {

            ArrayList<Employee> noAnnualLeaveDays = new ArrayList<>();

            for (int i = 0; i < employees.size(); i++){
                if (employees.get(i).getAnnualLeave() == 0) {
                    noAnnualLeaveDays.add(employees.get(i));
                }

            }

            return ResponseEntity.status(200).body(noAnnualLeaveDays);
            }





    @PutMapping("/promote-employee/{ID}/{supervisorID}")
    public ResponseEntity<?> applyPromoteEmployee(@PathVariable String ID, @PathVariable String supervisorID) {

            for (int j = 0; j < employees.size(); j++) {
            if (employees.get(j).getID().equals(supervisorID)) {

                if (employees.get(j).getPosition().equals("supervisor") == false) {
                    return ResponseEntity.status(400).body(new ApiResponse("Your position not supervisor"));
                }

                for (int i = 0; i < employees.size(); i++) {
                    if (employees.get(i).getID().equals(ID)) {

         if (employees.get(i).getPosition().equals("coordinator") == false) {
                            return ResponseEntity.status(400).body(new ApiResponse("employee should be coordinator to take promotion"));
                        }
         if (employees.get(i).getAge() < 30) {
                            return ResponseEntity.status(400).body(new ApiResponse("employee age should be 30 or more"));
                        }
                  if (employees.get(i).isOnLeave() == true) {
                            return ResponseEntity.status(400).body(new ApiResponse("employee status is on leave"));
                        }
                        employees.get(i).setPosition("supervisor");
                        return ResponseEntity.status(200).body(new ApiResponse("employee promoted successfully"));
                    }
                }

                return ResponseEntity.status(400).body(new ApiResponse("employee ID not found"));
            }
        }

        return ResponseEntity.status(400).body(new ApiResponse("supervisor ID not found"));
    }




} // end controller
