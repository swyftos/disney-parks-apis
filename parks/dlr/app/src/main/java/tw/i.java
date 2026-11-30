package tw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class i implements tk0.e<wr.a> {
    private final h module;

    private i(h hVar) {
        this.module = hVar;
    }

    public static i a(h hVar) {
        return new i(hVar);
    }

    public static wr.a c(h hVar) {
        return (wr.a) tk0.i.e(hVar.a());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public wr.a get() {
        return c(this.module);
    }
}
