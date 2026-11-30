package jn;

import com.disney.wdpro.park.settings.t;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class b implements e<a> {
    private final j<t> environmentProvider;

    private b(j<t> jVar) {
        this.environmentProvider = jVar;
    }

    public static b a(j<t> jVar) {
        return new b(jVar);
    }

    public static a c(t tVar) {
        return new a(tVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((t) this.environmentProvider.get());
    }
}
