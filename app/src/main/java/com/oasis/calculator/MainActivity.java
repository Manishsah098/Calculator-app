package com.oasis.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private TextView tvExpression;
    private TextView tvResult;
    private StringBuilder expressionBuilder = new StringBuilder();
    private boolean isResultDisplayed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvExpression = findViewById(R.id.tvExpression);
        tvResult = findViewById(R.id.tvResult);

        // Define buttons
        int[] buttonIds = {
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDoubleZero, R.id.btnDot, R.id.btnAddition,
            R.id.btnSubtract, R.id.btnMultiply, R.id.btnDivide,
            R.id.btnPercent, R.id.btnC, R.id.btnBackspace, R.id.btnEquals
        };

        for (int id : buttonIds) {
            View view = findViewById(id);
            if (view != null) {
                view.setOnClickListener(this);
            }
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        if (id == R.id.btnC) {
            clear();
        } else if (id == R.id.btnBackspace) {
            backspace();
        } else if (id == R.id.btnEquals) {
            evaluateExpression();
        } else {
            MaterialButton button = (MaterialButton) v;
            String buttonText = button.getText().toString();
            appendToken(buttonText);
        }
    }

    private void clear() {
        expressionBuilder.setLength(0);
        tvExpression.setText("");
        tvResult.setText("0");
        isResultDisplayed = false;
    }

    private void backspace() {
        if (isResultDisplayed) {
            // If result is currently displayed, backspace clears the state
            clear();
            return;
        }
        if (expressionBuilder.length() > 0) {
            expressionBuilder.deleteCharAt(expressionBuilder.length() - 1);
            tvExpression.setText(expressionBuilder.toString());
            updateLiveResult();
        }
    }

    private void appendToken(String token) {
        if (isResultDisplayed) {
            // If we just evaluated an expression, start a new calculation
            // unless the token entered is an operator, in which case we continue with the result
            String currentResult = tvResult.getText().toString();
            if (isOperator(token) && !currentResult.equals("Error")) {
                expressionBuilder.setLength(0);
                expressionBuilder.append(currentResult);
            } else {
                expressionBuilder.setLength(0);
            }
            isResultDisplayed = false;
        }

        // Validate operator sequence
        if (isOperator(token)) {
            if (expressionBuilder.length() == 0) {
                // Cannot start with * or / or %
                if (token.equals("×") || token.equals("÷") || token.equals("%")) {
                    return;
                }
            } else {
                // If last character is an operator, replace it
                char lastChar = expressionBuilder.charAt(expressionBuilder.length() - 1);
                if (isOperator(String.valueOf(lastChar))) {
                    expressionBuilder.deleteCharAt(expressionBuilder.length() - 1);
                }
            }
        }

        // Validate decimal point
        if (token.equals(".")) {
            if (expressionBuilder.length() == 0) {
                expressionBuilder.append("0");
            } else {
                // Don't allow multiple decimals in the same number
                String expr = expressionBuilder.toString();
                int lastOperatorIndex = -1;
                for (int i = expr.length() - 1; i >= 0; i--) {
                    if (isOperator(String.valueOf(expr.charAt(i)))) {
                        lastOperatorIndex = i;
                        break;
                    }
                }
                String currentNumberPart = expr.substring(lastOperatorIndex + 1);
                if (currentNumberPart.contains(".")) {
                    return;
                }
            }
        }

        expressionBuilder.append(token);
        tvExpression.setText(expressionBuilder.toString());
        updateLiveResult();
    }

    private boolean isOperator(String s) {
        return s.equals("+") || s.equals("−") || s.equals("×") || s.equals("÷") || s.equals("%");
    }

    private void updateLiveResult() {
        if (expressionBuilder.length() == 0) {
            tvResult.setText("0");
            return;
        }
        // Safely parse/evaluate live (don't show "Error" intermediate states unless final result)
        try {
            String res = evaluate(expressionBuilder.toString());
            if (!res.equals("Error")) {
                tvResult.setText(res);
            }
        } catch (Exception e) {
            // Keep previous/default result for invalid intermediate expressions
        }
    }

    private void evaluateExpression() {
        if (expressionBuilder.length() == 0) return;
        try {
            String finalResult = evaluate(expressionBuilder.toString());
            tvResult.setText(finalResult);
            isResultDisplayed = true;
        } catch (Exception e) {
            tvResult.setText("Error");
            isResultDisplayed = true;
        }
    }

    /**
     * Parse and evaluate basic arithmetic expressions supporting +, -, *, /, % with correct operator precedence.
     */
    private String evaluate(String expression) throws Exception {
        // Preprocess expression to align operators
        String processed = expression.replace("−", "-").replace("×", "*").replace("÷", "/");
        
        // Tokenize expression
        List<String> tokens = tokenize(processed);
        if (tokens.isEmpty()) return "0";

        // Handle trailing operator gracefully by removing it
        if (isOperator(tokens.get(tokens.size() - 1))) {
            tokens.remove(tokens.size() - 1);
        }

        if (tokens.isEmpty()) return "0";

        // Step 1: Handle * / and % precedence
        List<String> postMD = new ArrayList<>();
        int i = 0;
        while (i < tokens.size()) {
            String token = tokens.get(i);
            if (token.equals("*") || token.equals("/") || token.equals("%")) {
                if (postMD.isEmpty() || i + 1 >= tokens.size()) {
                    throw new IllegalArgumentException("Invalid expression structure");
                }
                double leftVal = Double.parseDouble(postMD.remove(postMD.size() - 1));
                double rightVal = Double.parseDouble(tokens.get(i + 1));
                double result;
                if (token.equals("*")) {
                    result = leftVal * rightVal;
                } else if (token.equals("/")) {
                    if (rightVal == 0) return "Error";
                    result = leftVal / rightVal;
                } else {
                    result = leftVal % rightVal;
                }
                postMD.add(String.valueOf(result));
                i += 2; // skip operator and right operand
            } else {
                postMD.add(token);
                i++;
            }
        }

        // Step 2: Handle + and - precedence
        if (postMD.isEmpty()) return "0";
        double finalResult = Double.parseDouble(postMD.get(0));
        i = 1;
        while (i < postMD.size()) {
            String op = postMD.get(i);
            double val = Double.parseDouble(postMD.get(i + 1));
            if (op.equals("+")) {
                finalResult += val;
            } else if (op.equals("-")) {
                finalResult -= val;
            }
            i += 2;
        }

        // Format result: remove trailing .0 if integer
        if (finalResult == (long) finalResult) {
            return String.valueOf((long) finalResult);
        } else {
            // Limit floating point precision
            return String.format("%.8g", finalResult).replaceAll("(\\.\\d*?[1-9])0+$|^0+$", "$1").replaceAll("\\.$", "");
        }
    }

    private List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();
        StringBuilder numBuffer = new StringBuilder();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                numBuffer.append(c);
            } else {
                // If it is a sign at the start or after another operator, it's part of the number
                if (c == '-' && (i == 0 || isOperator(String.valueOf(expression.charAt(i - 1))))) {
                    numBuffer.append(c);
                } else {
                    if (numBuffer.length() > 0) {
                        tokens.add(numBuffer.toString());
                        numBuffer.setLength(0);
                    }
                    tokens.add(String.valueOf(c));
                }
            }
        }
        if (numBuffer.length() > 0) {
            tokens.add(numBuffer.toString());
        }
        return tokens;
    }
}
