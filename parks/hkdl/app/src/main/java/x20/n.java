package x20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.y;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class n implements dl0.e<m> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<y> httpApiClientProvider;
    private final dl0.j<l0> ioDispatcherProvider;
    private final dl0.j<c> oneTrustEnvironmentProvider;

    private n(dl0.j<y> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<c> jVar3, dl0.j<l0> jVar4) {
        this.httpApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.oneTrustEnvironmentProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
    }

    public static n a(dl0.j<y> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<c> jVar3, dl0.j<l0> jVar4) {
        return new n(jVar, jVar2, jVar3, jVar4);
    }

    public static m c(y yVar, AuthenticationManager authenticationManager, c cVar, l0 l0Var) {
        return new m(yVar, authenticationManager, cVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c((y) this.httpApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (c) this.oneTrustEnvironmentProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
