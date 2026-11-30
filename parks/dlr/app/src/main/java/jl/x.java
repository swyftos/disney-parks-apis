package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class x implements tk0.e<kl.f> {
    private final tk0.j<kl.a> dynamicChatActivityProvider;
    private final tk0.j<ll.c> intentFactoryProvider;
    private final l module;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> salesForceRepositoryProvider;

    private x(l lVar, tk0.j<kl.a> jVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar2, tk0.j<ll.c> jVar3) {
        this.module = lVar;
        this.dynamicChatActivityProvider = jVar;
        this.salesForceRepositoryProvider = jVar2;
        this.intentFactoryProvider = jVar3;
    }

    public static x a(l lVar, tk0.j<kl.a> jVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.n> jVar2, tk0.j<ll.c> jVar3) {
        return new x(lVar, jVar, jVar2, jVar3);
    }

    public static kl.f c(l lVar, kl.a aVar, com.disney.wdpro.async_messaging.salesforce.repository.n nVar, ll.c cVar) {
        return (kl.f) tk0.i.e(lVar.l(aVar, nVar, cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public kl.f get() {
        return c(this.module, (kl.a) this.dynamicChatActivityProvider.get(), (com.disney.wdpro.async_messaging.salesforce.repository.n) this.salesForceRepositoryProvider.get(), (ll.c) this.intentFactoryProvider.get());
    }
}
