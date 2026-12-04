package p068n2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p064m2.h;

/* JADX INFO: compiled from: WorkManagerTaskExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements p068n2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f19036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f19037b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f19038c = new a();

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
        this.f19036a = new h(executor);
    }

    @Override // p068n2.a
    public Executor a() {
        return this.f19038c;
    }

    @Override // p068n2.a
    public void b(Runnable runnable) {
        this.f19036a.execute(runnable);
    }

    @Override // p068n2.a
    public h c() {
        return this.f19036a;
    }

    public void d(Runnable runnable) {
        this.f19037b.post(runnable);
    }
}
