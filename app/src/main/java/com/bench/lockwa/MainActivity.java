package com.bench.lockwa;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    SharedPreferences prefs;
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        prefs = getSharedPreferences("lockwa", MODE_PRIVATE);
        EditText password = findViewById(R.id.password);
        Button save = findViewById(R.id.save);
        Button overlayBtn = findViewById(R.id.overlay_perm);
        Button accessBtn = findViewById(R.id.accessibility);
        String existing = prefs.getString("password", "");
        if (!existing.isEmpty()) password.setText(existing);
        save.setOnClickListener(v -> {
            String p = password.getText().toString();
            if (p.length() < 4) {
                Toast.makeText(this, "Minimal 4 karakter", Toast.LENGTH_SHORT).show();
                return;
            }
            prefs.edit().putString("password", p).apply();
            Toast.makeText(this, "Password disimpan", Toast.LENGTH_SHORT).show();
        });
        overlayBtn.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName())));
            }
        });
        accessBtn.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
    }
    @Override
    protected void onResume() {
        super.onResume();
        TextView status = findViewById(R.id.status);
        boolean ov = Build.VERSION.SDK_INT < Build.VERSION_CODES.M || Settings.canDrawOverlays(this);
        String acc = Settings.Secure.getString(getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
        boolean accOn = acc != null && acc.contains(getPackageName());
        status.setText("Overlay: " + (ov ? "ON" : "OFF") + "  |  Aksesibilitas: " + (accOn ? "ON" : "OFF"));
    }
}
