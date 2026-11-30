package jl;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class c implements tk0.e<com.disney.wdpro.async_messaging.salesforce.repository.b> {
    private final tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.e> badgeManagerProvider;
    private final a module;

    private c(a aVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.e> jVar) {
        this.module = aVar;
        this.badgeManagerProvider = jVar;
    }

    public static c a(a aVar, tk0.j<com.disney.wdpro.async_messaging.salesforce.repository.e> jVar) {
        return new c(aVar, jVar);
    }

    public static com.disney.wdpro.async_messaging.salesforce.repository.b c(a aVar, com.disney.wdpro.async_messaging.salesforce.repository.e eVar) {
        return (com.disney.wdpro.async_messaging.salesforce.repository.b) tk0.i.e(aVar.b(eVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.async_messaging.salesforce.repository.b get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.repository.e) this.badgeManagerProvider.get());
    }
}
