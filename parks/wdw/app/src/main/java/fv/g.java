package fv;

import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class g implements jm0.e<f> {
    private final j<ev.b> reporterProvider;

    private g(j<ev.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static g a(j<ev.b> jVar) {
        return new g(jVar);
    }

    public static f c(ev.b bVar) {
        return new f(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((ev.b) this.reporterProvider.get());
    }
}
