package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class x implements jm0.e<dm.f> {
    private final jm0.j<dm.a> dynamicChatActivityProvider;
    private final jm0.j<em.c> intentFactoryProvider;
    private final l module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;

    private x(l lVar, jm0.j<dm.a> jVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar2, jm0.j<em.c> jVar3) {
        this.module = lVar;
        this.dynamicChatActivityProvider = jVar;
        this.salesForceRepositoryProvider = jVar2;
        this.intentFactoryProvider = jVar3;
    }

    public static x a(l lVar, jm0.j<dm.a> jVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar2, jm0.j<em.c> jVar3) {
        return new x(lVar, jVar, jVar2, jVar3);
    }

    public static dm.f c(l lVar, dm.a aVar, com.disney.wdpro.async_messaging.salesforce.repository.n nVar, em.c cVar) {
        return (dm.f) jm0.i.e(lVar.l(aVar, nVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public dm.f get() {
        return c(this.module, (dm.a) this.dynamicChatActivityProvider.get(), (com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get(), (em.c) this.intentFactoryProvider.get());
    }
}
