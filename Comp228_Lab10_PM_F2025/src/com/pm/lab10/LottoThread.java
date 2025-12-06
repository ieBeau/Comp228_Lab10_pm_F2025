package com.pm.lab10;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

public class LottoThread extends Thread {
    private int minValue;
    private int maxValue;
    private int ballQuantity;

    private final int sleepTime;
    private final static SecureRandom random = new SecureRandom();

    private List<Integer> lottoNumbers = new ArrayList<>();

    public LottoThread(int minValue, int maxValue, int ballQuantity) {
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.ballQuantity = ballQuantity;

        this.sleepTime = random.nextInt(2000);
    }

    public List<Integer> getLottoNumbers() { return lottoNumbers; }

    @Override
    public void run() {
        try {
            Thread.sleep(sleepTime);
            this.lottoNumbers = LottoNumbers.generateNumbers(minValue, maxValue, ballQuantity);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }
    
}
