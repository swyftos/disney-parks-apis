package p326z;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DirectExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f61197a;

    b() {
    }

    static Executor a() {
        if (f61197a != null) {
            return f61197a;
        }
        synchronized (b.class) {
            try {
                if (f61197a == null) {
                    f61197a = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f61197a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
