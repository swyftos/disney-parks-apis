package b80;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class h implements dl0.e<wo.a0> {
    private final c module;

    private h(c cVar) {
        this.module = cVar;
    }

    public static h a(c cVar) {
        return new h(cVar);
    }

    public static wo.a0 c(c cVar) {
        return (wo.a0) dl0.i.e(cVar.e());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wo.a0 get() {
        return c(this.module);
    }
}
