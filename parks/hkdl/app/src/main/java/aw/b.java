package aw;

import dl0.e;
import dl0.j;
import y20.t;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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
