package co.ujet.android.data;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.UjetCustomData;
import co.ujet.android.UjetPreferredChannel;

/* JADX INFO: loaded from: classes2.dex */
public class UjetContext {
    public static UjetContext g;
    public final SharedPreferences a;
    public String b;
    public String c;
    public String d;
    public UjetCustomData e;
    public UjetPreferredChannel f;

    public UjetContext(Context context) {
        this.a = context.getSharedPreferences("co.ujet.android.context", 0);
    }

    public final void a(boolean z) {
        this.a.edit().putBoolean("skip_splash", z).apply();
    }
}
