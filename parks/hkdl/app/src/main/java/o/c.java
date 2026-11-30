package o;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f19898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f19899d = new Executor() { // from class: o.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().d(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f19900e = new Executor() { // from class: o.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f19901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f19902b;

    private c() {
        d dVar = new d();
        this.f19902b = dVar;
        this.f19901a = dVar;
    }

    public static Executor g() {
        return f19900e;
    }

    public static c h() {
        if (f19898c != null) {
            return f19898c;
        }
        synchronized (c.class) {
            try {
                if (f19898c == null) {
                    f19898c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f19898c;
    }

    @Override // o.e
    public void a(Runnable runnable) {
        this.f19901a.a(runnable);
    }

    @Override // o.e
    public boolean c() {
        return this.f19901a.c();
    }

    @Override // o.e
    public void d(Runnable runnable) {
        this.f19901a.d(runnable);
    }
}
