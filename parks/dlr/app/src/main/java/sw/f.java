package sw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements tk0.e<ms.a> {
    private final e module;

    private f(e eVar) {
        this.module = eVar;
    }

    public static f a(e eVar) {
        return new f(eVar);
    }

    public static ms.a c(e eVar) {
        return (ms.a) tk0.i.e(eVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ms.a get() {
        return c(this.module);
    }
}
