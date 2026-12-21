package p108i2;

import android.content.Context;
import p161m2.a;

/* JADX INFO: compiled from: Trackers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static g f34388e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f34389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f34390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f34391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f34392d;

    private g(Context context, a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f34389a = new a(applicationContext, aVar);
        this.f34390b = new b(applicationContext, aVar);
        this.f34391c = new e(applicationContext, aVar);
        this.f34392d = new f(applicationContext, aVar);
    }

    public static synchronized g c(Context context, a aVar) {
        try {
            if (f34388e == null) {
                f34388e = new g(context, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34388e;
    }

    public a a() {
        return this.f34389a;
    }

    public b b() {
        return this.f34390b;
    }

    public e d() {
        return this.f34391c;
    }

    public f e() {
        return this.f34392d;
    }
}
