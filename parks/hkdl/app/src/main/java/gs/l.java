package gs;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class l implements dl0.e<k> {
    private final dl0.j<y> p0Provider;
    private final dl0.j<FacilityEnvironment> p1Provider;
    private final dl0.j<so.a> p2Provider;
    private final dl0.j<AuthenticationManager> p3Provider;

    private l(dl0.j<y> jVar, dl0.j<FacilityEnvironment> jVar2, dl0.j<so.a> jVar3, dl0.j<AuthenticationManager> jVar4) {
        this.p0Provider = jVar;
        this.p1Provider = jVar2;
        this.p2Provider = jVar3;
        this.p3Provider = jVar4;
    }

    public static l a(dl0.j<y> jVar, dl0.j<FacilityEnvironment> jVar2, dl0.j<so.a> jVar3, dl0.j<AuthenticationManager> jVar4) {
        return new l(jVar, jVar2, jVar3, jVar4);
    }

    public static k c(y yVar, FacilityEnvironment facilityEnvironment, so.a aVar, AuthenticationManager authenticationManager) {
        return new k(yVar, facilityEnvironment, aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((y) this.p0Provider.get(), (FacilityEnvironment) this.p1Provider.get(), (so.a) this.p2Provider.get(), (AuthenticationManager) this.p3Provider.get());
    }
}
