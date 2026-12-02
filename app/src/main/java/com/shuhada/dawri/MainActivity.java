package com.shuhada.dawri;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.view.View;

public class MainActivity extends Activity {

    LinearLayout root;
    int navy = Color.rgb(13, 29, 54);
    int green = Color.rgb(22, 170, 111);
    int white = Color.WHITE;
    int gray = Color.rgb(238, 242, 247);

    GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    void space(int height) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(1, height));
    }

    void button(String title, Runnable action) {
        TextView b = text(title, 16, white, true);
        b.setPadding(15, 16, 15, 16);
        b.setBackground(shape(green, 22));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 7, 0, 7);
        root.addView(b, p);
        b.setOnClickListener(v -> action.run());
    }

    void card(String title, String value) {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(15, 16, 15, 16);
        c.setGravity(Gravity.CENTER);
        c.setBackground(shape(white, 20));

        c.addView(text(title, 14, Color.DKGRAY, false));
        c.addView(text(value, 21, navy, true));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(0, -2, 1);
        p.setMargins(5, 5, 5, 5);
        root.addView(c, p);
    }

    void setup(String title, boolean dark) {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 22, 18, 25);
        root.setBackgroundColor(dark ? navy : gray);
        scroll.addView(root);
        setContentView(scroll);

        root.addView(text(title, 25,
            dark ? white : navy, true));
    }

    void home() {
        setup("دوري شهداء الوحدة", true);

        space(15);
        root.addView(text("الرياضة تجمعنا", 15,
            Color.LTGRAY, false));
        space(20);

        LinearLayout banner = new LinearLayout(this);
        banner.setOrientation(LinearLayout.VERTICAL);
        banner.setGravity(Gravity.CENTER);
        banner.setPadding(18, 25, 18, 25);
        banner.setBackground(shape(green, 24));

        banner.addView(text("⚽", 38, white, true));
        banner.addView(text("مرحباً بكم في دوري شهداء الوحدة",
            19, white, true));
        banner.addView(text("النسخة الثالثة | 2026 - 2027",
            13, white, false));
        root.addView(banner);

        space(20);
        root.addView(text("إحصائيات الدوري", 20, white, true));

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        root.addView(stats);

        LinearLayout old = root;
        root = stats;
        card("الفرق", "0");
        card("المباريات", "0");
        card("الأهداف", "0");
        root = old;

        space(20);
        root.addView(text("القائمة الرئيسية", 20, white, true));

        button("🏆 جدول ترتيب الفرق", () -> standings());
        button("⚽ المباريات والنتائج", () -> matches());
        button("🥇 قائمة الهدافين", () -> scorers());
        button("🟨 البطاقات", () -> cards());
        button("👨‍💼 لوحة المدير", () -> manager());
        button("🧑‍⚖️ حساب الحكم", () -> referee());

        space(15);
        root.addView(text("دوري شهداء الوحدة الرياضي",
            13, Color.LTGRAY, false));
    }

    void standings() {
        setup("🏆 جدول الترتيب", false);
        space(15);
        root.addView(text("الفريق | لعب | نقاط | أهداف",
            16, navy, true));
        root.addView(text("لا توجد فرق مسجلة حالياً",
            15, Color.DKGRAY, false));
        button("الرئيسية", () -> home());
    }

    void matches() {
        setup("⚽ المباريات والنتائج", false);
        space(15);
        root.addView(text("لا توجد مباريات مسجلة حالياً",
            17, navy, true));
        button("الرئيسية", () -> home());
    }

    void scorers() {
        setup("🥇 الهدافون", false);
        root.addView(text("قائمة الهدافين ستظهر هنا",
            17, navy, true));
        button("الرئيسية", () -> home());
    }

    void cards() {
        setup("🟨 البطاقات", false);
        root.addView(text("سجل البطاقات الصفراء والحمراء",
            17, navy, true));
        button("الرئيسية", () -> home());
    }

    void manager() {
        setup("لوحة المدير", false);
        button("إضافة نتيجة مباراة", () -> result());
        button("الرئيسية", () -> home());
    }

    void referee() {
        setup("حساب الحكم", false);
        button("تسجيل نتيجة مباراة", () -> result());
        button("الرئيسية", () -> home());
    }

    void result() {
        setup("تسجيل نتيجة المباراة", false);

        EditText team1 = new EditText(this);
        team1.setHint("الفريق الأول");
        root.addView(team1);

        EditText score1 = new EditText(this);
        score1.setHint("أهداف الفريق الأول");
        score1.setInputType(2);
        root.addView(score1);

        EditText team2 = new EditText(this);
        team2.setHint("الفريق الثاني");
        root.addView(team2);

        EditText score2 = new EditText(this);
        score2.setHint("أهداف الفريق الثاني");
        score2.setInputType(2);
        root.addView(score2);

        button("حفظ النتيجة", () -> {
            if (team1.length() == 0 || team2.length() == 0 ||
                score1.length() == 0 || score2.length() == 0) {
                Toast.makeText(this, "أكمل البيانات",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            String value = team1.getText() + " " +
                score1.getText() + " - " +
                score2.getText() + " " + team2.getText();

            getSharedPreferences("league", MODE_PRIVATE)
                .edit().putString("last_result", value).apply();

            Toast.makeText(this, "تم حفظ النتيجة",
                Toast.LENGTH_LONG).show();
        });

        button("الرئيسية", () -> home());
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        home();
    }
}
