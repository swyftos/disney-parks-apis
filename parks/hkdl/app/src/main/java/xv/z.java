package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z implements dl0.e<v10.v> {
    private final dl0.j<v10.f> branchIoDeepLinkProcessorProvider;
    private final w module;

    private z(w wVar, dl0.j<v10.f> jVar) {
        this.module = wVar;
        this.branchIoDeepLinkProcessorProvider = jVar;
    }

    public static z a(w wVar, dl0.j<v10.f> jVar) {
        return new z(wVar, jVar);
    }

    public static v10.v c(w wVar, v10.f fVar) {
        return (v10.v) dl0.i.e(wVar.c(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v10.v get() {
        return c(this.module, (v10.f) this.branchIoDeepLinkProcessorProvider.get());
    }
}
