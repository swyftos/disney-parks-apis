package J5;

import I5.C0879g;
import I5.C0880h;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UserMetadata.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f4260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0880h f4261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4263d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f4264e = new a(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicMarkableReference<String> f4265f = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: compiled from: UserMetadata.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicMarkableReference<b> f4266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference<Callable<Void>> f4267b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f4268c;

        public a(boolean z10) {
            this.f4268c = z10;
            this.f4266a = new AtomicMarkableReference<>(new b(64, z10 ? 8192 : 1024), false);
        }

        public Map<String, String> a() {
            return this.f4266a.getReference().a();
        }
    }

    public h(String str, N5.f fVar, C0880h c0880h) {
        this.f4262c = str;
        this.f4260a = new d(fVar);
        this.f4261b = c0880h;
    }

    public static /* synthetic */ Object a(h hVar) throws Throwable {
        hVar.g();
        return null;
    }

    public static h e(String str, N5.f fVar, C0880h c0880h) {
        d dVar = new d(fVar);
        h hVar = new h(str, fVar, c0880h);
        hVar.f4263d.f4266a.getReference().d(dVar.f(str, false));
        hVar.f4264e.f4266a.getReference().d(dVar.f(str, true));
        hVar.f4265f.set(dVar.g(str), false);
        return hVar;
    }

    public static String f(String str, N5.f fVar) {
        return new d(fVar).g(str);
    }

    private void g() throws Throwable {
        boolean z10;
        String strD;
        synchronized (this.f4265f) {
            try {
                z10 = false;
                if (this.f4265f.isMarked()) {
                    strD = d();
                    this.f4265f.set(strD, false);
                    z10 = true;
                } else {
                    strD = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            this.f4260a.k(this.f4262c, strD);
        }
    }

    public Map<String, String> b() {
        return this.f4263d.a();
    }

    public Map<String, String> c() {
        return this.f4264e.a();
    }

    public String d() {
        return this.f4265f.getReference();
    }

    public void h(String str) {
        String strC = b.c(str, 1024);
        synchronized (this.f4265f) {
            try {
                if (C0879g.z(strC, this.f4265f.getReference())) {
                    return;
                }
                this.f4265f.set(strC, true);
                this.f4261b.h(new Callable() { // from class: J5.g
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return h.a(this.f4259a);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
