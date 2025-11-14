package com.ATM.SmartATM.Controller;


import com.ATM.SmartATM.Service.ATM_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @Autowired
    ATM_Service atmService;

    @PostMapping("/generate_No")
    public String getDetails(@RequestParam String name,
                           @RequestParam long ac_no,
                           @RequestParam String card_type
                           )
    {

        atmService.generateDetails(name, ac_no, card_type);
        return "Added Sucessfully";

    }

}
