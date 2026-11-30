package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class w implements jm0.e<com.disney.wdpro.support.badging.x> {
    private final l module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.n> salesForcePushRegistrationProvider;

    private w(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.n> jVar) {
        this.module = lVar;
        this.salesForcePushRegistrationProvider = jVar;
    }

    public static w a(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.n> jVar) {
        return new w(lVar, jVar);
    }

    public static com.disney.wdpro.support.badging.x c(l lVar, com.disney.wdpro.async_messaging.salesforce.n nVar) {
        return (com.disney.wdpro.support.badging.x) jm0.i.e(lVar.k(nVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.support.badging.x get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.n) this.salesForcePushRegistrationProvider.get());
    }
}
