package v10;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<a10.p> mobileAdobeIdentityProvider;
    private final dl0.j<y20.u> parkLibSecretConfigProvider;
    private final dl0.j<ep.v> performanceTrackingUtilProvider;

    private g(dl0.j<qm.n> jVar, dl0.j<a10.p> jVar2, dl0.j<y20.u> jVar3, dl0.j<ep.v> jVar4, dl0.j<Context> jVar5) {
        this.crashHelperProvider = jVar;
        this.mobileAdobeIdentityProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.performanceTrackingUtilProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static g a(dl0.j<qm.n> jVar, dl0.j<a10.p> jVar2, dl0.j<y20.u> jVar3, dl0.j<ep.v> jVar4, dl0.j<Context> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(qm.n nVar, a10.p pVar, y20.u uVar, ep.v vVar, Context context) {
        return new f(nVar, pVar, uVar, vVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((qm.n) this.crashHelperProvider.get(), (a10.p) this.mobileAdobeIdentityProvider.get(), (y20.u) this.parkLibSecretConfigProvider.get(), (ep.v) this.performanceTrackingUtilProvider.get(), (Context) this.contextProvider.get());
    }
}
