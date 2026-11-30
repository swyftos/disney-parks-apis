package xv;

import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f1 implements dl0.e<FdsEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final x0 module;

    private f1(x0 x0Var, dl0.j<jw.f> jVar) {
        this.module = x0Var;
        this.environmentProvider = jVar;
    }

    public static f1 a(x0 x0Var, dl0.j<jw.f> jVar) {
        return new f1(x0Var, jVar);
    }

    public static FdsEnvironment c(x0 x0Var, jw.f fVar) {
        return (FdsEnvironment) dl0.i.e(x0Var.h(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FdsEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
