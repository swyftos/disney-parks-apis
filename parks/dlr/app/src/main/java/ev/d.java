package ev;

/* JADX INFO: loaded from: classes31.dex */
public final class d implements tk0.e<cu.m> {
    private final c module;
    private final tk0.j<xt.a> vasApiClientProvider;

    private d(c cVar, tk0.j<xt.a> jVar) {
        this.module = cVar;
        this.vasApiClientProvider = jVar;
    }

    public static d a(c cVar, tk0.j<xt.a> jVar) {
        return new d(cVar, jVar);
    }

    public static cu.m c(c cVar, xt.a aVar) {
        return (cu.m) tk0.i.e(cVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public cu.m get() {
        return c(this.module, (xt.a) this.vasApiClientProvider.get());
    }
}
