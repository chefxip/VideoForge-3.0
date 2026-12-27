package com.videoforge;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setGravity(Gravity.CENTER);
        int padding = (int) (24 * getResources().getDisplayMetrics().density);
        content.setPadding(padding, padding, padding, padding);

        TextView title = new TextView(this);
        title.setText("VideoForge 3.0");
        title.setTextSize(28);
        title.setGravity(Gravity.CENTER);
        content.addView(title);

        TextView status = new TextView(this);
        status.setText("Base Android prête. L’interface et le moteur vidéo ne sont pas inclus dans ce dépôt.");
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, padding / 2, 0, 0);
        content.addView(status);

        setContentView(content);
    }
}
