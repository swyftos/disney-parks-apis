package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class b implements tk0.e<com.disney.wdpro.async_messaging.salesforce.repository.a> {
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.c> authManagerProvider;
    private final a module;

    private b(a aVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.c> jVar) {
        this.module = aVar;
        this.authManagerProvider = jVar;
    }

    public static b a(a aVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.c> jVar) {
        return new b(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.salesforce.repository.a c(a aVar, com.disney.wdpro.async_messaging.salesforce.repository.c cVar) {
        return (com.disney.wdpro.async_messaging.salesforce.repository.a) tk0.i.e(aVar.a(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.repository.a get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.c) this.authManagerProvider.get());
    }
}
