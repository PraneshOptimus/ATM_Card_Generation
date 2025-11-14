package com.ATM.SmartATM.Generation;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.Random;

@Configuration
public class CardGeneration {

    Random random = new Random();

    @Bean
    public Long[] Visa(long num, long ac_no) {
        Long[] arr = new Long[4];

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
        return arr;

    }

    public Long[] MasterCard(long num, long ac_no) {
        Long[] arr = new Long[4];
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
        return arr;
    }

    public Long[] Rupay(long num, long ac_no) {
        Long[] arr = new Long[4];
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
        return arr;
    }
}

