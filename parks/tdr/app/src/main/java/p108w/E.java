package p108w;

import B.b;
import K.j;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.r;
import java.util.concurrent.Executor;
import p062m0.h;
import p112x.S;
import p112x.w0;

/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class E implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S f20430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P f20431b;

    E(S s5) {
        this.f20430a = s5;
    }

    public static /* synthetic */ void b(E e5, S.a aVar, S s5) {
        e5.getClass();
        aVar.a(e5);
    }

    private n m(n nVar) {
        if (nVar == null) {
            return null;
        }
        w0 w0VarB = this.f20431b == null ? w0.b() : w0.a(new Pair(this.f20431b.i(), this.f20431b.h().get(0)));
        this.f20431b = null;
        return new r(nVar, new Size(nVar.j(), nVar.g()), new b(new j(w0VarB, nVar.J0().c())));
    }

    @Override // p112x.S
    public Surface a() {
        return this.f20430a.a();
    }

    @Override // p112x.S
    public n c() {
        return m(this.f20430a.c());
    }

    @Override // p112x.S
    public void close() {
        this.f20430a.close();
    }

    @Override // p112x.S
    public int d() {
        return this.f20430a.d();
    }

    @Override // p112x.S
    public void e() {
        this.f20430a.e();
    }

    @Override // p112x.S
    public void f(final S.a aVar, Executor executor) {
        this.f20430a.f(new S.a() { // from class: w.D
            @Override // x.S.a
            public final void a(S s5) {
                E.b(this.f20428a, aVar, s5);
            }
        }, executor);
    }

    @Override // p112x.S
    public int g() {
        return this.f20430a.g();
    }

    @Override // p112x.S
    public int h() {
        return this.f20430a.h();
    }

    @Override // p112x.S
    public n i() {
        return m(this.f20430a.i());
    }

    @Override // p112x.S
    public int j() {
        return this.f20430a.j();
    }

    void k(P p5) {
        h.j(this.f20431b == null, "Pending request should be null");
        this.f20431b = p5;
    }

    void l() {
        this.f20431b = null;
    }
}
