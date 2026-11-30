package su;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class g implements tk0.e<f> {
    private final j<ru.b> reporterProvider;

    private g(j<ru.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static g a(j<ru.b> jVar) {
        return new g(jVar);
    }

    public static f c(ru.b bVar) {
        return new f(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((ru.b) this.reporterProvider.get());
    }
}
