package aw;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: classes32.dex */
public final class b implements e<a> {
    private final j<ru.b> newRelicReporterProvider;

    private b(j<ru.b> jVar) {
        this.newRelicReporterProvider = jVar;
    }

    public static b a(j<ru.b> jVar) {
        return new b(jVar);
    }

    public static a c(ru.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((ru.b) this.newRelicReporterProvider.get());
    }
}
