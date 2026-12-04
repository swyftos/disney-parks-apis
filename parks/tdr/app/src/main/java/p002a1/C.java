package p002a1;

import K0.C0396c;
import K0.E;
import K0.H;
import N0.C0574a;
import Y0.v;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.p0;
import androidx.media3.exoplayer.q0;
import androidx.media3.exoplayer.source.r;
import p008b1.d;

/* JADX INFO: compiled from: TrackSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f5438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f5439b;

    protected final d b() {
        return (d) C0574a.i(this.f5439b);
    }

    public H c() {
        return H.f1620C;
    }

    public q0.a d() {
        return null;
    }

    public void e(a aVar, d dVar) {
        this.f5438a = aVar;
        this.f5439b = dVar;
    }

    protected final void f() {
        a aVar = this.f5438a;
        if (aVar != null) {
            aVar.b();
        }
    }

    protected final void g(p0 p0Var) {
        a aVar = this.f5438a;
        if (aVar != null) {
            aVar.a(p0Var);
        }
    }

    public boolean h() {
        return false;
    }

    public abstract void i(Object obj);

    public void j() {
        this.f5438a = null;
        this.f5439b = null;
    }

    public abstract D k(q0[] q0VarArr, v vVar, r.b bVar, E e5) throws ExoPlaybackException;

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface a {
        void b();

        default void a(p0 p0Var) {
        }
    }

    public void l(C0396c c0396c) {
    }

    public void m(H h5) {
    }
}
