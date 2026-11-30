package su;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class i implements tk0.e<h> {
    private final j<ru.b> reporterProvider;

    private i(j<ru.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static i a(j<ru.b> jVar) {
        return new i(jVar);
    }

    public static h c(ru.b bVar) {
        return new h(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return c((ru.b) this.reporterProvider.get());
    }
}
