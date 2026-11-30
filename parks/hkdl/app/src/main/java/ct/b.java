package ct;

import dl0.e;
import dl0.j;
import qt.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements e<a.C0057a> {
    private final j<m> facilityUIManagerProvider;

    private b(j<m> jVar) {
        this.facilityUIManagerProvider = jVar;
    }

    public static b a(j<m> jVar) {
        return new b(jVar);
    }

    public static a.C0057a c(m mVar) {
        return new a.C0057a(mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a.C0057a get() {
        return c((m) this.facilityUIManagerProvider.get());
    }
}
