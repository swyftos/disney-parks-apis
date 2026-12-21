package p043d2;

import android.os.Handler;
import android.os.Looper;
import p030c2.s;
import p106i0.g;

/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f32691a = g.a(Looper.getMainLooper());

    @Override // p030c2.s
    public void a(Runnable runnable) {
        this.f32691a.removeCallbacks(runnable);
    }

    @Override // p030c2.s
    public void b(long j10, Runnable runnable) {
        this.f32691a.postDelayed(runnable, j10);
    }
}
