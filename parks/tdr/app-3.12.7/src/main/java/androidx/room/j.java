package androidx.room;

import android.annotation.SuppressLint;
import androidx.p013lifecycle.LiveData;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: RoomTrackingLiveData.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class j<T> extends LiveData<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final f f22006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final boolean f22007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Callable<T> f22008n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.room.c f22009o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final d.c f22010p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final AtomicBoolean f22011q = new AtomicBoolean(true);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final AtomicBoolean f22012r = new AtomicBoolean(false);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final AtomicBoolean f22013s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Runnable f22014t = new a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final Runnable f22015u = new b();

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
            boolean z10;
            if (j.this.f22013s.compareAndSet(false, true)) {
                j.this.f22006l.i().b(j.this.f22010p);
            }
            do {
                if (j.this.f22012r.compareAndSet(false, true)) {
                    T tCall = null;
                    z10 = false;
                    while (j.this.f22011q.compareAndSet(true, false)) {
                        try {
                            tCall = j.this.f22008n.call();
                            z10 = true;
                        } catch (Exception e10) {
                            throw new RuntimeException("Exception while computing database live data.", e10);
                        }
                    }
                    if (z10) {
                        j.this.m(tCall);
                    }
                    j.this.f22012r.set(false);
                } else {
                    z10 = false;
                }
                if (!z10) {
                    return;
                }
            } while (j.this.f22011q.get());
        }
    }

    /* JADX INFO: compiled from: RoomTrackingLiveData.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zG = j.this.g();
            if (j.this.f22011q.compareAndSet(false, true) && zG) {
                j.this.r().execute(j.this.f22014t);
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
            p105i.c.h().b(j.this.f22015u);
        }
    }

    @SuppressLint({"RestrictedApi"})
    j(f fVar, androidx.room.c cVar, boolean z10, Callable<T> callable, String[] strArr) {
        this.f22006l = fVar;
        this.f22007m = z10;
        this.f22008n = callable;
        this.f22009o = cVar;
        this.f22010p = new c(strArr);
    }

    @Override // androidx.p013lifecycle.LiveData
    protected void k() {
        super.k();
        this.f22009o.b(this);
        r().execute(this.f22014t);
    }

    @Override // androidx.p013lifecycle.LiveData
    protected void l() {
        super.l();
        this.f22009o.c(this);
    }

    Executor r() {
        return this.f22007m ? this.f22006l.l() : this.f22006l.k();
    }
}
