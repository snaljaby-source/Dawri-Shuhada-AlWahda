package com.shuhada.dawri;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {
    LinearLayout root;
    ArrayList<String> teams = new ArrayList<>();
    int navy = Color.rgb(13,23,43);
    int green = Color.rgb(0,190,125);

    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(22);
        return d;
    }

    TextView label(String s, int size, int color) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    void setup(String title) {
        ScrollView sc = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(1);
        root.setPadding(18,25,18,25);
        root.setBackgroundColor(navy);
        sc.addView(root);
        setContentView(sc);
        TextView h = label(title,25,Color.WHITE);
        h.setTypeface(null,Typeface.BOLD);
        root.addView(h);
    }

    void button(String s, Runnable r) {
        TextView b = label(s,17,Color.WHITE);
        b.setPadding(15,16,15,16);
        b.setBackground(bg(green));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,8,0,8);
        root.addView(b,p);
        b.setOnClickListener(v -> r.run());
    }
    }void home() {
    setup("⚽ دوري شهداء الوحدة");

    root.addView(label("إدارة الدوري والفرق",18,Color.WHITE));

    button("👕 إدارة الفرق", () -> manageTeams());

    button("🧑 إدارة اللاعبين", () -> managePlayers());
}

    void manageTeams() {
        setup("إدارة الفرق");

        EditText name = new EditText(this);
        name.setHint("اكتب اسم الفريق");
        name.setTextColor(Color.WHITE);
        name.setHintTextColor(Color.LTGRAY);
        root.addView(name);

        button("➕ إضافة الفريق", () -> {
            String n = name.getText().toString().trim();
            if(n.isEmpty()) {
                Toast.makeText(this,"اكتب اسم الفريق",0).show();
                return;
            }
            if(teams.contains(n)) {
                Toast.makeText(this,"الفريق موجود مسبقاً",0).show();
                return;
            }
            teams.add(n);
            save();
            name.setText("");
            Toast.makeText(this,"تمت إضافة الفريق",0).show();
            manageTeams();
        });

        root.addView(label("قائمة الفرق",21,Color.WHITE));

        for(int i=0;i<teams.size();i++) {
            final int index=i;
            TextView item=label("⚽ "+teams.get(i),18,Color.WHITE);
            item.setPadding(12,15,12,15);
            item.setBackground(bg(Color.rgb(25,39,62)));
            root.addView(item);

            button("حذف "+teams.get(i), () -> {
                teams.remove(index);
                save();
                manageTeams();
            });
        }

        button("العودة للرئيسية",() -> home());
    }

    void save() {
        StringBuilder data = new StringBuilder();
        for(String s:teams) {
            data.append(s.replace("|","")).append("|");
        }
        getSharedPreferences("league",0).edit()
            .putString("teams",data.toString()).apply();
    }

    void load() {
        String data=getSharedPreferences("league",0)
            .getString("teams","");
        if(!data.isEmpty()) {
            for(String s:data.split("\\|")) {
                if(!s.isEmpty()) teams.add(s);
            }
        }
    }

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        load();
        home();
    }
}
