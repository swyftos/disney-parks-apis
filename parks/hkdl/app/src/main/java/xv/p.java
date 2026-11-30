package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p implements dl0.e<js.b0> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c module;

    private p(c cVar, dl0.j<ln0.m> jVar) {
        this.module = cVar;
        this.dbManagerProvider = jVar;
    }

    public static p a(c cVar, dl0.j<ln0.m> jVar) {
        return new p(cVar, jVar);
    }

    public static js.b0 c(c cVar, ln0.m mVar) {
        return (js.b0) dl0.i.e(cVar.m(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.b0 get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
