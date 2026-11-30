package xv;

import com.disney.wdpro.flutter.park.das.DasEligibilityProvider;
import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s2 implements dl0.e<DasEligibilityProvider> {
    private final dl0.j<DasApi> dasApiProvider;
    private final c2 module;

    private s2(c2 c2Var, dl0.j<DasApi> jVar) {
        this.module = c2Var;
        this.dasApiProvider = jVar;
    }

    public static s2 a(c2 c2Var, dl0.j<DasApi> jVar) {
        return new s2(c2Var, jVar);
    }

    public static DasEligibilityProvider c(c2 c2Var, DasApi dasApi) {
        return (DasEligibilityProvider) dl0.i.e(c2Var.p(dasApi));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DasEligibilityProvider get() {
        return c(this.module, (DasApi) this.dasApiProvider.get());
    }
}
