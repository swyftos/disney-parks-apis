package p049j2;

import android.content.Context;
import p068n2.a;

/* JADX INFO: compiled from: Trackers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static g f17890e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f17891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f17892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f17893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f17894d;

    private g(Context context, a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f17891a = new a(applicationContext, aVar);
        this.f17892b = new b(applicationContext, aVar);
        this.f17893c = new e(applicationContext, aVar);
        this.f17894d = new f(applicationContext, aVar);
    }

    public static synchronized g c(Context context, a aVar) {
        try {
            if (f17890e == null) {
                f17890e = new g(context, aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f17890e;
    }

    public a a() {
        return this.f17891a;
    }

    public b b() {
        return this.f17892b;
    }

    public e d() {
        return this.f17893c;
    }

    public f e() {
        return this.f17894d;
    }
}
