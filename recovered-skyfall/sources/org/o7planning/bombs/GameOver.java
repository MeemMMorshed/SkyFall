package org.o7planning.bombs;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: base/dex/classes.dex */
public class GameOver extends AppCompatActivity {
    TextView tvPoints;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.game_over);
        this.tvPoints = (TextView) findViewById(R.id.tvPoints);
        int i = getIntent().getExtras().getInt("points");
        this.tvPoints.setText("Score:" + i);
    }

    public void restart(View view) {
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        finish();
    }
}
