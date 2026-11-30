package o40;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class c implements e<b> {
    private final j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<i40.b> environmentProvider;
    private final j<x> oAuthApiClientProvider;

    private c(j<x> jVar, j<i40.b> jVar2, j<AuthenticationManager> jVar3, j<com.disney.wdpro.analytics.a> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.abTestingHelperProvider = jVar4;
    }

    public static c a(j<x> jVar, j<i40.b> jVar2, j<AuthenticationManager> jVar3, j<com.disney.wdpro.analytics.a> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(x xVar, i40.b bVar, AuthenticationManager authenticationManager, com.disney.wdpro.analytics.a aVar) {
        return new b(xVar, bVar, authenticationManager, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((x) this.oAuthApiClientProvider.get(), (i40.b) this.environmentProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get());
    }
}
