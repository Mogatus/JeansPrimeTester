package com.kardatech.primetester;

import android.graphics.Color;
import android.graphics.text.LineBreaker;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

public class FirstFragment extends Fragment {

    View fragmentFirst;
    TextView outTextView;
    TextView runtimeView;
    TextView inputView;
    TextView textOutput;
    TextView fromView;
    TextView toView;


    @Override
    public View onCreateView(
            LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        fragmentFirst = inflater.inflate(R.layout.fragment_first, container, false);

        // Get the text views
        outTextView = fragmentFirst.findViewById(R.id.textView_isPrime);
        runtimeView = fragmentFirst.findViewById(R.id.textView_runtime);
        inputView = fragmentFirst.findViewById(R.id.editTextNumberSigned);
        textOutput = fragmentFirst.findViewById(R.id.text_output);
        fromView = fragmentFirst.findViewById((R.id.from));
        toView = fragmentFirst.findViewById((R.id.to));

        return fragmentFirst;

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        fragmentFirst.findViewById(R.id.button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    printIsPrime(view);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast myToast = Toast.makeText(getActivity(), R.string.e_number_too_big, Toast.LENGTH_SHORT);
                    // myToast.setGravity(Gravity.TOP|Gravity.CENTER_HORIZONTAL, 0, 0);
                    myToast.show();
                }
            }
        });

        fragmentFirst.findViewById(R.id.button_showPrimes).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    textOutput.setBreakStrategy( LineBreaker.BREAK_STRATEGY_HIGH_QUALITY);
                    textOutput.setText(PrimeUtils.getPrimesBetween(
                            new Long(fromView.getText().toString()),
                            new Long(toView.getText().toString())));
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast myToast = Toast.makeText(getActivity(), R.string.e_number_too_big, Toast.LENGTH_SHORT);
                    // myToast.setGravity(Gravity.TOP|Gravity.CENTER_HORIZONTAL, 0, 0);
                    myToast.show();
                }
            }
        });

        fragmentFirst.findViewById(R.id.button_showPalindromes).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Integer[] palindromes = PrimeUtils.getPrimePalindromesBetween(
                            new Long(fromView.getText().toString()),
                            new Long(toView.getText().toString()));

                    textOutput.setBreakStrategy( LineBreaker.BREAK_STRATEGY_HIGH_QUALITY);
                    textOutput.setText(convertIntArrToString(palindromes));
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast myToast = Toast.makeText(getActivity(), R.string.e_number_too_big, Toast.LENGTH_SHORT);
                    // myToast.setGravity(Gravity.TOP|Gravity.CENTER_HORIZONTAL, 0, 0);
                    myToast.show();
                }
            }
        });
    }

    private String convertIntArrToString(Integer[] numbers) {
        String back = "";
        for (int i=0; i<numbers.length; i++) {
            if (i>0) {
                back += ", ";
            }
            back += numbers[i];
        }
        return back;
    }

    private void printIsPrime(View view) throws Exception {
        Long input = Long.parseLong(inputView.getText().toString());
        long t1 = TimeUtils.getAktMillis();
        boolean isPrime = PrimeUtils.isPrime(input, PrimeUtils.Algorithm.SoE_Int);
        long t2 = TimeUtils.getAktMillis();
        long runtime = t2 - t1;
        outTextView.setText(isPrime ? "YES" : "NO");
        runtimeView.setText(runtime + " ms");
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        fragmentFirst = null;
    }

}