package fv;

import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class e implements jm0.e<d> {
    private final j<ev.b> reporterProvider;

    private e(j<ev.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static e a(j<ev.b> jVar) {
        return new e(jVar);
    }

    public static d c(ev.b bVar) {
        return new d(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((ev.b) this.reporterProvider.get());
    }
}
