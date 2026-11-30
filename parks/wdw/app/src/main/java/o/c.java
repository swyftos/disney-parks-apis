package o;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f19471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f19472d = new Executor() { // from class: o.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().d(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f19473e = new Executor() { // from class: o.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f19474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f19475b;

    private c() {
        d dVar = new d();
        this.f19475b = dVar;
        this.f19474a = dVar;
    }

    public static Executor g() {
        return f19473e;
    }

    public static c h() {
        if (f19471c != null) {
            return f19471c;
        }
        synchronized (c.class) {
            try {
                if (f19471c == null) {
                    f19471c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f19471c;
    }

    @Override // o.e
    public void a(Runnable runnable) {
        this.f19474a.a(runnable);
    }

    @Override // o.e
    public boolean c() {
        return this.f19474a.c();
    }

    @Override // o.e
    public void d(Runnable runnable) {
        this.f19474a.d(runnable);
    }
}
