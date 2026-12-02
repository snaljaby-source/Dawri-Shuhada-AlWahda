package com.shuhada.dawri;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.graphics.Color;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showHome();
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 35, 24, 30);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.rgb(245, 247, 250));
        scroll.addView(layout);
        setContentView(scroll);

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextSize(25);
        heading.setTypeface(null, Typeface.BOLD);
        heading.setTextColor(Color.rgb(20, 65, 105));
        heading.setGravity(Gravity.CENTER);
        layout.addView(heading);
    }

    void addButton(String text, Runnable action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextSize(18);
        layout.addView(b);
        b.setOnClickListener(v -> action.run());
    }

    void showHome() {
        setup("دوري شهداء الوحدة");
        addButton("حساب المدير", () -> showManager());
        addButton("حساب الحكم", () -> showReferee());
        addButton("عن الدوري", () -> showAbout());
    }

    void showManager() {
        setup("لوحة تحكم المدير");
        addButton("إدارة المباريات", () -> showMatches());
        addButton("تسجيل نتيجة مباراة", () -> showResult());
        addButton("تسجيل البطاقات", () -> showCards());
        addButton("العودة للرئيسية", () -> showHome());
    }

    void showReferee() {
        setup("حساب الحكم");
        addButton("تسجيل نتيجة مباراة", () -> showResult());
        addButton("تسجيل البطاقات", () -> showCards());
        addButton("العودة للرئيسية", () -> showHome());
    }

    void showMatches() {
        setup("إدارة المباريات");
        addButton("تسجيل نتيجة مباراة", () -> showResult());
        addButton("تسجيل البطاقات", () -> showCards());
        addButton("العودة", () -> showManager());
    }

    void showResult() {
        setup("تسجيل نتيجة المباراة");

        EditText team1 = new EditText(this);
        team1.setHint("اسم الفريق الأول");
        layout.addView(team1);

        EditText score1 = new EditText(this);
        score1.setHint("أهداف الفريق الأول");
        score1.setInputType(2);
        layout.addView(score1);

        EditText team2 = new EditText(this);
        team2.setHint("اسم الفريق الثاني");
        layout.addView(team2);

        EditText score2 = new EditText(this);
        score2.setHint("أهداف الفريق الثاني");
        score2.setInputType(2);
        layout.addView(score2);

        addButton("حفظ النتيجة", () -> {
            if (team1.getText().length() == 0 ||
                team2.getText().length() == 0 ||
                score1.getText().length() == 0 ||
                score2.getText().length() == 0) {
                Toast.makeText(this, "أكمل جميع البيانات", Toast.LENGTH_SHORT).show();
                return;
            }

            String result = team1.getText().toString() + "  " +
                score1.getText().toString() + " - " +
                score2.getText().toString() + "  " +
                team2.getText().toString();

            getSharedPreferences("league", MODE_PRIVATE)
                .edit().putString("last_result", result).apply();

            Toast.makeText(this, "تم حفظ النتيجة على الهاتف", Toast.LENGTH_LONG).show();
        });

        addButton("عرض آخر نتيجة محفوظة", () -> {
            String result = getSharedPreferences("league", MODE_PRIVATE)
                .getString("last_result", "لا توجد نتيجة محفوظة");

            new android.app.AlertDialog.Builder(this)
                .setTitle("آخر نتيجة")
                .setMessage(result)
                .setPositiveButton("موافق", null)
                .show();
        });

        addButton("العودة", () -> showHome());
    }

    void showCards() {
        setup("تسجيل البطاقات");

        EditText player = new EditText(this);
        player.setHint("اسم اللاعب");
        layout.addView(player);

        EditText team = new EditText(this);
        team.setHint("اسم الفريق");
        layout.addView(team);

        String[] types = {"صفراء", "حمراء"};
        Spinner spinner = new Spinner(this);
        spinner.setAdapter(new ArrayAdapter<String>(
            this, android.R.layout.simple_spinner_dropdown_item, types));
        layout.addView(spinner);

        addButton("حفظ البطاقة", () -> {
            if (player.getText().length() == 0 ||
                team.getText().length() == 0) {
                Toast.makeText(this, "أدخل اسم اللاعب والفريق", Toast.LENGTH_SHORT).show();
                return;
            }

            String card = player.getText().toString() + " - " +
                team.getText().toString() + " - " +
                spinner.getSelectedItem().toString();

            getSharedPreferences("league", MODE_PRIVATE)
                .edit().putString("last_card", card).apply();

            Toast.makeText(this, "تم حفظ البطاقة على الهاتف", Toast.LENGTH_LONG).show();
        });

        addButton("عرض آخر بطاقة محفوظة", () -> {
            String card = getSharedPreferences("league", MODE_PRIVATE)
                .getString("last_card", "لا توجد بطاقة محفوظة");

            new android.app.AlertDialog.Builder(this)
                .setTitle("آخر بطاقة")
                .setMessage(card)
                .setPositiveButton("موافق", null)
                .show();
        });

        addButton("العودة", () -> showHome());
    }

    void showAbout() {
        setup("عن الدوري");

        TextView info = new TextView(this);
        info.setText("دوري شهداء الوحدة الرياضي\nالنسخة الثالثة\n1448هـ - 2026/2027");
        info.setTextSize(20);
        info.setGravity(Gravity.CENTER);
        layout.addView(info);

        addButton("العودة", () -> showHome());
    }
}
