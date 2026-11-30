package l20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i0 implements dl0.e<h0> {
    private final dl0.j<AuthenticationManager> authenticaManagerProvider;
    private final dl0.j<e> gamEnvironmentProvider;
    private final dl0.j<com.disney.wdpro.httpclient.y> httpApiClientProvider;

    private i0(dl0.j<com.disney.wdpro.httpclient.y> jVar, dl0.j<e> jVar2, dl0.j<AuthenticationManager> jVar3) {
        this.httpApiClientProvider = jVar;
        this.gamEnvironmentProvider = jVar2;
        this.authenticaManagerProvider = jVar3;
    }

    public static i0 a(dl0.j<com.disney.wdpro.httpclient.y> jVar, dl0.j<e> jVar2, dl0.j<AuthenticationManager> jVar3) {
        return new i0(jVar, jVar2, jVar3);
    }

    public static h0 c(com.disney.wdpro.httpclient.y yVar, e eVar, AuthenticationManager authenticationManager) {
        return new h0(yVar, eVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h0 get() {
        return c((com.disney.wdpro.httpclient.y) this.httpApiClientProvider.get(), (e) this.gamEnvironmentProvider.get(), (AuthenticationManager) this.authenticaManagerProvider.get());
    }
}
