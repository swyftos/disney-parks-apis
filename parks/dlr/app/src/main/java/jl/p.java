package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class p implements tk0.e<ml.c> {
    private final l module;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.k> salesForceFirebaseDelegateProvider;

    private p(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.k> jVar) {
        this.module = lVar;
        this.salesForceFirebaseDelegateProvider = jVar;
    }

    public static p a(l lVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.k> jVar) {
        return new p(lVar, jVar);
    }

    public static ml.c c(l lVar, com.disney.wdpro.async_messaging.salesforce.k kVar) {
        return (ml.c) tk0.i.e(lVar.d(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ml.c get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.k) this.salesForceFirebaseDelegateProvider.get());
    }
}
