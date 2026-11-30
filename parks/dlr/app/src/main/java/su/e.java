package su;

import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class e implements tk0.e<d> {
    private final j<ru.b> reporterProvider;

    private e(j<ru.b> jVar) {
        this.reporterProvider = jVar;
    }

    public static e a(j<ru.b> jVar) {
        return new e(jVar);
    }

    public static d c(ru.b bVar) {
        return new d(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((ru.b) this.reporterProvider.get());
    }
}
