package iy;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class b implements e<a> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassNameProvider;

    private b(j<String> jVar, j<k> jVar2) {
        this.callingClassNameProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static b a(j<String> jVar, j<k> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(String str, k kVar) {
        return new a(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((String) this.callingClassNameProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
