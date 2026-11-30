package xg0;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class q3 {
    public static String a(Context context) {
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
