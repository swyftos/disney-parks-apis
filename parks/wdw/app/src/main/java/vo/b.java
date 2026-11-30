package vo;

import com.disney.wdpro.facilityui.manager.p;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e<a.C0205a> {
    private final j<p> facilityUIManagerProvider;

    private b(j<p> jVar) {
        this.facilityUIManagerProvider = jVar;
    }

    public static b a(j<p> jVar) {
        return new b(jVar);
    }

    public static a.C0205a c(p pVar) {
        return new a.C0205a(pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a.C0205a get() {
        return c((p) this.facilityUIManagerProvider.get());
    }
}
