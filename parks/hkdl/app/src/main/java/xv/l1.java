package xv;

import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l1 implements dl0.e<com.disney.wdpro.dash.dash_secure.z> {
    private final dl0.j<q10.a> channelHelperProvider;
    private final dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> dashSecureManagerProvider;
    private final j1 module;
    private final dl0.j<hp.y0> secureRepositoryProvider;

    private l1(j1 j1Var, dl0.j<hp.y0> jVar, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar2, dl0.j<q10.a> jVar3) {
        this.module = j1Var;
        this.secureRepositoryProvider = jVar;
        this.dashSecureManagerProvider = jVar2;
        this.channelHelperProvider = jVar3;
    }

    public static l1 a(j1 j1Var, dl0.j<hp.y0> jVar, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar2, dl0.j<q10.a> jVar3) {
        return new l1(j1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.dash.dash_secure.z c(j1 j1Var, hp.y0 y0Var, Optional<com.disney.wdpro.dash.dash_secure.h> optional, q10.a aVar) {
        return (com.disney.wdpro.dash.dash_secure.z) dl0.i.e(j1Var.c(y0Var, optional, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.dash.dash_secure.z get() {
        return c(this.module, (hp.y0) this.secureRepositoryProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (q10.a) this.channelHelperProvider.get());
    }
}
