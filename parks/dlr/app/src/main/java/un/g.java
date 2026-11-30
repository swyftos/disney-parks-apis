package un;

import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.y;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<FacilityEnvironment> environmentProvider;
    private final tk0.j<y> httpApiClientProvider;
    private final tk0.j<com.disney.wdpro.commons.i18n.a> localeProvider;

    private g(tk0.j<y> jVar, tk0.j<FacilityEnvironment> jVar2, tk0.j<com.disney.wdpro.commons.i18n.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.localeProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static g a(tk0.j<y> jVar, tk0.j<FacilityEnvironment> jVar2, tk0.j<com.disney.wdpro.commons.i18n.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4) {
        return new g(jVar, jVar2, jVar3, jVar4);
    }

    public static f c(y yVar, FacilityEnvironment facilityEnvironment, com.disney.wdpro.commons.i18n.a aVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return new f(yVar, facilityEnvironment, aVar, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((y) this.httpApiClientProvider.get(), (FacilityEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.i18n.a) this.localeProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
