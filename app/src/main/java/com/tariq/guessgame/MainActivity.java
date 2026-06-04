package com.tariq.guessgame;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtTitle, txtSubTitle, txtLang, txtLevel, txtQuestion, txtResult, txtSaved;
    Spinner spLang, spLevel;
    Button btnSave, btnA, btnB, btnC;

    SharedPreferences prefs;

    String[] langs = {"English", "Arabic"};
    String[] levels = {"Easy", "Medium", "Hard"};

    String correctAnswer = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtTitle = findViewById(R.id.txtTitle);
        txtSubTitle = findViewById(R.id.txtSubTitle);
        txtLang = findViewById(R.id.txtLang);
        txtLevel = findViewById(R.id.txtLevel);
        txtQuestion = findViewById(R.id.txtQuestion);
        txtResult = findViewById(R.id.txtResult);
        txtSaved = findViewById(R.id.txtSaved);

        spLang = findViewById(R.id.spLang);
        spLevel = findViewById(R.id.spLevel);

        btnSave = findViewById(R.id.btnSave);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);

        ArrayAdapter<String> langAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                langs
        );
        langAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spLang.setAdapter(langAdapter);

        ArrayAdapter<String> levelAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                levels
        );
        levelAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spLevel.setAdapter(levelAdapter);

        prefs = getSharedPreferences("myData", MODE_PRIVATE);

        loadData();

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveData();
            }
        });

        btnA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(btnA.getText().toString());
            }
        });

        btnB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(btnB.getText().toString());
            }
        });

        btnC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(btnC.getText().toString());
            }
        });
    }

    private void saveData() {
        String lang = spLang.getSelectedItem().toString();
        String level = spLevel.getSelectedItem().toString();

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("lang", lang);
        editor.putString("level", level);
        editor.apply();

        changeText(lang);
        showQuestion(lang, level);

        if (lang.equals("Arabic")) {
            txtSaved.setText("تم حفظ الإعدادات");
        } else {
            txtSaved.setText("Preferences Saved");
        }
    }

    private void loadData() {
        String lang = prefs.getString("lang", "English");
        String level = prefs.getString("level", "Easy");

        if (lang.equals("Arabic")) {
            spLang.setSelection(1);
        } else {
            spLang.setSelection(0);
        }

        if (level.equals("Medium")) {
            spLevel.setSelection(1);
        } else if (level.equals("Hard")) {
            spLevel.setSelection(2);
        } else {
            spLevel.setSelection(0);
        }

        changeText(lang);
        showQuestion(lang, level);
    }

    private void changeText(String lang) {
        if (lang.equals("Arabic")) {
            txtTitle.setText("لعبة الأسئلة");
            txtSubTitle.setText("اختر اللغة والمستوى");
            txtLang.setText("اللغة");
            txtLevel.setText("المستوى");
            btnSave.setText("حفظ");
        } else {
            txtTitle.setText("Quiz Game");
            txtSubTitle.setText("Choose language and level");
            txtLang.setText("Language");
            txtLevel.setText("Level");
            btnSave.setText("Save");
        }
    }

    private void showQuestion(String lang, String level) {
        txtResult.setText("");
        txtSaved.setText("");

        if (lang.equals("Arabic")) {
            if (level.equals("Easy")) {
                txtQuestion.setText("ما لون السماء؟");
                btnA.setText("أزرق");
                btnB.setText("أخضر");
                btnC.setText("أحمر");
                correctAnswer = "أزرق";
            } else if (level.equals("Medium")) {
                txtQuestion.setText("كم عدد أيام الأسبوع؟");
                btnA.setText("5");
                btnB.setText("7");
                btnC.setText("10");
                correctAnswer = "7";
            } else {
                txtQuestion.setText("ما عاصمة فلسطين؟");
                btnA.setText("نابلس");
                btnB.setText("القدس");
                btnC.setText("رام الله");
                correctAnswer = "القدس";
            }
        } else {
            if (level.equals("Easy")) {
                txtQuestion.setText("What color is the sky?");
                btnA.setText("Blue");
                btnB.setText("Green");
                btnC.setText("Red");
                correctAnswer = "Blue";
            } else if (level.equals("Medium")) {
                txtQuestion.setText("How many days are in a week?");
                btnA.setText("5");
                btnB.setText("7");
                btnC.setText("10");
                correctAnswer = "7";
            } else {
                txtQuestion.setText("What is the capital of Palestine?");
                btnA.setText("Nablus");
                btnB.setText("Jerusalem");
                btnC.setText("Ramallah");
                correctAnswer = "Jerusalem";
            }
        }
    }

    private void checkAnswer(String answer) {
        String lang = spLang.getSelectedItem().toString();

        txtSaved.setText("");

        if (answer.equals(correctAnswer)) {
            if (lang.equals("Arabic")) {
                txtResult.setText("إجابة صحيحة");
            } else {
                txtResult.setText("Correct Answer");
            }
        } else {
            if (lang.equals("Arabic")) {
                txtResult.setText("إجابة خاطئة");
            } else {
                txtResult.setText("Wrong Answer");
            }
        }
    }
}