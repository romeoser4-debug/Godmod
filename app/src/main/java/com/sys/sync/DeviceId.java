package com.sys.sync;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.security.MessageDigest;
import java.util.UUID;

public class DeviceId {
    private static final String PREF = "dev"; private static final String KEY = "id";
    public static synchronized String get(Context c) {
        String cur = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, null);
        if (cur != null) return cur;
        String androidId = Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID);
        if (androidId == null) androidId = UUID.randomUUID().toString();
        String raw = Build.MANUFACTURER + "|" + Build.MODEL + "|" + androidId;
        String id = sha1(raw).substring(0, 8);
        c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString(KEY, id).apply();
        return id;
    }
    public static String label(Context c) { return Build.MANUFACTURER + " " + Build.MODEL + " [" + get(c) + "]"; }
    private static String sha1(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] d = md.digest(s.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : d) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) { return "unknown0"; }
    }
              }
