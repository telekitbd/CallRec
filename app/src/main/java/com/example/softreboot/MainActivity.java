package com.example.softreboot;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(48, 48, 48, 48);
        add(box, "Soft Reboot (Zygote)", "setprop ctl.restart zygote");
        add(box, "Userspace Reboot",
            "[ \"$(getprop init.userspace_reboot.is_supported)\" = true ] && svc power reboot userspace");
        setContentView(box);
    }

    private void add(LinearLayout box, String label, String command) {
        Button b = new Button(this);
        b.setText(label);
        b.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle(label + "?")
            .setPositiveButton("OK", (d, w) -> run(command))
            .setNegativeButton("Cancel", null)
            .show());
        box.addView(b);
    }

    private void run(String command) {
        new Thread(() -> {
            try {
                int code = new ProcessBuilder("su", "-c", command).start().waitFor();
                if (code != 0) show("ব্যর্থ: root অনুমতি নেই অথবা ডিভাইস সাপোর্ট করে না");
            } catch (Exception e) {
                show("su পাওয়া যায়নি");
            }
        }).start();
    }

    private void show(String text) {
        runOnUiThread(() -> Toast.makeText(this, text, Toast.LENGTH_LONG).show());
    }
}
