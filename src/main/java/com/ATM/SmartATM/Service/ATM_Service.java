package com.ATM.SmartATM.Service;

import com.ATM.SmartATM.Generation.CardGeneration;
import com.ATM.SmartATM.Model.CardDetails;
import com.ATM.SmartATM.Repository.AtmRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class ATM_Service {

    @Autowired
    AtmRepo atmRepo;

    @Autowired
    CardGeneration CG;

    public CardDetails generateDetails(String name, long acNo, String cardType) {

        long[] arr =  new long[4];

        switch (cardType.toUpperCase()){
            case "VISA" :{
                CG.Visa(arr,4,acNo);
                break;
            }
            case "MASTERCARD" : {
                CG.MasterCard(arr,51,acNo);
                break;
            }
            case "RUPAY" : {
                CG.Rupay(arr,36,acNo);
                break;
            }
            default:  {
                throw new IllegalArgumentException("Unsupported card type: " + cardType);
            }
        }
        arr[0] = generateLuhnValidatedCardNo(arr[0]);
        arr[0] = generateLuhnValidatedCardNo(arr[0]);
        arr[0] = generateLuhnValidatedCardNo(arr[0]);

        CardDetails cd = new CardDetails();
        cd.setName(name);
        cd.setAc_no(acNo);
        cd.setCard_type(cardType);
        cd.setCvv(arr[3]);
        cd.setYear(arr[2]);
        cd.setMonth(arr[1]);
        cd.setCard_no(arr[0]);
        atmRepo.save(cd);
        return cd;
    }
    public long generateLuhnValidatedCardNo(long baseNum) {
        String tempNumStr = String.valueOf(baseNum) + "0";
        int sum = 0;
        int length = tempNumStr.length();
        for (int i = length - 1; i >= 0; i--) {
            int digit = tempNumStr.charAt(i) - '0';
            if ((length - 1 - i) % 2 == 1) {
                digit *= 2;
            }
            sum += (digit > 9) ? (digit - 9) : digit;
        }
        int checkDigit = sum  % 10;
        sum/=10;
        baseNum = (baseNum*10) + checkDigit;
        int single = sum%10;

        return (baseNum * 10) + single;
    }
}
