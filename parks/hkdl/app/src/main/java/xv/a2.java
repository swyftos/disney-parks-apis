package xv;

import com.disney.wdpro.ma.detail.services.environment.MADetailEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a2 implements dl0.e<MADetailEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final x1 module;

    private a2(x1 x1Var, dl0.j<jw.f> jVar) {
        this.module = x1Var;
        this.environmentProvider = jVar;
    }

    public static a2 a(x1 x1Var, dl0.j<jw.f> jVar) {
        return new a2(x1Var, jVar);
    }

    public static MADetailEnvironment c(x1 x1Var, jw.f fVar) {
        return (MADetailEnvironment) dl0.i.e(x1Var.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MADetailEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
