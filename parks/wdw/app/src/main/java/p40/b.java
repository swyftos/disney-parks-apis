package p40;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.settings.c;
import com.disney.wdpro.park.settings.u;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class b implements e<a> {
    private final j<o> crashHelperProvider;
    private final j<org.chromium.net.e> cronetEngineProvider;
    private final j<u> parkLibSecretConfigProvider;
    private final j<c> proxySecretConfigProvider;

    private b(j<org.chromium.net.e> jVar, j<c> jVar2, j<u> jVar3, j<o> jVar4) {
        this.cronetEngineProvider = jVar;
        this.proxySecretConfigProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static b a(j<org.chromium.net.e> jVar, j<c> jVar2, j<u> jVar3, j<o> jVar4) {
        return new b(jVar, jVar2, jVar3, jVar4);
    }

    public static a c(org.chromium.net.e eVar, c cVar, u uVar, o oVar) {
        return new a(eVar, cVar, uVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((org.chromium.net.e) this.cronetEngineProvider.get(), (c) this.proxySecretConfigProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (o) this.crashHelperProvider.get());
    }
}
