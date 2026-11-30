package ko;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<FacilityEnvironment> environmentProvider;
    private final jm0.j<x> httpApiClientProvider;
    private final jm0.j<com.disney.wdpro.commons.i18n.a> localeProvider;

    private g(jm0.j<x> jVar, jm0.j<FacilityEnvironment> jVar2, jm0.j<com.disney.wdpro.commons.i18n.a> jVar3, jm0.j<AuthenticationManager> jVar4) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.localeProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static g a(jm0.j<x> jVar, jm0.j<FacilityEnvironment> jVar2, jm0.j<com.disney.wdpro.commons.i18n.a> jVar3, jm0.j<AuthenticationManager> jVar4) {
        return new g(jVar, jVar2, jVar3, jVar4);
    }

    public static f c(x xVar, FacilityEnvironment facilityEnvironment, com.disney.wdpro.commons.i18n.a aVar, AuthenticationManager authenticationManager) {
        return new f(xVar, facilityEnvironment, aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((x) this.httpApiClientProvider.get(), (FacilityEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
