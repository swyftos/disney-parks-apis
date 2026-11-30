package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class b implements jm0.e<com.disney.wdpro.async_messaging.salesforce.repository.a> {
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.c> authManagerProvider;
    private final a module;

    private b(a aVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.c> jVar) {
        this.module = aVar;
        this.authManagerProvider = jVar;
    }

    public static b a(a aVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.repository.c> jVar) {
        return new b(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.salesforce.repository.a c(a aVar, com.disney.wdpro.async_messaging.salesforce.repository.c cVar) {
        return (com.disney.wdpro.async_messaging.salesforce.repository.a) jm0.i.e(aVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.repository.a get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.c) this.authManagerProvider.get());
    }
}
