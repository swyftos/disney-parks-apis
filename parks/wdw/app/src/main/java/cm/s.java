package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class s implements jm0.e<bm.a> {
    private final l module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;

    private s(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        this.module = lVar;
        this.salesForceRepositoryProvider = jVar;
    }

    public static s a(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        return new s(lVar, jVar);
    }

    public static bm.a c(l lVar, com.disney.wdpro.async_messaging.salesforce.repository.n nVar) {
        return (bm.a) jm0.i.e(lVar.g(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public bm.a get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get());
    }
}
