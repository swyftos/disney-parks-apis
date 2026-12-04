package androidx.room;

import android.annotation.SuppressLint;
import androidx.p005lifecycle.LiveData;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: RoomTrackingLiveData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class j<T> extends LiveData<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final f f12654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f12655m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Callable<T> f12656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.room.c f12657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final d.c f12658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final AtomicBoolean f12659q = new AtomicBoolean(true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final AtomicBoolean f12660r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final AtomicBoolean f12661s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Runnable f12662t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Runnable f12663u = new b();

    /* JADX INFO: compiled from: RoomTrackingLiveData.java */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x003b */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            boolean z4;
            if (j.this.f12661s.compareAndSet(false, true)) {
                j.this.f12654l.i().b(j.this.f12658p);
            }
            do {
                if (j.this.f12660r.compareAndSet(false, true)) {
                    T tCall = null;
                    z4 = false;
                    while (j.this.f12659q.compareAndSet(true, false)) {
                        try {
                            tCall = j.this.f12656n.call();
                            z4 = true;
                        } catch (Exception e5) {
                            throw new RuntimeException("Exception while computing database live data.", e5);
                        }
                    }
                    if (z4) {
                        j.this.m(tCall);
                    }
                    j.this.f12660r.set(false);
                } else {
                    z4 = false;
                }
                if (!z4) {
                    return;
                }
            } while (j.this.f12659q.get());
        }
    }

    /* JADX INFO: compiled from: RoomTrackingLiveData.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zG = j.this.g();
            if (j.this.f12659q.compareAndSet(false, true) && zG) {
                j.this.r().execute(j.this.f12662t);
            }
        }
    }

    /* JADX INFO: compiled from: RoomTrackingLiveData.java */
    class c extends d.c {
        c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.d.c
        public void b(Set<String> set) {
            p041i.c.h().b(j.this.f12663u);
        }
    }

    @SuppressLint({"RestrictedApi"})
    j(f fVar, androidx.room.c cVar, boolean z4, Callable<T> callable, String[] strArr) {
        this.f12654l = fVar;
        this.f12655m = z4;
        this.f12656n = callable;
        this.f12657o = cVar;
        this.f12658p = new c(strArr);
    }

    @Override // androidx.p005lifecycle.LiveData
    protected void k() {
        super.k();
        this.f12657o.b(this);
        r().execute(this.f12662t);
    }

    @Override // androidx.p005lifecycle.LiveData
    protected void l() {
        super.l();
        this.f12657o.c(this);
    }

    Executor r() {
        return this.f12655m ? this.f12654l.l() : this.f12654l.k();
    }
}
