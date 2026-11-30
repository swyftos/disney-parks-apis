package nw;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements e<a> {
    private final j<ev.b> newRelicReporterProvider;

    private b(j<ev.b> jVar) {
        this.newRelicReporterProvider = jVar;
    }

    public static b a(j<ev.b> jVar) {
        return new b(jVar);
    }

    public static a c(ev.b bVar) {
        return new a(bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((ev.b) this.newRelicReporterProvider.get());
    }
}
