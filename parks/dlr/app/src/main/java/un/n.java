package un;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.y;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class n implements tk0.e<m> {
    private final tk0.j<FacilityEnvironment> p0Provider;
    private final tk0.j<y> p1Provider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> p2Provider;

    private n(tk0.j<FacilityEnvironment> jVar, tk0.j<y> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
    }

    public static n a(tk0.j<FacilityEnvironment> jVar, tk0.j<y> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3) {
        return new n(jVar, jVar2, jVar3);
    }

    public static m c(FacilityEnvironment facilityEnvironment, y yVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new m(facilityEnvironment, yVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((FacilityEnvironment) this.p0Provider.get(), (y) this.p1Provider.get(), (com.disney.wdpro.httpclient.authentication.f) this.p2Provider.get());
    }
}
