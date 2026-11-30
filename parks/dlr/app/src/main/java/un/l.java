package un;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.y;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class l implements tk0.e<k> {
    private final tk0.j<y> p0Provider;
    private final tk0.j<FacilityEnvironment> p1Provider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> p2Provider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> p3Provider;

    private l(tk0.j<y> jVar, tk0.j<FacilityEnvironment> jVar2, tk0.j<com.disney.wdpro.commons.i18n.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
    }

    public static l a(tk0.j<y> jVar, tk0.j<FacilityEnvironment> jVar2, tk0.j<com.disney.wdpro.commons.i18n.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4) {
        return new l(jVar, jVar2, jVar3, jVar4);
    }

    public static k c(y yVar, FacilityEnvironment facilityEnvironment, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new k(yVar, facilityEnvironment, aVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((y) this.p0Provider.get(), (FacilityEnvironment) this.p1Provider.get(), (com.disney.wdpro.commons.i18n.a) this.p2Provider.get(), (com.disney.wdpro.httpclient.authentication.f) this.p3Provider.get());
    }
}
