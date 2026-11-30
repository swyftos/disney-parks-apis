package xv;

import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s6 implements dl0.e<RemoteConfigEnvironment> {
    private final dl0.j<jw.f> environmentProvider;
    private final a6 module;

    private s6(a6 a6Var, dl0.j<jw.f> jVar) {
        this.module = a6Var;
        this.environmentProvider = jVar;
    }

    public static s6 a(a6 a6Var, dl0.j<jw.f> jVar) {
        return new s6(a6Var, jVar);
    }

    public static RemoteConfigEnvironment c(a6 a6Var, jw.f fVar) {
        return (RemoteConfigEnvironment) dl0.i.e(a6Var.r(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteConfigEnvironment get() {
        return c(this.module, (jw.f) this.environmentProvider.get());
    }
}
