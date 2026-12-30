
package com.prosha.vpn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    TextView status;
    boolean connected = false;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(7, 27, 22));

        TextView title = new TextView(this);
        title.setText("ПРОША VPN");
        title.setTextSize(32);
        title.setTextColor(Color.rgb(74, 222, 128));
        layout.addView(title);

        status = new TextView(this);
        status.setText("DISCONNECTED");
        status.setTextColor(Color.WHITE);
        status.setTextSize(20);
        layout.addView(status);

        Button button = new Button(this);
        button.setText("ВКЛЮЧИТЬ VPN");
        layout.addView(button);

        button.setOnClickListener(v -> {
            connected = !connected;
            status.setText(connected ? "DEMO CONNECTED" : "DISCONNECTED");
            button.setText(connected ? "ОТКЛЮЧИТЬ" : "ВКЛЮЧИТЬ VPN");
        });

        setContentView(layout);
    }
}
