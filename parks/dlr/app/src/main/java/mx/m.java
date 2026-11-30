package mx;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class m implements tk0.e<nx.e> {
    private final tk0.j<nx.c> implProvider;
    private final f module;

    private m(f fVar, tk0.j<nx.c> jVar) {
        this.module = fVar;
        this.implProvider = jVar;
    }

    public static m a(f fVar, tk0.j<nx.c> jVar) {
        return new m(fVar, jVar);
    }

    public static nx.e c(f fVar, nx.c cVar) {
        return (nx.e) tk0.i.e(fVar.g(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public nx.e get() {
        return c(this.module, (nx.c) this.implProvider.get());
    }
}
