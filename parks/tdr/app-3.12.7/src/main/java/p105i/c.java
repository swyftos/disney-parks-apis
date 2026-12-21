package p105i;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f34324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f34325d = new Executor() { // from class: i.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().d(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f34326e = new Executor() { // from class: i.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f34327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f34328b;

    private c() {
        d dVar = new d();
        this.f34328b = dVar;
        this.f34327a = dVar;
    }

    public static Executor g() {
        return f34326e;
    }

    public static c h() {
        if (f34324c != null) {
            return f34324c;
        }
        synchronized (c.class) {
            try {
                if (f34324c == null) {
                    f34324c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f34324c;
    }

    @Override // p105i.e
    public void a(Runnable runnable) {
        this.f34327a.a(runnable);
    }

    @Override // p105i.e
    public boolean c() {
        return this.f34327a.c();
    }

    @Override // p105i.e
    public void d(Runnable runnable) {
        this.f34327a.d(runnable);
    }
}
