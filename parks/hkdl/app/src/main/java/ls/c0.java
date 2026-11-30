package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c0 implements dl0.e<androidx.lifecycle.r1> {
    private final dl0.j<ln0.w> finderDBProvider;
    private final d module;

    private c0(d dVar, dl0.j<ln0.w> jVar) {
        this.module = dVar;
        this.finderDBProvider = jVar;
    }

    public static c0 a(d dVar, dl0.j<ln0.w> jVar) {
        return new c0(dVar, jVar);
    }

    public static androidx.lifecycle.r1 c(d dVar, ln0.w wVar) {
        return (androidx.lifecycle.r1) dl0.i.e(dVar.z(wVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public androidx.lifecycle.r1 get() {
        return c(this.module, (ln0.w) this.finderDBProvider.get());
    }
}
