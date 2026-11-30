package com.microblink.blinkcard.secured;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class lIllIIIIIl {
    public static String llIIlIlIIl(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.microblink.blinkcard.ping.preferences", 0);
        String string = sharedPreferences.getString("com.microblink.blinkcard.ping.preferences.userId", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        sharedPreferences.edit().putString("com.microblink.blinkcard.ping.preferences.userId", string2).apply();
        return string2;
    }
}
