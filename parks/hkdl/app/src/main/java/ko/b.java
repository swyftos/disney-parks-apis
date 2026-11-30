package ko;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a> {
    private final j<qm.j> analyticsHelperProvider;

    private b(j<qm.j> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static b a(j<qm.j> jVar) {
        return new b(jVar);
    }

    public static a c(qm.j jVar) {
        return new a(jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((qm.j) this.analyticsHelperProvider.get());
    }
}
