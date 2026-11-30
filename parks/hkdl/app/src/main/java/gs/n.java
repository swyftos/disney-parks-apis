package gs;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements dl0.e<m> {
    private final dl0.j<FacilityEnvironment> p0Provider;
    private final dl0.j<y> p1Provider;
    private final dl0.j<AuthenticationManager> p2Provider;

    private n(dl0.j<FacilityEnvironment> jVar, dl0.j<y> jVar2, dl0.j<AuthenticationManager> jVar3) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
    }

    public static n a(dl0.j<FacilityEnvironment> jVar, dl0.j<y> jVar2, dl0.j<AuthenticationManager> jVar3) {
        return new n(jVar, jVar2, jVar3);
    }

    public static m c(FacilityEnvironment facilityEnvironment, y yVar, AuthenticationManager authenticationManager) {
        return new m(facilityEnvironment, yVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((FacilityEnvironment) this.p0Provider.get(), (y) this.p1Provider.get(), (AuthenticationManager) this.p2Provider.get());
    }
}
