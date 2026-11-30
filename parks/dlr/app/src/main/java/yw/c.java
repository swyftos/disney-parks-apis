package yw;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements e<b> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private c(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static c a(j<String> jVar, j<k> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(String str, k kVar) {
        return new b(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
