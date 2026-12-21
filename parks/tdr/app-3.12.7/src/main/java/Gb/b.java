package Gb;

import android.content.Context;

/* JADX INFO: compiled from: BeaconLocalBroadcastProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f2381c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2383b = 0;

    private b(Context context) {
        this.f2382a = context;
    }

    public static synchronized b a(Context context) {
        try {
            if (f2381c == null) {
                f2381c = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2381c;
    }

    public void b() {
        this.f2383b++;
        Jb.d.a("BeaconLocalBroadcastProcessor", "Register calls: global=" + this.f2383b, new Object[0]);
        c();
    }

    public void c() {
        this.f2383b--;
    }
}
