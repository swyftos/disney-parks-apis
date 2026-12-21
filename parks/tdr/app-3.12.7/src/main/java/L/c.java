package L;

import androidx.camera.extensions.impl.ExtensionVersionImpl;
import p261u.O;

/* JADX INFO: compiled from: ExtensionVersion.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f5081a;

    /* JADX INFO: compiled from: ExtensionVersion.java */
    private static class a extends c {
        a() {
        }

        @Override // L.c
        e c() {
            return null;
        }
    }

    /* JADX INFO: compiled from: ExtensionVersion.java */
    private static class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ExtensionVersionImpl f5082c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f5083b;

        b() {
            if (f5082c == null) {
                f5082c = new ExtensionVersionImpl();
            }
            e eVarN = e.n(f5082c.checkApiVersion(L.b.a().d()));
            if (eVarN != null && L.b.a().b().k() == eVarN.k()) {
                this.f5083b = eVarN;
            }
            O.a("ExtenderVersion", "Selected vendor runtime: " + this.f5083b);
        }

        @Override // L.c
        e c() {
            return this.f5083b;
        }
    }

    private static c a() {
        if (f5081a != null) {
            return f5081a;
        }
        synchronized (c.class) {
            if (f5081a == null) {
                try {
                    f5081a = new b();
                } catch (NoClassDefFoundError unused) {
                    O.a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f5081a = new a();
                }
            }
        }
        return f5081a;
    }

    public static e b() {
        return a().c();
    }

    public static boolean d(e eVar) {
        return b().a(eVar.k(), eVar.l()) >= 0;
    }

    abstract e c();
}
