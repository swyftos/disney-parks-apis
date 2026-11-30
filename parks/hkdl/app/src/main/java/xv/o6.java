package xv;

import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o6 implements dl0.e<ProfileEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private o6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static o6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new o6(a6Var, jVar);
    }

    public static ProfileEnvironment c(a6 a6Var, jw.f fVar) {
        return (ProfileEnvironment) dl0.i.e(a6Var.n(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
