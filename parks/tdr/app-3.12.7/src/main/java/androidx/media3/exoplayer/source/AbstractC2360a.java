package androidx.media3.exoplayer.source;

import M0.C1466a;
import R0.u1;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2360a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<r.c> f20562a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<r.c> f20563b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.a f20564c = new s.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.h.a f20565d = new androidx.media3.exoplayer.drm.h.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Looper f20566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J0.E f20567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u1 f20568g;

    protected abstract void A();

    @Override // androidx.media3.exoplayer.source.r
    public final void a(Handler handler, s sVar) {
        C1466a.e(handler);
        C1466a.e(sVar);
        this.f20564c.f(handler, sVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void b(s sVar) {
        this.f20564c.q(sVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void d(r.c cVar, O0.o oVar, u1 u1Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f20566e;
        C1466a.a(looper == null || looper == looperMyLooper);
        this.f20568g = u1Var;
        J0.E e10 = this.f20567f;
        this.f20562a.add(cVar);
        if (this.f20566e == null) {
            this.f20566e = looperMyLooper;
            this.f20563b.add(cVar);
            y(oVar);
        } else if (e10 != null) {
            i(cVar);
            cVar.a(this, e10);
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void e(Handler handler, androidx.media3.exoplayer.drm.h hVar) {
        C1466a.e(handler);
        C1466a.e(hVar);
        this.f20565d.g(handler, hVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void f(androidx.media3.exoplayer.drm.h hVar) {
        this.f20565d.n(hVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void i(r.c cVar) {
        C1466a.e(this.f20566e);
        boolean zIsEmpty = this.f20563b.isEmpty();
        this.f20563b.add(cVar);
        if (zIsEmpty) {
            v();
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void k(r.c cVar) {
        this.f20562a.remove(cVar);
        if (!this.f20562a.isEmpty()) {
            l(cVar);
            return;
        }
        this.f20566e = null;
        this.f20567f = null;
        this.f20568g = null;
        this.f20563b.clear();
        A();
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void l(r.c cVar) {
        boolean zIsEmpty = this.f20563b.isEmpty();
        this.f20563b.remove(cVar);
        if (zIsEmpty || !this.f20563b.isEmpty()) {
            return;
        }
        u();
    }

    protected final androidx.media3.exoplayer.drm.h.a q(int i10, r.b bVar) {
        return this.f20565d.o(i10, bVar);
    }

    protected final androidx.media3.exoplayer.drm.h.a r(r.b bVar) {
        return this.f20565d.o(0, bVar);
    }

    protected final s.a s(int i10, r.b bVar) {
        return this.f20564c.r(i10, bVar);
    }

    protected final s.a t(r.b bVar) {
        return this.f20564c.r(0, bVar);
    }

    protected final u1 w() {
        return (u1) C1466a.i(this.f20568g);
    }

    protected final boolean x() {
        return !this.f20563b.isEmpty();
    }

    protected abstract void y(O0.o oVar);

    protected final void z(J0.E e10) {
        this.f20567f = e10;
        Iterator<r.c> it = this.f20562a.iterator();
        while (it.hasNext()) {
            it.next().a(this, e10);
        }
    }

    protected void u() {
    }

    protected void v() {
    }
}
