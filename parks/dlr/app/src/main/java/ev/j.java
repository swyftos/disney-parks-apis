package ev;

/* JADX INFO: loaded from: classes31.dex */
public final class j implements tk0.e<hs.a> {
    private final tk0.j<tq.b<xq.a.b.a>> configurationContentRepositoryProvider;
    private final i module;

    private j(i iVar, tk0.j<tq.b<xq.a.b.a>> jVar) {
        this.module = iVar;
        this.configurationContentRepositoryProvider = jVar;
    }

    public static j a(i iVar, tk0.j<tq.b<xq.a.b.a>> jVar) {
        return new j(iVar, jVar);
    }

    public static hs.a c(i iVar, tq.b<xq.a.b.a> bVar) {
        return (hs.a) tk0.i.e(iVar.a(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public hs.a get() {
        return c(this.module, (tq.b) this.configurationContentRepositoryProvider.get());
    }
}
