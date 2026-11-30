package wv;

import com.disney.wdpro.analytics.k;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements e<b> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;

    private c(j<k> jVar, j<String> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.callingClassProvider = jVar2;
    }

    public static c a(j<k> jVar, j<String> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(k kVar, String str) {
        return new b(kVar, str);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((k) this.analyticsHelperProvider.get(), (String) this.callingClassProvider.get());
    }
}
