package su;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class b implements tk0.e<a> {
    private final j<ru.b> reporterProvider;

    private b(j<ru.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static b a(j<ru.b> jVar) {
        return new b(jVar);
    }

    public static a c(ru.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((ru.b) this.reporterProvider.get());
    }
}
