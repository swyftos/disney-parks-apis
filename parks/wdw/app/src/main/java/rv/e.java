package rv;

/* JADX INFO: loaded from: classes37.dex */
public final class e implements jm0.e<pu.m> {
    private final d module;
    private final jm0.j<ku.a> vasApiClientProvider;

    private e(d dVar, jm0.j<ku.a> jVar) {
        this.module = dVar;
        this.vasApiClientProvider = jVar;
    }

    public static e a(d dVar, jm0.j<ku.a> jVar) {
        return new e(dVar, jVar);
    }

    public static pu.m c(d dVar, ku.a aVar) {
        return (pu.m) jm0.i.e(dVar.a(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public pu.m get() {
        return c(this.module, (ku.a) this.vasApiClientProvider.get());
    }
}
