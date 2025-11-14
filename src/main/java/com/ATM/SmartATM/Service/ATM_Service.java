package com.ATM.SmartATM.Service;

import com.ATM.SmartATM.Generation.CardGeneration;
import com.ATM.SmartATM.Model.CardDetails;
import com.ATM.SmartATM.Repository.AtmRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ATM_Service {

    @Autowired
    CardGeneration CG;

    @Autowired
    AtmRepo atmRepo;

    private Long[] arr;

    public CardDetails generateDetails(String name, long acNo, String cardType) {

        name = name.toUpperCase();
        char ch = name.charAt(0);
        switch (ch){
            case 'V' :{
                arr = CG.Visa(4,acNo);
                break;
            }
            case 'M' : {
                arr = CG.MasterCard(51,acNo);
                break;
            }
            case 'R' : {
                arr = CG.Rupay(36,acNo);
                break;
            }
            default:  break;
        }
        arr[0] = luhn_Alg(arr[0]);
        CardDetails cd = new CardDetails();
        cd.setName(name);
        cd.setAc_no(acNo);
        cd.setCvv(arr[3]);
        cd.setYear(arr[2]);
        cd.setMonth(arr[1]);
        cd.setCard_no(arr[0]);
        return atmRepo.save(cd);
    }
    public long luhn_Alg(long num){
        StringBuilder sb = new StringBuilder(String.valueOf(num));
        int luhn = 0;
        int len = sb.length();
        for(int i=0;i<len;i++){
            char c = sb.charAt(i);
            int n = Integer.parseInt(String.valueOf(c));
            if(i%2==0){
                luhn += single(n*2);
            }
            else{
                luhn += n;
            }
        }
        num = (num * 100 ) + luhn;
        return num;
    }
    public int single(int n){
        if(n<10){
            return n;
        }
        int sum = 0;
        while(n !=0){
            sum += n%10;
            n/=10;
        }
        return single(sum);
    }
}
