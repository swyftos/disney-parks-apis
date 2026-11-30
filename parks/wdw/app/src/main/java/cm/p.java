package cm;

/* JADX INFO: loaded from: classes33.dex */
public final class p implements jm0.e<fm.c> {
    private final l module;
    private final jm0.j<com.disney.wdpro.async_messaging.salesforce.k> salesForceFirebaseDelegateProvider;

    private p(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.k> jVar) {
        this.module = lVar;
        this.salesForceFirebaseDelegateProvider = jVar;
    }

    public static p a(l lVar, jm0.j<com.disney.wdpro.async_messaging.salesforce.k> jVar) {
        return new p(lVar, jVar);
    }

    public static fm.c c(l lVar, com.disney.wdpro.async_messaging.salesforce.k kVar) {
        return (fm.c) jm0.i.e(lVar.d(kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fm.c get() {
        return c(this.module, (com.disney.wdpro.async_messaging.salesforce.k) this.salesForceFirebaseDelegateProvider.get());
    }
}
