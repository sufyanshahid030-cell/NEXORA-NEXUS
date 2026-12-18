package com.nexora.nexus;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.app.Notification;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONObject;

public class NexoraNotificationListener extends NotificationListenerService {
    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null || sbn.getPackageName().equals(getPackageName())) return;
        try {
            Bundle extras = sbn.getNotification().extras;
            JSONObject item = new JSONObject();
            item.put("app", sbn.getPackageName());
            item.put("title", String.valueOf(extras.getCharSequence(Notification.EXTRA_TITLE, "")));
            CharSequence text = extras.getCharSequence(Notification.EXTRA_BIG_TEXT);
            if (text == null) text = extras.getCharSequence(Notification.EXTRA_TEXT, "");
            item.put("text", String.valueOf(text));
            JSONArray list = new JSONArray(getSharedPreferences("nexora", MODE_PRIVATE).getString("nexora_notifications", "[]"));
            JSONArray next = new JSONArray();
            next.put(item);
            for (int i = 0; i < list.length() && i < 9; i++) next.put(list.getJSONObject(i));
            getSharedPreferences("nexora", MODE_PRIVATE).edit().putString("nexora_notifications", next.toString()).apply();
        } catch (Exception ignored) { }
    }
}