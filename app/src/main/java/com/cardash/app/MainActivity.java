package com.cardash.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private int white = Color.rgb(245, 245, 247);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().addFlags(
                WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
        );

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN |
                View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setPadding(12, 12, 12, 12);
        root.setBackgroundColor(Color.rgb(8, 9, 11));

        LinearLayout.LayoutParams musicParams =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1f
                );

        LinearLayout.LayoutParams mapParams =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        2f
                );

        mapParams.setMargins(12, 0, 0, 0);

        root.addView(createMusicPanel(), musicParams);
        root.addView(createMapPanel(), mapParams);

        setContentView(root);
    }

    private LinearLayout createMusicPanel() {

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setGravity(Gravity.CENTER_HORIZONTAL);
        panel.setPadding(22, 22, 22, 22);
        panel.setBackgroundColor(Color.rgb(24, 24, 28));

        TextView service = text(
                "YouTube Music",
                17,
                Color.rgb(255, 55, 95)
        );

        service.setGravity(Gravity.CENTER);

        TextView cover = text("♫", 68, white);
        cover.setGravity(Gravity.CENTER);
        cover.setBackgroundColor(Color.rgb(42, 42, 48));

        LinearLayout.LayoutParams coverParams =
                new LinearLayout.LayoutParams(260, 260);
        coverParams.setMargins(0, 22, 0, 20);

        TextView song = text(
                "Naziv pesme",
                21,
                white
                  );
        song.setGravity(Gravity.CENTER);
        song.setSingleLine(true);

        TextView artist = text(
                "Izvođač",
                15,
                Color.rgb(170, 170, 176)
        );
        artist.setGravity(Gravity.CENTER);
        artist.setSingleLine(true);

        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.HORIZONTAL);
        controls.setGravity(Gravity.CENTER);

        Button previous = new Button(this);
        previous.setText("◀");

        Button play = new Button(this);
        play.setText("▶");

        Button next = new Button(this);
        next.setText("▶|");

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        0,
                        75,
                        1f
                );

        controls.addView(previous, buttonParams);
        controls.addView(play, buttonParams);
        controls.addView(next, buttonParams);

        panel.addView(service);
        panel.addView(cover, coverParams);
        panel.addView(song);
        panel.addView(artist);

        LinearLayout.LayoutParams spacer =
                new LinearLayout.LayoutParams(
                        1,
                        0,
                        1f
                );

        View emptySpace = new View(this);
        panel.addView(emptySpace, spacer);
        panel.addView(controls);

        return panel;
    }

    private FrameLayout createMapPanel() {

        FrameLayout panel = new FrameLayout(this);
        panel.setBackgroundColor(Color.rgb(31, 35, 41));

        TextView map = text(
                "GOOGLE MAPS\nTEST MAPA",
                27,
                Color.rgb(105, 115, 125)
        );

        map.setGravity(Gravity.CENTER);

        FrameLayout.LayoutParams mapParams =
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.MATCH_PARENT
                );

        panel.addView(map, mapParams);

        TextView speed = text(
                "0 km/h",
                27,
                Color.WHITE
        );

        speed.setPadding(25, 12, 25, 12);
        speed.setBackgroundColor(Color.rgb(10, 11, 14));

        FrameLayout.LayoutParams speedParams =
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.WRAP_CONTENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT,
                        Gravity.BOTTOM | Gravity.LEFT
                );

        speedParams.setMargins(25, 25, 25, 25);

        panel.addView(speed, speedParams);

        Button search = new Button(this);
        search.setText("🔍");
        search.setTextSize(23);

        FrameLayout.LayoutParams searchParams =
                new FrameLayout.LayoutParams(
                        120,
                        90,
                        Gravity.BOTTOM | Gravity.RIGHT
                );

        searchParams.setMargins(25, 25, 25, 25);

        panel.addView(search, searchParams);

        return panel;
    }

    private TextView text(
            String value,
            int size,
            int color
    ) {
        TextView view = new TextView(this);

        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);

        return view;
    }
}
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "CarDash"
include(":app")
plugins {
    id("com.android.application") version "8.7.3" apply false
}
