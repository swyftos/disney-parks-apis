package yp;

import com.disney.wdpro.analytics.k;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements e<b> {
    private final j<k> analyticsHelperProvider;
    private final j<xp.b> analyticsUtilsProvider;

    private c(j<xp.b> jVar, j<k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static c a(j<xp.b> jVar, j<k> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(xp.b bVar, k kVar) {
        return new b(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((xp.b) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
