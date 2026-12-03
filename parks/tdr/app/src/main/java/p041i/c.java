package p041i;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f17659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f17660d = new Executor() { // from class: i.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().d(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f17661e = new Executor() { // from class: i.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f17662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f17663b;

    private c() {
        d dVar = new d();
        this.f17663b = dVar;
        this.f17662a = dVar;
    }

    public static Executor g() {
        return f17661e;
    }

    public static c h() {
        if (f17659c != null) {
            return f17659c;
        }
        synchronized (c.class) {
            try {
                if (f17659c == null) {
                    f17659c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f17659c;
    }

    @Override // p041i.e
    public void a(Runnable runnable) {
        this.f17662a.a(runnable);
    }

    @Override // p041i.e
    public boolean c() {
        return this.f17662a.c();
    }

    @Override // p041i.e
    public void d(Runnable runnable) {
        this.f17662a.d(runnable);
    }
}
