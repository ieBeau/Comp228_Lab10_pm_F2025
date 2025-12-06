package com.pm.lab10;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoNumbers {

     public static List<Integer> generateNumbers(int minValue, int maxValue, int ballQuantity) {
        if (ballQuantity <= 0 || minValue > maxValue || (maxValue - minValue + 1) < ballQuantity) {
            throw new IllegalArgumentException("Invalid parameters for lotto number generation.");
        }

        List<Integer> availableNumbers = new ArrayList<>();
        
        for (int i = minValue; i <= maxValue; i++) {
            availableNumbers.add(i);
        }

        SecureRandom secureRandom = new SecureRandom();
        Collections.shuffle(availableNumbers, secureRandom);

        List<Integer> selectedNumbers = new ArrayList<>();
        for (int i = 0; i < ballQuantity; i++) {
            selectedNumbers.add(availableNumbers.get(i));
        }

        Collections.sort(selectedNumbers);
        return selectedNumbers;
     }

}
