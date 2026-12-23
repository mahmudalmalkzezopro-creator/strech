package com.test.stretch;

import android.app.Activity;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.os.Bundle;
import android.view.Surface;
import android.view.SurfaceView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
  TextView log;
  SurfaceView sv;
  VirtualDisplay vd;

  protected void onCreate(Bundle b) {
    super.onCreate(b);
    LinearLayout l = new LinearLayout(this);
    l.setOrientation(LinearLayout.VERTICAL);
    Button btn = new Button(this);
    btn.setText("Test virtual display");
    log = new TextView(this);
    sv = new SurfaceView(this);
    l.addView(btn);
    l.addView(log);
    l.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1f));
    setContentView(l);
    btn.setOnClickListener(v -> test());
  }

  void test() {
    try {
      Surface s = sv.getHolder().getSurface();
      if (s == null || !s.isValid()) {
        log.setText("Surface not ready");
        return;
      }
      DisplayManager dm = (DisplayManager) getSystemService(Context.DISPLAY_SERVICE);
      vd = dm.createVirtualDisplay("stretch", 1080, 1440, 320, s, 0);
      log.setText("OK: virtual display id " + vd.getDisplay().getDisplayId());
    } catch (Throwable t) {
      log.setText("FAIL: " + t);
    }
  }
}
