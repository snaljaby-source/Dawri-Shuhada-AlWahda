package com.shuhada.dawri;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import android.content.*;
import java.util.*;

public class MainActivity extends Activity {

    LinearLayout layout;
    ArrayList<String> teams = new ArrayList<>();
    ArrayList<String> players = new ArrayList<>();
    SharedPreferences prefs;

    int navy = Color.rgb(15, 27, 48);
    int green = Color.rgb(30, 160, 90);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("DawriData", MODE_PRIVATE);
        load();
        home();
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 25, 25, 25);
        layout.setBackgroundColor(navy);

        scroll.addView(layout);
        setContentView(scroll);

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(25);
        heading.setGravity(Gravity.CENTER);
        heading.setPadding(10, 25, 10, 25);

        layout.addView(heading);
    }

    void button(String name, Runnable action) {
        Button b = new Button(this);
        b.setText(name);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(green)
        );

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);

        p.setMargins(0, 10, 0, 10);
        layout.addView(b, p);

        b.setOnClickListener(v -> action.run());
    }

    void home() {
        setup("⚽ دوري شهداء الوحدة");

        TextView subtitle = new TextView(this);
        subtitle.setText("إدارة البطولة");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(18);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        button("👕 إدارة الفرق", () -> manageTeams());

        button("🧑 إدارة اللاعبين", () -> managePlayers());
    }

    void manageTeams() {
        setup("إدارة الفرق");

        EditText name = new EditText(this);
        name.setHint("اكتب اسم الفريق");
        name.setTextColor(Color.WHITE);
        name.setHintTextColor(Color.LTGRAY);
        layout.addView(name);

        button("إضافة فريق", () -> {
            String n = name.getText().toString().trim();

            if (!n.isEmpty()) {
                teams.add(n);
                save();
                manageTeams();
            }
        });

        for (int i = 0; i < teams.size(); i++) {
            final int index = i;

            button("❌ حذف: " + teams.get(i), () -> {
                teams.remove(index);
                save();
                manageTeams();
            });
        }

        button("العودة للرئيسية", () -> home());
    }

    void managePlayers() {
        setup("إدارة اللاعبين");

        EditText playerName = new EditText(this);
        playerName.setHint("اسم اللاعب");
        playerName.setTextColor(Color.WHITE);
        playerName.setHintTextColor(Color.LTGRAY);
        layout.addView(playerName);

        EditText number = new EditText(this);
        number.setHint("رقم القميص");
        number.setInputType(2);
        number.setTextColor(Color.WHITE);
        number.setHintTextColor(Color.LTGRAY);
        layout.addView(number);

        Spinner teamSpinner = new Spinner(this);

        ArrayList<String> choices = new ArrayList<>(teams);

        if (choices.isEmpty()) {
            choices.add("أضف فريقًا أولًا");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_item,
            choices
        );

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        teamSpinner.setAdapter(adapter);
        layout.addView(teamSpinner);

        button("إضافة لاعب", () -> {
            String n = playerName.getText().toString().trim();
            String num = number.getText().toString().trim();

            if (n.isEmpty() || num.isEmpty() || teams.isEmpty()) {
                Toast.makeText(
                    this,
                    "أدخل الاسم والرقم وأضف فريقًا أولًا",
                    Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String team = teamSpinner.getSelectedItem().toString();

            players.add(n + " - رقم " + num + " - " + team);

            save();
            managePlayers();
        });

        for (int i = 0; i < players.size(); i++) {
            final int index = i;

            button("❌ حذف: " + players.get(i), () -> {
                players.remove(index);
                save();
                managePlayers();
            });
        }

        button("العودة للرئيسية", () -> home());
    }

    void save() {
        prefs.edit()
            .putString("teams", android.text.TextUtils.join("~", teams))
            .putString("players", android.text.TextUtils.join("~", players))
            .apply();
    }

    void load() {
        String t = prefs.getString("teams", "");
        String p = prefs.getString("players", "");

        if (!t.isEmpty()) {
            teams.addAll(Arrays.asList(t.split("~")));
        }

        if (!p.isEmpty()) {
            players.addAll(Arrays.asList(p.split("~")));
        }
    }
}
