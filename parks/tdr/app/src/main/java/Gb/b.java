package Gb;

import android.content.Context;

/* JADX INFO: compiled from: BeaconLocalBroadcastProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class b {
    private static b c;
    private Context a;
    int b = 0;

    private b(Context context) {
        this.a = context;
    }

    public static synchronized b a(Context context) {
        try {
            if (c == null) {
                c = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public void b() {
        this.b++;
        Jb.d.a("BeaconLocalBroadcastProcessor", "Register calls: global=" + this.b, new Object[0]);
        c();
    }

    public void c() {
        this.b--;
    }
}
