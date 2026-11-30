package j20;

import com.disney.wdpro.commons.settings.c;
import dl0.e;
import dl0.j;
import qm.n;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<a> {
    private final j<n> crashHelperProvider;
    private final j<org.chromium.net.e> cronetEngineProvider;
    private final j<u> parkLibSecretConfigProvider;
    private final j<c> proxySecretConfigProvider;

    private b(j<org.chromium.net.e> jVar, j<c> jVar2, j<u> jVar3, j<n> jVar4) {
        this.cronetEngineProvider = jVar;
        this.proxySecretConfigProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static b a(j<org.chromium.net.e> jVar, j<c> jVar2, j<u> jVar3, j<n> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static a c(org.chromium.net.e eVar, c cVar, u uVar, n nVar) {
        return new a(eVar, cVar, uVar, nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((org.chromium.net.e) this.cronetEngineProvider.get(), (c) this.proxySecretConfigProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (n) this.crashHelperProvider.get());
    }
}
