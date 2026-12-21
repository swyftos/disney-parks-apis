package Z0;

import J0.C0884c;
import J0.E;
import J0.H;
import M0.C1466a;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.p0;
import androidx.media3.exoplayer.q0;

/* JADX INFO: compiled from: TrackSelector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f13899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p002a1.d f13900b;

    protected final p002a1.d b() {
        return (p002a1.d) C1466a.i(this.f13900b);
    }

    public H c() {
        return H.f3175C;
    }

    public q0.a d() {
        return null;
    }

    public void e(a aVar, p002a1.d dVar) {
        this.f13899a = aVar;
        this.f13900b = dVar;
    }

    protected final void f() {
        a aVar = this.f13899a;
        if (aVar != null) {
            aVar.b();
        }
    }

    protected final void g(p0 p0Var) {
        a aVar = this.f13899a;
        if (aVar != null) {
            aVar.a(p0Var);
        }
    }

    public boolean h() {
        return false;
    }

    public abstract void i(Object obj);

    public void j() {
        this.f13899a = null;
        this.f13900b = null;
    }

    public abstract D k(q0[] q0VarArr, X0.v vVar, androidx.media3.exoplayer.source.r.b bVar, E e10) throws ExoPlaybackException;

    /* JADX INFO: compiled from: TrackSelector.java */
    public interface a {
        void b();

        default void a(p0 p0Var) {
        }
    }

    public void l(C0884c c0884c) {
    }

    public void m(H h10) {
    }
}
