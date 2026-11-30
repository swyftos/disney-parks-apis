package fv;

import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class i implements jm0.e<h> {
    private final j<ev.b> reporterProvider;

    private i(j<ev.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static i a(j<ev.b> jVar) {
        return new i(jVar);
    }

    public static h c(ev.b bVar) {
        return new h(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((ev.b) this.reporterProvider.get());
    }
}
