package fv;

import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class b implements jm0.e<a> {
    private final j<ev.b> reporterProvider;

    private b(j<ev.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static b a(j<ev.b> jVar) {
        return new b(jVar);
    }

    public static a c(ev.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((ev.b) this.reporterProvider.get());
    }
}
