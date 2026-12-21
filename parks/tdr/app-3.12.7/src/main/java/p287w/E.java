package p287w;

import B.b;
import K.j;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.n;
import androidx.camera.core.r;
import java.util.concurrent.Executor;
import p146l0.h;
import p300x.S;
import p300x.w0;

/* JADX INFO: compiled from: NoMetadataImageReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class E implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S f57745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P f57746b;

    E(S s10) {
        this.f57745a = s10;
    }

    public static /* synthetic */ void b(E e10, S.a aVar, S s10) {
        e10.getClass();
        aVar.a(e10);
    }

    private n m(n nVar) {
        if (nVar == null) {
            return null;
        }
        w0 w0VarB = this.f57746b == null ? w0.b() : w0.a(new Pair(this.f57746b.i(), this.f57746b.h().get(0)));
        this.f57746b = null;
        return new r(nVar, new Size(nVar.j(), nVar.g()), new b(new j(w0VarB, nVar.K0().c())));
    }

    @Override // p300x.S
    public Surface a() {
        return this.f57745a.a();
    }

    @Override // p300x.S
    public n c() {
        return m(this.f57745a.c());
    }

    @Override // p300x.S
    public void close() {
        this.f57745a.close();
    }

    @Override // p300x.S
    public int d() {
        return this.f57745a.d();
    }

    @Override // p300x.S
    public void e() {
        this.f57745a.e();
    }

    @Override // p300x.S
    public void f(final S.a aVar, Executor executor) {
        this.f57745a.f(new S.a() { // from class: w.D
            @Override // x.S.a
            public final void a(S s10) {
                E.b(this.f57743a, aVar, s10);
            }
        }, executor);
    }

    @Override // p300x.S
    public int g() {
        return this.f57745a.g();
    }

    @Override // p300x.S
    public int h() {
        return this.f57745a.h();
    }

    @Override // p300x.S
    public n i() {
        return m(this.f57745a.i());
    }

    @Override // p300x.S
    public int j() {
        return this.f57745a.j();
    }

    void k(P p10) {
        h.j(this.f57746b == null, "Pending request should be null");
        this.f57746b = p10;
    }

    void l() {
        this.f57746b = null;
    }
}
