package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f7 implements dl0.e<js.o> {
    private final dl0.j<ln0.m> dbManagerProvider;
    private final e7 module;

    private f7(e7 e7Var, dl0.j<ln0.m> jVar) {
        this.module = e7Var;
        this.dbManagerProvider = jVar;
    }

    public static f7 a(e7 e7Var, dl0.j<ln0.m> jVar) {
        return new f7(e7Var, jVar);
    }

    public static js.o c(e7 e7Var, ln0.m mVar) {
        return (js.o) dl0.i.e(e7Var.a(mVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public js.o get() {
        return c(this.module, (ln0.m) this.dbManagerProvider.get());
    }
}
