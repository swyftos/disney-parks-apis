package ux;

import com.disney.wdpro.analytics.k;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class e implements tk0.e<d> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private e(j<String> jVar, j<k> jVar2) {
        this.callingClassProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static e a(j<String> jVar, j<k> jVar2) {
        return new e(jVar, jVar2);
    }

    public static d c(String str, k kVar) {
        return new d(str, kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((String) this.callingClassProvider.get(), (k) this.analyticsHelperProvider.get());
    }
}
