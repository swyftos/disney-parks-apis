package jx;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements e<a> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private b(j<k> jVar, j<String> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
    }

    public static b a(j<k> jVar, j<String> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(k kVar, String str) {
        return new a(kVar, str);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get());
    }
}
