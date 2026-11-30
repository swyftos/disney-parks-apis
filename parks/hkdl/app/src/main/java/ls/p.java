package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p implements dl0.e<au.y> {
    private final dl0.j<au.f> defaultFinderItemSorterProvider;
    private final d module;

    private p(d dVar, dl0.j<au.f> jVar) {
        this.module = dVar;
        this.defaultFinderItemSorterProvider = jVar;
    }

    public static p a(d dVar, dl0.j<au.f> jVar) {
        return new p(dVar, jVar);
    }

    public static au.y c(d dVar, au.f fVar) {
        return (au.y) dl0.i.e(dVar.m(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public au.y get() {
        return c(this.module, (au.f) this.defaultFinderItemSorterProvider.get());
    }
}
