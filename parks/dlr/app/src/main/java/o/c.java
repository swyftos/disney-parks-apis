package o;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f20126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f20127d = new Executor() { // from class: o.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().d(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f20128e = new Executor() { // from class: o.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f20129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f20130b;

    private c() {
        d dVar = new d();
        this.f20130b = dVar;
        this.f20129a = dVar;
    }

    public static Executor g() {
        return f20128e;
    }

    public static c h() {
        if (f20126c != null) {
            return f20126c;
        }
        synchronized (c.class) {
            try {
                if (f20126c == null) {
                    f20126c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f20126c;
    }

    @Override // o.e
    public void a(Runnable runnable) {
        this.f20129a.a(runnable);
    }

    @Override // o.e
    public boolean c() {
        return this.f20129a.c();
    }

    @Override // o.e
    public void d(Runnable runnable) {
        this.f20129a.d(runnable);
    }
}
