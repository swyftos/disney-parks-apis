package sw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class h implements tk0.e<ms.a> {
    private final e module;

    private h(e eVar) {
        this.module = eVar;
    }

    public static h a(e eVar) {
        return new h(eVar);
    }

    public static ms.a c(e eVar) {
        return (ms.a) tk0.i.e(eVar.c());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ms.a get() {
        return c(this.module);
    }
}
