package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class e implements tk0.e<com.disney.wdpro.async_messaging.salesforce.repository.l> {
    private final a module;
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.i> salesForceClientProvider;

    private e(a aVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.i> jVar) {
        this.module = aVar;
        this.salesForceClientProvider = jVar;
    }

    public static e a(a aVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.i> jVar) {
        return new e(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.salesforce.repository.l c(a aVar, com.disney.wdpro.async_messaging.salesforce.repository.i iVar) {
        return (com.disney.wdpro.async_messaging.salesforce.repository.l) tk0.i.e(aVar.d(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.repository.l get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.i) this.salesForceClientProvider.get());
    }
}
