package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class m implements jm0.e<gm.a> {
    private final l module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;

    private m(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        this.module = lVar;
        this.salesForceRepositoryProvider = jVar;
    }

    public static m a(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        return new m(lVar, jVar);
    }

    public static gm.a c(l lVar, com.disney.wdpro.async_messaging.salesforce.repository.n nVar) {
        return (gm.a) jm0.i.e(lVar.a(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public gm.a get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get());
    }
}
