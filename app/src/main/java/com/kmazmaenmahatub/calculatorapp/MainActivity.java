package com.kmazmaenmahatub.calculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView txtDisplay;
    private String currentInput = "";
    private double firstValue = 0;
    private double memoryValue = 0;
    private String currentOperator = "";
    private boolean resetInput = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupNumberButtons();
        setupOperatorButtons();
        setupFunctionButtons();
        setupMemoryButtons();
    }

    private void initializeViews() {
        txtDisplay = findViewById(R.id.txtDisplay);
        updateDisplay("0");
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : numberButtonIds) {
            Button button = findViewById(id);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onNumberButtonClick(((Button) v).getText().toString());
                }
            });
        }

        // Decimal button
        Button btnDecimal = findViewById(R.id.btnDecimal);
        btnDecimal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onDecimalButtonClick();
            }
        });
    }

    private void setupOperatorButtons() {
        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("+");
            }
        });

        Button btnSubtract = findViewById(R.id.btnSubtract);
        btnSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("-");
            }
        });

        Button btnMultiply = findViewById(R.id.btnMultiply);
        btnMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("*");
            }
        });

        Button btnDivide = findViewById(R.id.btnDivide);
        btnDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onOperatorClick("/");
            }
        });

        Button btnPercent = findViewById(R.id.btnPercent);
        btnPercent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onPercentClick();
            }
        });

        Button btnEquals = findViewById(R.id.btnEquals);
        btnEquals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onEqualsClick();
            }
        });
    }

    private void setupFunctionButtons() {
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackClick();
            }
        });

        Button btnCE = findViewById(R.id.btnCE);
        btnCE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClearEntryClick();
            }
        });

        Button btnClear = findViewById(R.id.btnClear);
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClearClick();
            }
        });

        Button btnSign = findViewById(R.id.btnSign);
        btnSign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSignChangeClick();
            }
        });

        Button btnSqrt = findViewById(R.id.btnSqrt);
        btnSqrt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSqrtClick();
            }
        });

        Button btnReciprocal = findViewById(R.id.btnReciprocal);
        btnReciprocal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onReciprocalClick();
            }
        });
    }

    private void setupMemoryButtons() {
        Button btnMC = findViewById(R.id.btnMC);
        btnMC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onMemoryClearClick();
            }
        });

        Button btnMR = findViewById(R.id.btnMR);
        btnMR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onMemoryRecallClick();
            }
        });

        Button btnMS = findViewById(R.id.btnMS);
        btnMS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onMemoryStoreClick();
            }
        });

        Button btnMPlus = findViewById(R.id.btnMPlus);
        btnMPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onMemoryPlusClick();
            }
        });

        Button btnMMinus = findViewById(R.id.btnMMinus);
        btnMMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onMemoryMinusClick();
            }
        });
    }

    private void onNumberButtonClick(String number) {
        if (resetInput) {
            currentInput = "";
            resetInput = false;
        }

        if (currentInput.equals("0")) {
            currentInput = number;
        } else {
            currentInput += number;
        }

        updateDisplay(currentInput);
    }

    private void onDecimalButtonClick() {
        if (resetInput) {
            currentInput = "0";
            resetInput = false;
        }

        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) {
                currentInput = "0";
            }
            currentInput += ".";
            updateDisplay(currentInput);
        }
    }

    private void onOperatorClick(String operator) {
        if (!currentInput.isEmpty()) {
            if (!currentOperator.isEmpty()) {
                onEqualsClick();
            }
            firstValue = Double.parseDouble(currentInput);
            currentOperator = operator;
            resetInput = true;
        }
    }

    private void onEqualsClick() {
        if (!currentOperator.isEmpty() && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            double result = calculateResult(firstValue, secondValue, currentOperator);

            if (Double.isNaN(result)) {
                updateDisplay("Error");
                currentInput = "";
            } else {
                currentInput = formatResult(result);
                updateDisplay(currentInput);
            }

            currentOperator = "";
            resetInput = true;
        }
    }

    private void onClearEntryClick() {
        currentInput = "";
        updateDisplay("0");
    }

    private void onClearClick() {
        currentInput = "";
        firstValue = 0;
        currentOperator = "";
        resetInput = false;
        updateDisplay("0");
    }

    private void onBackClick() {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            if (currentInput.length() == 1) {
                currentInput = "";
                updateDisplay("0");
            } else {
                currentInput = currentInput.substring(0, currentInput.length() - 1);
                updateDisplay(currentInput);
            }
        }
    }

    private void onSignChangeClick() {
        if (!currentInput.isEmpty() && !currentInput.equals("0")) {
            double value = Double.parseDouble(currentInput);
            value = -value;
            currentInput = formatResult(value);
            updateDisplay(currentInput);
        }
    }

    private void onSqrtClick() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            if (value >= 0) {
                double result = Math.sqrt(value);
                currentInput = formatResult(result);
                updateDisplay(currentInput);
                resetInput = true;
            } else {
                updateDisplay("Error");
                resetInput = true;
            }
        }
    }

    private void onPercentClick() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            value = value / 100;
            currentInput = formatResult(value);
            updateDisplay(currentInput);
            resetInput = true;
        }
    }

    private void onReciprocalClick() {
        if (!currentInput.isEmpty()) {
            double value = Double.parseDouble(currentInput);
            if (value != 0) {
                double result = 1 / value;
                currentInput = formatResult(result);
                updateDisplay(currentInput);
                resetInput = true;
            } else {
                updateDisplay("Error");
                resetInput = true;
            }
        }
    }

    private void onMemoryClearClick() {
        memoryValue = 0;
    }

    private void onMemoryRecallClick() {
        currentInput = formatResult(memoryValue);
        updateDisplay(currentInput);
        resetInput = true;
    }

    private void onMemoryStoreClick() {
        if (!currentInput.isEmpty()) {
            memoryValue = Double.parseDouble(currentInput);
        }
    }

    private void onMemoryPlusClick() {
        if (!currentInput.isEmpty()) {
            memoryValue += Double.parseDouble(currentInput);
        }
    }

    private void onMemoryMinusClick() {
        if (!currentInput.isEmpty()) {
            memoryValue -= Double.parseDouble(currentInput);
        }
    }

    private double calculateResult(double first, double second, String operator) {
        switch (operator) {
            case "+":
                return first + second;
            case "-":
                return first - second;
            case "*":
                return first * second;
            case "/":
                if (second != 0) {
                    return first / second;
                } else {
                    return Double.NaN;
                }
            default:
                return second;
        }
    }

    private String formatResult(double result) {
        if (Double.isNaN(result)) {
            return "Error";
        }

        // Remove trailing .0 if it's an integer
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            // Limit decimal places to avoid floating point precision issues
            String resultStr = String.valueOf(result);
            if (resultStr.length() > 10) {
                resultStr = String.format("%.8f", result);
                // Remove trailing zeros
                resultStr = resultStr.replaceAll("0*$", "").replaceAll("\\.$", "");
            }
            return resultStr;
        }
    }

    private void updateDisplay(String text) {
        txtDisplay.setText(text);
    }
}