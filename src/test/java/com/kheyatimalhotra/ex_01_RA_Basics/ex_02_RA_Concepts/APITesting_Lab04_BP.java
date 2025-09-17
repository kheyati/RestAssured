package com.kheyatimalhotra.ex_01_RA_Basics;

public class APITesting_Lab04_BP {

    public APITesting_Lab04_BP step1() {
        System.out.println("Step1");
        return this;
    }

    public APITesting_Lab04_BP step2() {
        System.out.println("Step2");
        return this;
    }

    public APITesting_Lab04_BP step3(String param1) {
        System.out.println("Step3");
        return this;
    }

    public static void main(String[] args) {
        APITesting_Lab04_BP bp = new APITesting_Lab04_BP();
        bp.step1().step2().step3("Kheyati");
    }


}
