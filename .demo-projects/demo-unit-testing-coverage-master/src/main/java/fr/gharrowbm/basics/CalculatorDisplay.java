package fr.gharrowbm.basics;

public class CalculatorDisplay {
    private final Calculator calculator;

    public CalculatorDisplay(Calculator calculator) {
        this.calculator = calculator;
    }

    public String getAdditionDisplay(Integer numA, Integer numB) {
        Integer result = calculator.add(numA, numB);
        return String.format("%d + %d = %d", numA, numB, result);
    }
}
