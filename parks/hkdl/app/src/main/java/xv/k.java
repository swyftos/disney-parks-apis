package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<js.h> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c module;

    private k(c cVar, dl0.j<ln0.m> jVar) {
        this.module = cVar;
        this.dbManagerProvider = jVar;
    }

    public static k a(c cVar, dl0.j<ln0.m> jVar) {
        return new k(cVar, jVar);
    }

    public static js.h c(c cVar, ln0.m mVar) {
        return (js.h) dl0.i.e(cVar.h(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.h get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
