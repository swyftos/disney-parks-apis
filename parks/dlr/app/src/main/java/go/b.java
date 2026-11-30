package go;

import com.disney.wdpro.facilityui.manager.n;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b implements e<a.C0025a> {
    private final j<n> facilityUIManagerProvider;

    private b(j<n> jVar) {
        this.facilityUIManagerProvider = jVar;
    }

    public static b a(j<n> jVar) {
        return new b(jVar);
    }

    public static a.C0025a c(n nVar) {
        return new a.C0025a(nVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a.C0025a get() {
        return c((n) this.facilityUIManagerProvider.get());
    }
}
