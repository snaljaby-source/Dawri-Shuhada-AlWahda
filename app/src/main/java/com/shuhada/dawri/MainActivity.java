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
    int navy = Color.rgb(13, 23, 43);
    int panel = Color.rgb(25, 39, 62);
    int green = Color.rgb(0, 190, 125);
    int white = Color.WHITE;
    int gray = Color.rgb(165, 178, 197);

    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    TextView label(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    void space(int h) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(1, h));
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(15, 20, 15, 20);
        root.setBackgroundColor(navy);
        scroll.addView(root);
        setContentView(scroll);

        root.addView(label(title, 24, white, true));
    }

    void button(String s, Runnable r) {
        TextView b = label(s, 16, white, true);
        b.setPadding(15, 15, 15, 15);
        b.setBackground(bg(panel, 18));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 5, 0, 5);
        root.addView(b, p);
        b.setOnClickListener(v -> r.run());
    }

    void section(String s) {
        space(18);
        root.addView(label(s, 20, green, true));
        space(8);
    }

    void home() {
        setup("⚽ دوري شهداء الوحدة");

        space(10);
        TextView banner = label(
            "النسخة الثالثة\n1448هـ - 2026/2027\nمتعة المنافسة تبدأ هنا",
            20, white, true);
        banner.setPadding(15, 30, 15, 30);
        banner.setBackground(bg(green, 22));
        root.addView(banner);

        section("المباريات");

        button("📅 جدول المباريات", () -> matches());
        button("🔴 المباريات المباشرة", () -> live());
        button("🏁 النتائج السابقة", () -> results());

        section("ترتيب وإحصائيات");

        button("🏆 ترتيب الفرق", () -> standings());
        button("🥇 الهدافون", () -> scorers());
        button("🟨 البطاقات", () -> cards());

        section("الأقسام");

        button("👕 الفرق واللاعبون", () -> teams());
        button("👨‍💼 إدارة الدوري", () -> manager());
        button("🧑‍⚖️ حساب الحكم", () -> referee());

        space(20);
        root.addView(label("دوري شهداء الوحدة الرياضي",
            13, gray, false));
    }

    void page(String title, String message) {
        setup(title);
        space(25);
        root.addView(label(message, 18, white, true));
        space(25);
        button("العودة للرئيسية", () -> home());
    }

    void matches() {
        page("📅 جدول المباريات",
            "لا توجد مباريات مجدولة حالياً");
    }

    void live() {
        page("🔴 مباشر",
            "لا توجد مباريات مباشرة حالياً");
    }

    void results() {
        page("🏁 النتائج",
            getSharedPreferences("league", 0)
            .getString("last_result", "لا توجد نتائج محفوظة"));
    }

    void standings() {
        page("🏆 ترتيب الفرق",
            "سيظهر ترتيب الفرق ونقاطها هنا");
    }

    void scorers() {
        page("🥇 الهدافون",
            "قائمة هدافي الدوري");
    }

    void cards() {
        page("🟨 البطاقات",
            "سجل البطاقات الصفراء والحمراء");
    }

    void teams() {
        page("👕 الفرق واللاعبون",
            "إدارة الفرق وقوائم اللاعبين");
    }

    void manager() {
        setup("لوحة إدارة الدوري");
        button("تسجيل نتيجة مباراة", () -> result());
        button("العودة", () -> home());
    }

    void referee() {
        setup("حساب الحكم");
        button("تسجيل نتيجة مباراة", () -> result());
        button("العودة", () -> home());
    }

    void result() {
        setup("تسجيل نتيجة مباراة");

        EditText a = new EditText(this);
        a.setHint("الفريق الأول");
        root.addView(a);

        EditText x = new EditText(this);
        x.setHint("أهداف الفريق الأول");
        x.setInputType(2);
        root.addView(x);

        EditText b = new EditText(this);
        b.setHint("الفريق الثاني");
        root.addView(b);

        EditText y = new EditText(this);
        y.setHint("أهداف الفريق الثاني");
        y.setInputType(2);
        root.addView(y);

        button("حفظ النتيجة", () -> {
            if (a.length() == 0 || b.length() == 0 ||
                x.length() == 0 || y.length() == 0) {
                Toast.makeText(this, "أكمل البيانات",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            String r = a.getText() + " " + x.getText() +
                " - " + y.getText() + " " + b.getText();

            getSharedPreferences("league", 0).edit()
                .putString("last_result", r).apply();

            Toast.makeText(this, "تم حفظ النتيجة",
                Toast.LENGTH_LONG).show();
        });

        button("العودة", () -> home());
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        home();
    }
}
