package xv;

import com.disney.hkdlprofile.model.HKDLProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n5 implements dl0.e<HKDLProfileEnvironment> {
    private final dl0.j<jw.f> hkdlEnvironmentProvider;
    private final e5 module;

    private n5(e5 e5Var, dl0.j<jw.f> jVar) {
        this.module = e5Var;
        this.hkdlEnvironmentProvider = jVar;
    }

    public static n5 a(e5 e5Var, dl0.j<jw.f> jVar) {
        return new n5(e5Var, jVar);
    }

    public static HKDLProfileEnvironment c(e5 e5Var, jw.f fVar) {
        return (HKDLProfileEnvironment) dl0.i.e(e5Var.i(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HKDLProfileEnvironment get() {
        return c(this.module, (jw.f) this.hkdlEnvironmentProvider.get());
    }
}
