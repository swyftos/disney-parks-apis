package p122z;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f21741a;

    b() {
    }

    static Executor a() {
        if (f21741a != null) {
            return f21741a;
        }
        synchronized (b.class) {
            try {
                if (f21741a == null) {
                    f21741a = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f21741a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
