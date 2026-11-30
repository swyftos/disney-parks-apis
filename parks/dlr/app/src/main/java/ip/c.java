package ip;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class c implements e<b> {
    private final j<k> analyticsHelperProvider;
    private final j<hp.b> analyticsUtilsProvider;

    private c(j<hp.b> jVar, j<k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static c a(j<hp.b> jVar, j<k> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(hp.b bVar, k kVar) {
        return new b(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((hp.b) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
