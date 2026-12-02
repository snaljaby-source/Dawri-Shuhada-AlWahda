
package com.shuhada.dawri;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends Activity {

    LinearLayout root;
    ArrayList<String> teams = new ArrayList<>();
    ArrayList<String> players = new ArrayList<>();
    int navy = Color.rgb(13,23,43);
    int green = Color.rgb(0,190,125);

    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(20);
        return d;
    }

    TextView label(String s,int size,int color) {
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
        root.addView(label(title,25,Color.WHITE));
    }

    void button(String s,Runnable r) {
        TextView b=label(s,17,Color.WHITE);
        b.setPadding(15,15,15,15);
        b.setBackground(bg(green));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,7,0,7);
        root.addView(b,p);
        b.setOnClickListener(v -> r.run());
    }

    EditText field(String hint) {
        EditText e=new EditText(this);
        e.setHint(hint);
        e.setTextColor(Color.WHITE);
        e.setHintTextColor(Color.LTGRAY);
        root.addView(e);
        return e;
    }

    void home() {
        setup("⚽ دوري شهداء الوحدة");
        button("👕 إدارة الفرق",()->manageTeams());
        button("🧑 إدارة اللاعبين",()->managePlayers());
    }

    void manageTeams() {
        setup("إدارة الفرق");
        EditText name=field("اسم الفريق");

        button("إضافة الفريق",()->{
            String n=name.getText().toString().trim();
            if(n.isEmpty()) return;
            if(!teams.contains(n)) {
                teams.add(n);
                save();
                manageTeams();
            }
        });

        for(int i=0;i<teams.size();i++) {
            final int x=i;
            root.addView(label("⚽ "+teams.get(i),18,Color.WHITE));
            button("حذف الفريق",()->{
                teams.remove(x);
                save();
                manageTeams();
            });
        }
        button("الرئيسية",()->home());
    }

    void managePlayers() {
        setup("إدارة اللاعبين");

        EditText name=field("اسم اللاعب");
        EditText number=field("رقم القميص");
        number.setInputType(2);

        Spinner team=new Spinner(this);
        team.setAdapter(new ArrayAdapter<String>(
            this,android.R.layout.simple_spinner_dropdown_item,
            teams.toArray(new String[0])));
        root.addView(team);

        button("إضافة اللاعب",()->{
            if(name.length()==0 || number.length()==0 ||
                teams.isEmpty()) {
                Toast.makeText(this,"أكمل البيانات وأضف فريقاً أولاً",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            String p=name.getText()+" | رقم "+
                number.getText()+" | "+team.getSelectedItem();

            players.add(p);
            save();
            managePlayers();
        });

        root.addView(label("قائمة اللاعبين",20,Color.WHITE));

        for(int i=0;i<players.size();i++) {
            final int x=i;
            root.addView(label(players.get(i),17,Color.WHITE));
            button("حذف اللاعب",()->{
                players.remove(x);
                save();
                managePlayers();
            });
        }

        button("الرئيسية",()->home());
    }

    void save() {
        StringBuilder t=new StringBuilder();
        for(String s:teams) t.append(s).append("|");

        StringBuilder p=new StringBuilder();
        for(String s:players) p.append(s).append("|");

        getSharedPreferences("league",0).edit()
            .putString("teams",t.toString())
            .putString("players",p.toString()).apply();
    }

    void load() {
        String t=getSharedPreferences("league",0)
            .getString("teams","");
        String p=getSharedPreferences("league",0)
            .getString("players","");

        if(!t.isEmpty())
            for(String s:t.split("\\|"))
                if(!s.isEmpty()) teams.add(s);

        if(!p.isEmpty())
            for(String s:p.split("\\|"))
                if(!s.isEmpty()) players.add(s);
    }

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);
        load();
        home();
    }
}
