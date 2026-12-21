package co.ujet.android.data;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.UjetCustomData;
import co.ujet.android.UjetPreferredChannel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
