package np;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class b implements e<a> {
    private final j<k> analyticsHelperProvider;

    private b(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static b a(j<k> jVar) {
        return new b(jVar);
    }

    public static a c(k kVar) {
        return new a(kVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((k) this.analyticsHelperProvider.get());
    }
}
