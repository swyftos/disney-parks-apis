package a40;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: classes21.dex */
public final class c implements e<b> {
    private final j<com.disney.wdpro.analytics.a> abTestingHelperProvider;
    private final j<f> authenticationManagerProvider;
    private final j<u30.b> environmentProvider;
    private final j<y> oAuthApiClientProvider;

    private c(j<y> jVar, j<u30.b> jVar2, j<f> jVar3, j<com.disney.wdpro.analytics.a> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.abTestingHelperProvider = jVar4;
    }

    public static c a(j<y> jVar, j<u30.b> jVar2, j<f> jVar3, j<com.disney.wdpro.analytics.a> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(y yVar, u30.b bVar, f fVar, com.disney.wdpro.analytics.a aVar) {
        return new b(yVar, bVar, fVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((y) this.oAuthApiClientProvider.get(), (u30.b) this.environmentProvider.get(), (f) this.authenticationManagerProvider.get(), (com.disney.wdpro.analytics.a) this.abTestingHelperProvider.get());
    }
}
