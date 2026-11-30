package tw;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class q implements tk0.e<uw.d> {
    private final tk0.j<wr.a> contentTypeProvider;
    private final h module;

    private q(h hVar, tk0.j<wr.a> jVar) {
        this.module = hVar;
        this.contentTypeProvider = jVar;
    }

    public static q a(h hVar, tk0.j<wr.a> jVar) {
        return new q(hVar, jVar);
    }

    public static uw.d c(h hVar, wr.a aVar) {
        return (uw.d) tk0.i.e(hVar.i(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public uw.d get() {
        return c(this.module, (wr.a) this.contentTypeProvider.get());
    }
}
