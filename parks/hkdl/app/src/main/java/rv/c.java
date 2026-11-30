package rv;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements e<b> {
    private final j<c10.c> brazeHelperProvider;

    private c(j<c10.c> jVar) {
        this.brazeHelperProvider = jVar;
    }

    public static c a(j<c10.c> jVar) {
        return new c(jVar);
    }

    public static b c(c10.c cVar) {
        return new b(cVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((c10.c) this.brazeHelperProvider.get());
    }
}
