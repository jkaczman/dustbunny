package rs.dustbunny;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import java.util.Locale;

public class MainActivity extends Activity {
    enum Role { CAMERA, VIEWER }

    private Role role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            String saved = savedInstanceState.getString("role");
            if (saved != null) role = Role.valueOf(saved);
        }
        show();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (role != null) outState.putString("role", role.name());
    }

    private void show() {
        if (role == null) {
            setContentView(R.layout.choose_screen);
            findViewById(R.id.camera_button).setOnClickListener(v -> choose(Role.CAMERA));
            findViewById(R.id.viewer_button).setOnClickListener(v -> choose(Role.VIEWER));
        } else {
            TextView text = new TextView(this);
            text.setFitsSystemWindows(true);
            text.setText(role.name().toLowerCase(Locale.ROOT));
            setContentView(text);
        }
    }

    private void choose(Role chosen) {
        role = chosen;
        show();
    }
}
