package p024e2;

import android.os.Handler;
import android.os.Looper;
import p019d2.s;
import p047j0.g;

/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f17184a = g.a(Looper.getMainLooper());

    @Override // p019d2.s
    public void a(Runnable runnable) {
        this.f17184a.removeCallbacks(runnable);
    }

    @Override // p019d2.s
    public void b(long j5, Runnable runnable) {
        this.f17184a.postDelayed(runnable, j5);
    }
}
