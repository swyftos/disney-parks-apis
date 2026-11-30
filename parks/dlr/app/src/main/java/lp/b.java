package lp;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements e<a> {
    private final j<k> analyticsHelperProvider;
    private final j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> analyticsUtilsProvider;

    private b(j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, j<k> jVar2) {
        this.analyticsUtilsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static b a(j<com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b> jVar, j<k> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b bVar, k kVar) {
        return new a(bVar, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((com.disney.wdpro.fnb.commons.analytics.mobileorder.utils.b) this.analyticsUtilsProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
