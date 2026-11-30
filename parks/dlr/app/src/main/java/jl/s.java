package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class s implements tk0.e<il.a> {
    private final l module;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;

    private s(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        this.module = lVar;
        this.salesForceRepositoryProvider = jVar;
    }

    public static s a(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar) {
        return new s(lVar, jVar);
    }

    public static il.a c(l lVar, com.disney.wdpro.async_messaging.salesforce.repository.n nVar) {
        return (il.a) tk0.i.e(lVar.g(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public il.a get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get());
    }
}
