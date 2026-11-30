package i20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c implements e<b> {
    private final j<qm.a> abTestingHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<z10.b> environmentProvider;
    private final j<y> oAuthApiClientProvider;

    private c(j<y> jVar, j<z10.b> jVar2, j<AuthenticationManager> jVar3, j<qm.a> jVar4) {
        this.oAuthApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.abTestingHelperProvider = jVar4;
    }

    public static c a(j<y> jVar, j<z10.b> jVar2, j<AuthenticationManager> jVar3, j<qm.a> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(y yVar, z10.b bVar, AuthenticationManager authenticationManager, qm.a aVar) {
        return new b(yVar, bVar, authenticationManager, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((y) this.oAuthApiClientProvider.get(), (z10.b) this.environmentProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (qm.a) this.abTestingHelperProvider.get());
    }
}
