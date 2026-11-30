package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class e implements jm0.e<com.disney.wdpro.async_messaging.salesforce.repository.l> {
    private final a module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.i> salesForceClientProvider;

    private e(a aVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.i> jVar) {
        this.module = aVar;
        this.salesForceClientProvider = jVar;
    }

    public static e a(a aVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.i> jVar) {
        return new e(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.salesforce.repository.l c(a aVar, com.disney.wdpro.async_messaging.salesforce.repository.i iVar) {
        return (com.disney.wdpro.async_messaging.salesforce.repository.l) jm0.i.e(aVar.d(iVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.repository.l get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.i) this.salesForceClientProvider.get());
    }
}
