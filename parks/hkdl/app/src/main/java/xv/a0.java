package xv;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a0 implements dl0.e<v10.w> {
    private final dl0.j<v10.a> branchIoConfigHelperProvider;
    private final w module;

    private a0(w wVar, dl0.j<v10.a> jVar) {
        this.module = wVar;
        this.branchIoConfigHelperProvider = jVar;
    }

    public static a0 a(w wVar, dl0.j<v10.a> jVar) {
        return new a0(wVar, jVar);
    }

    public static v10.w c(w wVar, v10.a aVar) {
        return (v10.w) dl0.i.e(wVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v10.w get() {
        return c(this.module, (v10.a) this.branchIoConfigHelperProvider.get());
    }
}
