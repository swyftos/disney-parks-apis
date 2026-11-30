package ko;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements jm0.e<m> {
    private final jm0.j<FacilityEnvironment> p0Provider;
    private final jm0.j<x> p1Provider;
    private final jm0.j<AuthenticationManager> p2Provider;

    private n(jm0.j<FacilityEnvironment> jVar, jm0.j<x> jVar2, jm0.j<AuthenticationManager> jVar3) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
    }

    public static n a(jm0.j<FacilityEnvironment> jVar, jm0.j<x> jVar2, jm0.j<AuthenticationManager> jVar3) {
        return new n(jVar, jVar2, jVar3);
    }

    public static m c(FacilityEnvironment facilityEnvironment, x xVar, AuthenticationManager authenticationManager) {
        return new m(facilityEnvironment, xVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((FacilityEnvironment) this.p0Provider.get(), (x) this.p1Provider.get(), (AuthenticationManager) this.p2Provider.get());
    }
}
