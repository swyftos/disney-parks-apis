package G;

import androidx.camera.core.ProcessingException;
import java.util.Objects;
import java.util.concurrent.Executor;
import p261u.AbstractC5138j;
import p261u.c0;
import p261u.d0;
import p261u.n0;

/* JADX INFO: compiled from: SurfaceProcessorWithExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class Z implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f2152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p146l0.a<Throwable> f2154c;

    public Z(AbstractC5138j abstractC5138j) {
        d0 d0VarF = abstractC5138j.f();
        Objects.requireNonNull(d0VarF);
        this.f2152a = d0VarF;
        this.f2153b = abstractC5138j.c();
        this.f2154c = abstractC5138j.b();
    }

    public static /* synthetic */ void e(Z z10, c0 c0Var) {
        z10.getClass();
        try {
            z10.f2152a.d(c0Var);
        } catch (ProcessingException e10) {
            p261u.O.d("SurfaceProcessor", "Failed to setup SurfaceProcessor output.", e10);
            z10.f2154c.accept(e10);
        }
    }

    public static /* synthetic */ void f(Z z10, n0 n0Var) {
        z10.getClass();
        try {
            z10.f2152a.b(n0Var);
        } catch (ProcessingException e10) {
            p261u.O.d("SurfaceProcessor", "Failed to setup SurfaceProcessor input.", e10);
            z10.f2154c.accept(e10);
        }
    }

    @Override // p261u.d0
    public void b(final n0 n0Var) {
        this.f2153b.execute(new Runnable() { // from class: G.X
            @Override // java.lang.Runnable
            public final void run() {
                Z.f(this.f2148a, n0Var);
            }
        });
    }

    @Override // G.S
    public com.google.common.util.concurrent.f<Void> c(int i10, int i11) {
        return A.n.n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // p261u.d0
    public void d(final c0 c0Var) {
        this.f2153b.execute(new Runnable() { // from class: G.Y
            @Override // java.lang.Runnable
            public final void run() {
                Z.e(this.f2150a, c0Var);
            }
        });
    }

    @Override // G.S
    public void a() {
    }
}
