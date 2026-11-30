package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<iu.n> modelProvider;
    private final d module;

    private m(d dVar, dl0.j<iu.n> jVar) {
        this.module = dVar;
        this.modelProvider = jVar;
    }

    public static m a(d dVar, dl0.j<iu.n> jVar) {
        return new m(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, iu.n nVar) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.j(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (iu.n) this.modelProvider.get());
    }
}
