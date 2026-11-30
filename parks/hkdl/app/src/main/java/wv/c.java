package wv;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.l;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements e<b> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<ln0.j> couchBaseEnvironmentProvider;
    private final j<l> httpApiClientProvider;

    private c(j<ln0.j> jVar, j<l> jVar2, j<AuthenticationManager> jVar3) {
        this.couchBaseEnvironmentProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static c a(j<ln0.j> jVar, j<l> jVar2, j<AuthenticationManager> jVar3) {
        return new c(jVar, jVar2, jVar3);
    }

    public static b c(ln0.j jVar, l lVar, AuthenticationManager authenticationManager) {
        return new b(jVar, lVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((ln0.j) this.couchBaseEnvironmentProvider.get(), (l) this.httpApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
