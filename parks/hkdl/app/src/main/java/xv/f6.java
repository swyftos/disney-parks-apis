package xv;

import com.disney.wdpro.facility.model.FacilityEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f6 implements dl0.e<FacilityEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private f6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static f6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new f6(a6Var, jVar);
    }

    public static FacilityEnvironment c(a6 a6Var, jw.f fVar) {
        return (FacilityEnvironment) dl0.i.e(a6Var.e(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FacilityEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
