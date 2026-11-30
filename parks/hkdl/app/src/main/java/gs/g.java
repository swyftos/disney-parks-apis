package gs;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<FacilityEnvironment> environmentProvider;
    private final dl0.j<y> httpApiClientProvider;
    private final dl0.j<so.a> localeProvider;

    private g(dl0.j<y> jVar, dl0.j<FacilityEnvironment> jVar2, dl0.j<so.a> jVar3, dl0.j<AuthenticationManager> jVar4) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.localeProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static g a(dl0.j<y> jVar, dl0.j<FacilityEnvironment> jVar2, dl0.j<so.a> jVar3, dl0.j<AuthenticationManager> jVar4) {
        return new g(jVar, jVar2, jVar3, jVar4);
    }

    public static f c(y yVar, FacilityEnvironment facilityEnvironment, so.a aVar, AuthenticationManager authenticationManager) {
        return new f(yVar, facilityEnvironment, aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((y) this.httpApiClientProvider.get(), (FacilityEnvironment) this.environmentProvider.get(), (so.a) this.localeProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
