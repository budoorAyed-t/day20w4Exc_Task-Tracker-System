package com.example.tasktrackersystem_day5w4exc.CustomerController;

import com.example.tasktrackersystem_day5w4exc.Api.ApiResponse;
import com.example.tasktrackersystem_day5w4exc.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank-manager")
public class Controller {

    ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers(){
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer){
        customers.add(customer);
        return new ApiResponse("New Customer has been Added Successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index, @RequestBody Customer customer){
        customers.set(index, customer);
        return new ApiResponse("Customer Data has been Updated Successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index){
        customers.remove(index);
        return new ApiResponse("Customer Data has been Deleted Successfully");
    }

    @PutMapping("/deposit/{index}/{money}")
    public ApiResponse depositMoney(@PathVariable int index, @PathVariable double money){
        customers.get(index).setBalance(customers.get(index).getBalance() + money);
        return new ApiResponse("Money has been added to the account");
    }

    @PutMapping("/withdraw/{index}/{money}")
    public ApiResponse withdrawMoney(@PathVariable int index, @PathVariable double money){
        if (money <= customers.get(index).getBalance()){
            customers.get(index).setBalance(customers.get(index).getBalance() - money);
            return new ApiResponse("Money has been withdrawn from the account.");
        }
        return new ApiResponse("The account balance is low, withdrawal can not be processed");
    }
}
