package ko;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<x> p0Provider;
    private final jm0.j<FacilityEnvironment> p1Provider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> p2Provider;
    private final jm0.j<AuthenticationManager> p3Provider;

    private l(jm0.j<x> jVar, jm0.j<FacilityEnvironment> jVar2, jm0.j<com.disney.wdpro.commons.i18n.a> jVar3, jm0.j<AuthenticationManager> jVar4) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
    }

    public static l a(jm0.j<x> jVar, jm0.j<FacilityEnvironment> jVar2, jm0.j<com.disney.wdpro.commons.i18n.a> jVar3, jm0.j<AuthenticationManager> jVar4) {
        return new l(jVar, jVar2, jVar3, jVar4);
    }

    public static k c(x xVar, FacilityEnvironment facilityEnvironment, com.disney.wdpro.commons.i18n.a aVar, AuthenticationManager authenticationManager) {
        return new k(xVar, facilityEnvironment, aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((x) this.p0Provider.get(), (FacilityEnvironment) this.p1Provider.get(), (com.disney.wdpro.commons.i18n.a) this.p2Provider.get(), (AuthenticationManager) this.p3Provider.get());
    }
}
