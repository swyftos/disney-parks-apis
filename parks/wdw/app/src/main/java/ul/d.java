package ul;

import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class d implements jm0.e<r40.a> {
    private final a module;
    private final j<f> moreFeatureItemsProvider;

    private d(a aVar, j<f> jVar) {
        this.module = aVar;
        this.moreFeatureItemsProvider = jVar;
    }

    public static d a(a aVar, j<f> jVar) {
        return new d(aVar, jVar);
    }

    public static r40.a c(a aVar, f fVar) {
        return (r40.a) i.e(aVar.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r40.a get() {
        return c(this.module, (f) this.moreFeatureItemsProvider.get());
    }
}
