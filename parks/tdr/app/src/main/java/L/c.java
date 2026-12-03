package L;

import androidx.camera.extensions.impl.ExtensionVersionImpl;
import p098u.O;

/* JADX INFO: compiled from: ExtensionVersion.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f2675a;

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
        private static ExtensionVersionImpl f2676c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f2677b;

        b() {
            if (f2676c == null) {
                f2676c = new ExtensionVersionImpl();
            }
            e eVarN = e.n(f2676c.checkApiVersion(L.b.a().d()));
            if (eVarN != null && L.b.a().b().k() == eVarN.k()) {
                this.f2677b = eVarN;
            }
            O.a("ExtenderVersion", "Selected vendor runtime: " + this.f2677b);
        }

        @Override // L.c
        e c() {
            return this.f2677b;
        }
    }

    private static c a() {
        if (f2675a != null) {
            return f2675a;
        }
        synchronized (c.class) {
            if (f2675a == null) {
                try {
                    f2675a = new b();
                } catch (NoClassDefFoundError unused) {
                    O.a("ExtenderVersion", "No versioning extender found. Falling back to default.");
                    f2675a = new a();
                }
            }
        }
        return f2675a;
    }

    public static e b() {
        return a().c();
    }

    public static boolean d(e eVar) {
        return b().a(eVar.k(), eVar.l()) >= 0;
    }

    abstract e c();
}
