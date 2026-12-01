package com.forge.sample;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView view = new TextView(this);
        view.setText("Built with CryptoBot Forge");
        view.setTextSize(22);
        view.setGravity(Gravity.CENTER);
        setContentView(view);
    }
}
