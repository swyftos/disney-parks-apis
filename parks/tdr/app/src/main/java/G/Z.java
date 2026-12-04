package G;

import androidx.camera.core.ProcessingException;
import java.util.Objects;
import java.util.concurrent.Executor;
import p098u.AbstractC1389j;
import p098u.c0;
import p098u.d0;
import p098u.n0;

/* JADX INFO: compiled from: SurfaceProcessorWithExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class Z implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f1011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f1012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p062m0.a<Throwable> f1013c;

    public Z(AbstractC1389j abstractC1389j) {
        d0 d0VarF = abstractC1389j.f();
        Objects.requireNonNull(d0VarF);
        this.f1011a = d0VarF;
        this.f1012b = abstractC1389j.c();
        this.f1013c = abstractC1389j.b();
    }

    public static /* synthetic */ void e(Z z4, c0 c0Var) {
        z4.getClass();
        try {
            z4.f1011a.d(c0Var);
        } catch (ProcessingException e5) {
            p098u.O.d("SurfaceProcessor", "Failed to setup SurfaceProcessor output.", e5);
            z4.f1013c.accept(e5);
        }
    }

    public static /* synthetic */ void f(Z z4, n0 n0Var) {
        z4.getClass();
        try {
            z4.f1011a.b(n0Var);
        } catch (ProcessingException e5) {
            p098u.O.d("SurfaceProcessor", "Failed to setup SurfaceProcessor input.", e5);
            z4.f1013c.accept(e5);
        }
    }

    @Override // p098u.d0
    public void b(final n0 n0Var) {
        this.f1012b.execute(new Runnable() { // from class: G.X
            @Override // java.lang.Runnable
            public final void run() {
                Z.f(this.f1007a, n0Var);
            }
        });
    }

    @Override // G.S
    public com.google.common.util.concurrent.f<Void> c(int i5, int i6) {
        return A.n.n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // p098u.d0
    public void d(final c0 c0Var) {
        this.f1012b.execute(new Runnable() { // from class: G.Y
            @Override // java.lang.Runnable
            public final void run() {
                Z.e(this.f1009a, c0Var);
            }
        });
    }

    @Override // G.S
    public void a() {
    }
}
