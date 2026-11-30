package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d implements dl0.e<js.c> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final c module;

    private d(c cVar, dl0.j<ln0.m> jVar) {
        this.module = cVar;
        this.dbManagerProvider = jVar;
    }

    public static d a(c cVar, dl0.j<ln0.m> jVar) {
        return new d(cVar, jVar);
    }

    public static js.c c(c cVar, ln0.m mVar) {
        return (js.c) dl0.i.e(cVar.a(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.c get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
