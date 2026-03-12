package fr.gharrowbm.basics;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CalculatorDisplayTest {
    @Mock
    Calculator calculator;

    @InjectMocks
    CalculatorDisplay calculatorDisplay;

    @Test
    void getAdditionDisplayShouldPrintCorrectDisplay() {
        String expected = "2 + 3 = 5";
        when(calculator.add(anyInt(), anyInt())).thenReturn(5);

        String result = calculatorDisplay.getAdditionDisplay(2, 3);

        assertEquals(expected, result);
        verify(calculator).add(2, 3);
    }

}