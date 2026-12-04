package M5;

import L5.C0223g;
import L5.C0224h;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UserMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h {
    private final d a;
    private final C0224h b;
    private final String c;
    private final a d = new a(false);
    private final a e = new a(true);
    private final AtomicMarkableReference<String> f = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: compiled from: UserMetadata.java */
    private class a {
        final AtomicMarkableReference<b> a;
        private final AtomicReference<Callable<Void>> b = new AtomicReference<>(null);
        private final boolean c;

        public a(boolean z) {
            this.c = z;
            this.a = new AtomicMarkableReference<>(new b(64, z ? 8192 : 1024), false);
        }

        public Map<String, String> a() {
            return this.a.getReference().a();
        }
    }

    public h(String str, Q5.f fVar, C0224h c0224h) {
        this.c = str;
        this.a = new d(fVar);
        this.b = c0224h;
    }

    public static /* synthetic */ Object a(h hVar) throws Throwable {
        hVar.g();
        return null;
    }

    public static h e(String str, Q5.f fVar, C0224h c0224h) {
        d dVar = new d(fVar);
        h hVar = new h(str, fVar, c0224h);
        hVar.d.a.getReference().d(dVar.f(str, false));
        hVar.e.a.getReference().d(dVar.f(str, true));
        hVar.f.set(dVar.g(str), false);
        return hVar;
    }

    public static String f(String str, Q5.f fVar) {
        return new d(fVar).g(str);
    }

    private void g() throws Throwable {
        boolean z;
        String strD;
        synchronized (this.f) {
            try {
                z = false;
                if (this.f.isMarked()) {
                    strD = d();
                    this.f.set(strD, false);
                    z = true;
                } else {
                    strD = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.a.k(this.c, strD);
        }
    }

    public Map<String, String> b() {
        return this.d.a();
    }

    public Map<String, String> c() {
        return this.e.a();
    }

    public String d() {
        return this.f.getReference();
    }

    public void h(String str) {
        String strC = b.c(str, 1024);
        synchronized (this.f) {
            try {
                if (C0223g.z(strC, this.f.getReference())) {
                    return;
                }
                this.f.set(strC, true);
                this.b.h(new Callable() { // from class: M5.g
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return h.a(this.a);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
