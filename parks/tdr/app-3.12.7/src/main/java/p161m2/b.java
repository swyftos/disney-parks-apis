package p161m2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p148l2.h;

/* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements p161m2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f47781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f47782b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f47783c = new a();

    /* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            b.this.d(runnable);
        }
    }

    public b(Executor executor) {
        this.f47781a = new h(executor);
    }

    @Override // p161m2.a
    public Executor a() {
        return this.f47783c;
    }

    @Override // p161m2.a
    public void b(Runnable runnable) {
        this.f47781a.execute(runnable);
    }

    @Override // p161m2.a
    public h c() {
        return this.f47781a;
    }

    public void d(Runnable runnable) {
        this.f47782b.post(runnable);
    }
}
