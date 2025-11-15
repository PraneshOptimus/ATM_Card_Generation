package com.ATM.SmartATM.Generation;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Random;

@Component
public class CardGeneration {

    Random random = new Random();

    public void Visa(long[] arr, long num, long ac_no) {

        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        String st = String.valueOf(ac_no);
        for (int i = 3; i < 8; i++) {
            num = (num * 10) + (Long.parseLong(String.valueOf(st.charAt(i))));
        }

        arr[0] = num;
        arr[1] = random.nextLong(12);
        arr[2] = (long) LocalDate.now().getYear() + 5;
        arr[3] = random.nextLong(100, 999);


    }

    public void MasterCard(long[] arr,long num, long ac_no) {
        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        String st = String.valueOf(ac_no);
        for (int i = 3; i < 8; i++) {
            num = (num * 10) + (Long.parseLong(String.valueOf(st.charAt(i))));
        }

        arr[0] = num;
        arr[1] = random.nextLong(12);
        arr[2] = (long) LocalDate.now().getYear() + 5;
        arr[3] = random.nextLong(100, 999);

    }

    public void Rupay(long[] arr,long num, long ac_no) {
        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        num = (num * 10) + random.nextLong(10);
        String st = String.valueOf(ac_no);
        for (int i = 3; i < 8; i++) {
            num = (num * 10) + (Long.parseLong(String.valueOf(st.charAt(i))));
        }
        arr[0] = num;
        arr[1] = random.nextLong(12);
        arr[2] = (long) LocalDate.now().getYear() + 5;
        arr[3] = random.nextLong(100, 999);

    }
}

