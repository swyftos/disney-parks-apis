package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class h implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.i> modelProvider;
    private final d module;

    private h(d dVar, dl0.j<iu.i> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static h a(d dVar, dl0.j<iu.i> jVar) {
        return new h(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.i iVar) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.e(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.i) this.modelProvider.get());
    }
}
