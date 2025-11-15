package com.ATM.SmartATM.Controller;


import com.ATM.SmartATM.Model.CardDetails;
import com.ATM.SmartATM.Service.ATM_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins="http://127.0.0.1:5500")
public class MainController {

    @Autowired
    ATM_Service atmService;

    @PostMapping("/generate_No")
    public CardDetails getDetails(@RequestBody CardDetails cd)
    {
        return atmService.generateDetails(cd.getName(), cd.getAc_no(), cd.getCard_type());
    }
}
