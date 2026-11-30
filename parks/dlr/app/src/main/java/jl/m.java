package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class m implements tk0.e<nl.a> {
    private final l module;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;

    private m(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        this.module = lVar;
        this.salesForceRepositoryProvider = jVar;
    }

    public static m a(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        return new m(lVar, jVar);
    }

    public static nl.a c(l lVar, com.disney.wdpro.async_messaging.salesforce.repository.n nVar) {
        return (nl.a) tk0.i.e(lVar.a(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public nl.a get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get());
    }
}
