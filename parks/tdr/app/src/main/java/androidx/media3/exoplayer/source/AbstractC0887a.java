package androidx.media3.exoplayer.source;

import N0.C0574a;
import S0.u1;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.media3.exoplayer.source.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseMediaSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0887a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<r.c> f11210a = new ArrayList<>(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<r.c> f11211b = new HashSet<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s.a f11212c = new s.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.h.a f11213d = new androidx.media3.exoplayer.drm.h.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Looper f11214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private K0.E f11215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u1 f11216g;

    protected abstract void A();

    @Override // androidx.media3.exoplayer.source.r
    public final void a(Handler handler, s sVar) {
        C0574a.e(handler);
        C0574a.e(sVar);
        this.f11212c.f(handler, sVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void b(s sVar) {
        this.f11212c.q(sVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void f(Handler handler, androidx.media3.exoplayer.drm.h hVar) {
        C0574a.e(handler);
        C0574a.e(hVar);
        this.f11213d.g(handler, hVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void g(androidx.media3.exoplayer.drm.h hVar) {
        this.f11213d.n(hVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void i(r.c cVar, P0.o oVar, u1 u1Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f11214e;
        C0574a.a(looper == null || looper == looperMyLooper);
        this.f11216g = u1Var;
        K0.E e5 = this.f11215f;
        this.f11210a.add(cVar);
        if (this.f11214e == null) {
            this.f11214e = looperMyLooper;
            this.f11211b.add(cVar);
            y(oVar);
        } else if (e5 != null) {
            j(cVar);
            cVar.a(this, e5);
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void j(r.c cVar) {
        C0574a.e(this.f11214e);
        boolean zIsEmpty = this.f11211b.isEmpty();
        this.f11211b.add(cVar);
        if (zIsEmpty) {
            v();
        }
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void k(r.c cVar) {
        this.f11210a.remove(cVar);
        if (!this.f11210a.isEmpty()) {
            l(cVar);
            return;
        }
        this.f11214e = null;
        this.f11215f = null;
        this.f11216g = null;
        this.f11211b.clear();
        A();
    }

    @Override // androidx.media3.exoplayer.source.r
    public final void l(r.c cVar) {
        boolean zIsEmpty = this.f11211b.isEmpty();
        this.f11211b.remove(cVar);
        if (zIsEmpty || !this.f11211b.isEmpty()) {
            return;
        }
        u();
    }

    protected final androidx.media3.exoplayer.drm.h.a q(int i5, r.b bVar) {
        return this.f11213d.o(i5, bVar);
    }

    protected final androidx.media3.exoplayer.drm.h.a r(r.b bVar) {
        return this.f11213d.o(0, bVar);
    }

    protected final s.a s(int i5, r.b bVar) {
        return this.f11212c.r(i5, bVar);
    }

    protected final s.a t(r.b bVar) {
        return this.f11212c.r(0, bVar);
    }

    protected final u1 w() {
        return (u1) C0574a.i(this.f11216g);
    }

    protected final boolean x() {
        return !this.f11211b.isEmpty();
    }

    protected abstract void y(P0.o oVar);

    protected final void z(K0.E e5) {
        this.f11215f = e5;
        Iterator<r.c> it = this.f11210a.iterator();
        while (it.hasNext()) {
            it.next().a(this, e5);
        }
    }

    protected void u() {
    }

    protected void v() {
    }
}
