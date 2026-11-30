package xg0;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class o1 {
    public final SharedPreferences a;

    public o1(String str, Context context) {
        this.a = context.getSharedPreferences(str, 0);
    }

    public final void a(long j) {
        this.a.edit().putLong("com.microblink.blinkcard.baltazar.preferences.lease", j).apply();
    }

    public final void b(Boolean bool) {
        this.a.edit().putBoolean("com.microblink.blinkcard.baltazar.preferences.licenceUnlocked", bool.booleanValue()).apply();
    }

    public final void c(String str, String str2) {
        this.a.edit().putString(str, str2).apply();
    }
}
