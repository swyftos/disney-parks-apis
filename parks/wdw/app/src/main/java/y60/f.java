package y60;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class f implements jm0.e<e> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<z60.a> environmentProvider;
    private final j<x> httpApiClientProvider;

    private f(j<x> jVar, j<z60.a> jVar2, j<AuthenticationManager> jVar3) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static f a(j<x> jVar, j<z60.a> jVar2, j<AuthenticationManager> jVar3) {
        return new f(jVar, jVar2, jVar3);
    }

    public static e c(x xVar, z60.a aVar, AuthenticationManager authenticationManager) {
        return new e(xVar, aVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((x) this.httpApiClientProvider.get(), (z60.a) this.environmentProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
